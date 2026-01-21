package com.gg.grp.projectBaseConfig.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.projectBaseConfig.mapper.PmsSpecialProjectTypeMapper;
import com.gg.grp.projectBaseConfig.model.dto.PmsSpecialProjectTypeDTO;
import com.gg.grp.projectBaseConfig.model.pojo.PmsSpecialProjectMain;
import com.gg.grp.projectBaseConfig.model.pojo.PmsSpecialProjectType;
import com.gg.grp.projectBaseConfig.model.vo.PmsSpecialProjectTypeVO;
import com.gg.grp.projectBaseConfig.service.IPmsSpecialProjectMainService;
import com.gg.grp.projectBaseConfig.service.IPmsSpecialProjectTypeService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 专项类型配置Service业务层处理
 *
 * @author shan
 * @date 2025-11-12
 */
@Service
public class PmsSpecialProjectTypeServiceImpl extends ServiceImpl<PmsSpecialProjectTypeMapper, PmsSpecialProjectType> implements IPmsSpecialProjectTypeService {

    @Autowired
    @Lazy
    private IPmsSpecialProjectMainService pmsSpecialProjectMainService;

    /**
     * 分页查询专项类型配置列表
     *
     * @param dto 查询条件
     * @return 分页结果
     */
    @Override
    public IPage<PmsSpecialProjectTypeVO> selectPmsSpecialProjectTypePage(PmsSpecialProjectTypeDTO dto) {
        // 创建分页对象
        Page<PmsSpecialProjectType> page = dto.getPage();
        String gsdm = LoginInfo.getCurrCorpCode();

        // 构建查询条件
        LambdaQueryWrapper<PmsSpecialProjectType> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper
//                .eq(dto.getKjnd() != null,
//                       PmsSpecialProjectType::getKjnd, dto.getKjnd())
                   .eq(dto.getSpecialProjectId() != null,
                       PmsSpecialProjectType::getSpecialProjectId, dto.getSpecialProjectId())
                   .like(StringUtils.hasText(dto.getCode()),
                         PmsSpecialProjectType::getCode, dto.getCode())
                   .like(StringUtils.hasText(dto.getName()),
                         PmsSpecialProjectType::getName, dto.getName())
                   .eq(PmsSpecialProjectType::getGsdm, gsdm)
                   .orderByDesc(PmsSpecialProjectType::getCreateTime);
        
        // 执行分页查询
        IPage<PmsSpecialProjectType> entityPage = this.page(page, queryWrapper);
        
        // 转换为VO
        Page<PmsSpecialProjectTypeVO> voPage = new Page<>(entityPage.getCurrent(), entityPage.getSize(), entityPage.getTotal());
        List<PmsSpecialProjectTypeVO> voList = entityPage.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        voPage.setRecords(voList);
        
        return voPage;
    }

    /**
     * 查询专项类型配置详情
     *
     * @param id 专项类型配置主键
     * @return 专项类型配置VO
     */
    @Override
    public PmsSpecialProjectTypeVO selectPmsSpecialProjectTypeById(String id) {
        PmsSpecialProjectType entity = this.getById(id);
        return entity != null ? convertToVO(entity) : null;
    }

    /**
     * 新增专项类型配置
     *
     * @param pmsSpecialProjectType 专项类型配置
     * @return 结果
     */
    @Override
    public boolean insertPmsSpecialProjectType(PmsSpecialProjectType pmsSpecialProjectType) {
        // 设置默认值
        pmsSpecialProjectType.setKjnd(String.valueOf(java.time.LocalDate.now().getYear()));
        pmsSpecialProjectType.setGsdm("001");
        pmsSpecialProjectType.setCreateBy(LoginInfo.getCurEmployeeCode());
        return this.save(pmsSpecialProjectType);
    }

    /**
     * 修改专项类型配置
     *
     * @param pmsSpecialProjectType 专项类型配置
     * @return 结果
     */
    @Override
    public boolean updatePmsSpecialProjectType(PmsSpecialProjectType pmsSpecialProjectType) {
        pmsSpecialProjectType.setUpdateBy(LoginInfo.getCurEmployeeCode());
        return this.updateById(pmsSpecialProjectType);
    }

    /**
     * 批量删除专项类型配置
     *
     * @param ids 需要删除的专项类型配置主键
     * @return 结果
     */
    @Override
    public boolean deletePmsSpecialProjectTypeByIds(String[] ids) {
        if (ids == null || ids.length == 0) {
            return false;
        }
        return this.removeByIds(Arrays.asList(ids));
    }

    /**
     * 删除专项类型配置信息
     *
     * @param id 专项类型配置主键
     * @return 结果
     */
    @Override
    public boolean deletePmsSpecialProjectTypeById(String id) {
        if (!StringUtils.hasText(id)) {
            return false;
        }
        return this.removeById(id);
    }

