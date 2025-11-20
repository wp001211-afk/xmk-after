package com.gg.grp.projectBaseConfig.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.projectBaseConfig.mapper.PmsSpecialProjectMainMapper;
import com.gg.grp.projectBaseConfig.model.dto.PmsSpecialProjectMainDTO;
import com.gg.grp.projectBaseConfig.model.pojo.PmsSpecialProjectMain;
import com.gg.grp.projectBaseConfig.model.vo.PmsSpecialProjectMainVO;
import com.gg.grp.projectBaseConfig.model.vo.PmsSpecialProjectTypeVO;
import com.gg.grp.projectBaseConfig.service.IPmsSpecialProjectMainService;
import com.gg.grp.projectBaseConfig.service.IPmsSpecialProjectTypeService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 专项维护Service业务层处理
 *
 * @author shan
 * @date 2025-11-12
 */
@Service
public class PmsSpecialProjectMainServiceImpl extends ServiceImpl<PmsSpecialProjectMainMapper, PmsSpecialProjectMain> implements IPmsSpecialProjectMainService {

    @Autowired
    private IPmsSpecialProjectTypeService pmsSpecialProjectTypeService;

    /**
     * 分页查询专项维护列表
     *
     * @param dto 查询条件
     * @return 分页结果
     */
    @Override
    public IPage<PmsSpecialProjectMainVO> selectPmsSpecialProjectMainPage(PmsSpecialProjectMainDTO dto) {
        // 创建分页对象
        Page<PmsSpecialProjectMain> page = dto.getPage();
        String gsdm = LoginInfo.getCurrCorpCode();
        
        // 构建查询条件
        LambdaQueryWrapper<PmsSpecialProjectMain> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(dto.getKjnd() != null,
                       PmsSpecialProjectMain::getKjnd, dto.getKjnd())
                   .like(StringUtils.hasText(dto.getCode()), 
                         PmsSpecialProjectMain::getCode, dto.getCode())
                   .like(StringUtils.hasText(dto.getName()), 
                         PmsSpecialProjectMain::getName, dto.getName())
                   .eq(PmsSpecialProjectMain::getGsdm, gsdm)
                   .orderByDesc(PmsSpecialProjectMain::getCreateTime);
        
        // 执行分页查询
        IPage<PmsSpecialProjectMain> entityPage = this.page(page, queryWrapper);
        
        // 转换为VO
        Page<PmsSpecialProjectMainVO> voPage = new Page<>(entityPage.getCurrent(), entityPage.getSize(), entityPage.getTotal());
        List<PmsSpecialProjectMainVO> voList = entityPage.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        voPage.setRecords(voList);
        
        return voPage;
    }

    /**
     * 查询专项维护详情
     *
     * @param id 专项维护主键
     * @return 专项维护VO
     */
    @Override
    public PmsSpecialProjectMainVO selectPmsSpecialProjectMainById(String id) {
        PmsSpecialProjectMain entity = this.getById(id);
        if (entity == null) {
            return null;
        }

        return convertToVO(entity);
    }

    /**
     * 新增专项维护
     *
     * @param dto 专项维护DTO
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean insertPmsSpecialProjectMain(PmsSpecialProjectMainDTO dto) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = String.valueOf(java.time.LocalDate.now().getYear());
        String employeeCode = LoginInfo.getCurEmployeeCode();
        
        // 保存主表
        PmsSpecialProjectMain entity = new PmsSpecialProjectMain();
        BeanUtils.copyProperties(dto, entity);
        entity.setGsdm(gsdm);
        entity.setKjnd(kjnd);
        entity.setCreateBy(employeeCode);
        
        boolean mainResult = this.save(entity);
        if (!mainResult) {
            throw new RuntimeException("保存专项维护失败");
        }
        
        // 保存从表
        if (dto.getPmsSpecialProjectTypeDTOList() != null && !dto.getPmsSpecialProjectTypeDTOList().isEmpty()) {
            boolean typeResult = pmsSpecialProjectTypeService.saveTypeList(
                    dto.getPmsSpecialProjectTypeDTOList(),
                    entity.getSpecialProjectMainId(),
                    gsdm,
                    kjnd
            );
            if (!typeResult) {
                throw new RuntimeException("保存专项类型配置失败");
            }
        }
        
        return true;
    }

    /**
     * 修改专项维护
     *
     * @param dto 专项维护DTO
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updatePmsSpecialProjectMain(PmsSpecialProjectMainDTO dto) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String employeeCode = LoginInfo.getCurEmployeeCode();
        String kjnd = String.valueOf(java.time.LocalDate.now().getYear());
        
        // 更新主表
        PmsSpecialProjectMain entity = new PmsSpecialProjectMain();
        BeanUtils.copyProperties(dto, entity);
        entity.setUpdateBy(employeeCode);
        
        boolean mainResult = this.updateById(entity);
        if (!mainResult) {
            throw new RuntimeException("更新专项维护失败");
        }

        // 保存从表
        if (dto.getPmsSpecialProjectTypeDTOList() != null) {
        pmsSpecialProjectTypeService.deleteBySpecialProjectId(entity.getSpecialProjectMainId());
            boolean typeResult = pmsSpecialProjectTypeService.saveTypeList(
                    dto.getPmsSpecialProjectTypeDTOList(),
                    entity.getSpecialProjectMainId(),
                    gsdm,
                    kjnd
            );
            if (!typeResult) {
                throw new RuntimeException("更新专项类型配置失败");
            }
        }
        
        return true;
    }

    /**
     * 批量删除专项维护（逻辑删除）
     *
     * @param ids 需要删除的专项维护主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deletePmsSpecialProjectMainByIds(String[] ids) {
        if (ids == null || ids.length == 0) {
            return true;
        }
        
        // 删除主表
        String employeeCode = LoginInfo.getCurEmployeeCode();
        LambdaUpdateWrapper<PmsSpecialProjectMain> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(PmsSpecialProjectMain::getDel, 1)
                .set(PmsSpecialProjectMain::getUpdateBy, employeeCode)
                .in(PmsSpecialProjectMain::getSpecialProjectMainId, Arrays.asList(ids));
        boolean mainResult = this.update(null, updateWrapper);
        
        // 删除从表
        for (String id : ids) {
            pmsSpecialProjectTypeService.deleteBySpecialProjectId(id);
        }
        
        return mainResult;
    }

    /**
     * 删除专项维护信息（逻辑删除）
     *
     * @param id 专项维护主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deletePmsSpecialProjectMainById(String id) {
        // 删除主表
        String employeeCode = LoginInfo.getCurEmployeeCode();
        LambdaUpdateWrapper<PmsSpecialProjectMain> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(PmsSpecialProjectMain::getDel, 1)
                .set(PmsSpecialProjectMain::getUpdateBy, employeeCode)
                .eq(PmsSpecialProjectMain::getSpecialProjectMainId, id);
        boolean mainResult = this.update(null, updateWrapper);
        
        // 删除从表
        pmsSpecialProjectTypeService.deleteBySpecialProjectId(id);
        
        return mainResult;
    }

    /**
     * Entity转VO
     *
     * @param entity 实体对象
     * @return VO对象
     */
    private PmsSpecialProjectMainVO convertToVO(PmsSpecialProjectMain entity) {
        PmsSpecialProjectMainVO vo = new PmsSpecialProjectMainVO();
        BeanUtils.copyProperties(entity, vo);
        
        // 查询关联的专项类型配置列表
        if (entity.getSpecialProjectMainId() != null) {
            List<PmsSpecialProjectTypeVO> typeList = pmsSpecialProjectTypeService.selectBySpecialProjectId(
                    entity.getSpecialProjectMainId());
            vo.setPmsSpecialProjectTypeVOList(typeList);
        }
        
        return vo;
    }
}