    /**
     * 批量保存专项类型配置
     *
     * @param typeList 专项类型配置列表
     * @param specialProjectId 关联的专项主表ID
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean saveTypeList(List<PmsSpecialProjectTypeDTO> typeList, String specialProjectId, String gsdm, String kjnd) {
        if (typeList == null || typeList.isEmpty()) {
            return true;
        }
        
        String employeeCode = LoginInfo.getCurEmployeeCode();
        
        // 批量插入新数据
        List<PmsSpecialProjectType> entities = typeList.stream().filter(dto ->
            StringUtils.hasText(dto.getCode()) || StringUtils.hasText(dto.getName())
        ).map(dto -> {
            dto.setSpecialProjectTypeId(null);
            PmsSpecialProjectType entity = new PmsSpecialProjectType();
            BeanUtils.copyProperties(dto, entity);
            entity.setSpecialProjectId(specialProjectId);
            entity.setGsdm(gsdm);
            entity.setKjnd(kjnd);
            entity.setCreateBy(employeeCode);
            return entity;
        }).collect(Collectors.toList());
        
        if (entities.isEmpty()) {
            return true;
        }
        return this.saveBatch(entities);
    }

    /**
     * 根据专项主表ID查询类型列表
     *
     * @param specialProjectId 专项主表ID
     * @return 类型列表
     */
    @Override
    public List<PmsSpecialProjectTypeVO> selectBySpecialProjectId(String specialProjectId) {
        LambdaQueryWrapper<PmsSpecialProjectType> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(PmsSpecialProjectType::getSpecialProjectId, specialProjectId)
                   .orderByDesc(PmsSpecialProjectType::getCreateTime);
        
        List<PmsSpecialProjectType> entities = this.list(queryWrapper);
        return entities.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    /**
     * 根据专项主表ID查询类型列表
     *
     * @param specialProjectIds 专项主表ID
     * @return 类型列表
     */
    @Override
    public List<PmsSpecialProjectTypeVO> selectBySpecialProjectIds(List<String> specialProjectIds) {
        LambdaQueryWrapper<PmsSpecialProjectType> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(PmsSpecialProjectType::getSpecialProjectId, specialProjectIds)
                .orderByDesc(PmsSpecialProjectType::getCreateTime);

        List<PmsSpecialProjectType> entities = this.list(queryWrapper);
        return entities.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    /**
     * 根据专项主表ID删除类型配置
     *
     * @param specialProjectId 专项主表ID
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteBySpecialProjectId(String specialProjectId) {
        if (!StringUtils.hasText(specialProjectId)) {
            return false;
        }
        LambdaQueryWrapper<PmsSpecialProjectType> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(PmsSpecialProjectType::getSpecialProjectId, specialProjectId);
        return this.remove(queryWrapper);
    }

    /**
     * 批量保存或更新专项类型配置
     *
     * @param typeList 专项类型配置列表
     * @param specialProjectId 关联的专项主表ID
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean saveOrUpdateTypeList(List<PmsSpecialProjectTypeDTO> typeList, String specialProjectId, String gsdm, String kjnd) {
        if (typeList == null || typeList.isEmpty()) {
            return true;
        }
        
        String employeeCode = LoginInfo.getCurEmployeeCode();
        
        for (PmsSpecialProjectTypeDTO dto : typeList) {
            PmsSpecialProjectType entity = new PmsSpecialProjectType();
            BeanUtils.copyProperties(dto, entity);
            entity.setSpecialProjectId(specialProjectId);
            entity.setGsdm(gsdm);
            entity.setKjnd(kjnd);
            
            // 判断是否有id
            if (StringUtils.hasText(dto.getSpecialProjectTypeId())) {
                // 有id，执行更新操作
                entity.setUpdateBy(employeeCode);
                boolean updateResult = this.updateById(entity);
                if (!updateResult) {
                    throw new RuntimeException("更新专项类型配置失败，ID: " + dto.getSpecialProjectTypeId());
                }
            } else {
                // 无id，执行新增操作
                entity.setCreateBy(employeeCode);
                boolean saveResult = this.save(entity);
                if (!saveResult) {
                    throw new RuntimeException("新增专项类型配置失败");
                }
            }
        }
        
        return true;
    }

    /**
     * Entity转VO
     *
     * @param entity 实体对象
     * @return VO对象
     */
    private PmsSpecialProjectTypeVO convertToVO(PmsSpecialProjectType entity) {
        PmsSpecialProjectTypeVO vo = new PmsSpecialProjectTypeVO();
        BeanUtils.copyProperties(entity, vo);
        
        // 查询关联的专项名称
        if (entity.getSpecialProjectId() != null) {
            PmsSpecialProjectMain specialProject = pmsSpecialProjectMainService.getById(entity.getSpecialProjectId());
            if (specialProject != null) {
                vo.setSpecialProjectName(specialProject.getName());
            }
        }
        
        return vo;
    }
    /**
     * Entity列表转VO列表
     *
     * @param entityList 实体对象列表
     * @return VO对象列表
     */
    private List<PmsSpecialProjectTypeVO> convertToVOList(List<PmsSpecialProjectType> entityList) {
        if (entityList == null || entityList.isEmpty()) {
            return new ArrayList<>();
        }

        List<PmsSpecialProjectTypeVO> voList = new ArrayList<>();
        for (PmsSpecialProjectType entity : entityList) {
            voList.add(convertToVO(entity));
        }

        return voList;
    }
}

