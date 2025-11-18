package com.gg.grp.projectBaseConfig.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.projectBaseConfig.mapper.PmsProjectSwitchMapper;
import com.gg.grp.projectBaseConfig.model.dto.PmsProjectSwitchDTO;
import com.gg.grp.projectBaseConfig.model.pojo.PmsProjectSwitch;
import com.gg.grp.projectBaseConfig.model.vo.PmsProjectSwitchVO;
import com.gg.grp.projectBaseConfig.service.IPmsProjectSwitchService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 项目库开关配置Service业务层处理
 *
 * @author shan
 * @date 2025-11-11
 */
@Service
public class PmsProjectSwitchServiceImpl extends ServiceImpl<PmsProjectSwitchMapper, PmsProjectSwitch> implements IPmsProjectSwitchService {

    /**
     * 分页查询项目库开关配置列表
     *
     * @param dto 查询条件
     * @return 分页结果
     */
    @Override
    public IPage<PmsProjectSwitchVO> selectPmsProjectSwitchPage(PmsProjectSwitchDTO dto) {
        // 创建分页对象
        Page<PmsProjectSwitch> page = dto.getPage();
        String gsdm = LoginInfo.getCurrCorpCode();
        String keyword = dto.getKeyword();

        // 构建查询条件
        LambdaQueryWrapper<PmsProjectSwitch> queryWrapper = new LambdaQueryWrapper<>();
        // 关键字查询条件
        if (StringUtils.isNotBlank(keyword)) {
            String trimmedKeyword = keyword.trim();
            queryWrapper.and(wrapper -> wrapper
                    .like(PmsProjectSwitch::getSpecialProjectName, trimmedKeyword)
                    .or()
                    .like(PmsProjectSwitch::getTypeName, trimmedKeyword));
        }

        // 其他条件查询
        queryWrapper.eq(dto.getKjnd() != null, PmsProjectSwitch::getKjnd, dto.getKjnd())
                .eq(StringUtils.isNotBlank(dto.getOperation()),
                        PmsProjectSwitch::getOperation, dto.getOperation())
                .eq(StringUtils.isNotBlank(dto.getPlanOutsideApply()),
                        PmsProjectSwitch::getPlanOutsideApply, dto.getPlanOutsideApply())
                .ge(dto.getStartDate() != null,
                        PmsProjectSwitch::getStartDate, dto.getStartDate())
                .le(dto.getEndDate() != null,
                        PmsProjectSwitch::getEndDate, dto.getEndDate())
                .eq(PmsProjectSwitch::getGsdm, gsdm)
                .orderByDesc(PmsProjectSwitch::getCreateTime);

        // 执行分页查询
        IPage<PmsProjectSwitch> entityPage = this.page(page, queryWrapper);

        // 转换为VO
        Page<PmsProjectSwitchVO> voPage = new Page<>(entityPage.getCurrent(), entityPage.getSize(), entityPage.getTotal());
        List<PmsProjectSwitchVO> voList = entityPage.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        voPage.setRecords(voList);

        return voPage;
    }

    /**
     * 查询项目库开关配置详情
     *
     * @param id 项目库开关配置主键
     * @return 项目库开关配置VO
     */
    @Override
    public PmsProjectSwitchVO selectPmsProjectSwitchById(Long id) {
        PmsProjectSwitch entity = this.getById(id);
        return entity != null ? convertToVO(entity) : null;
    }

    /**
     * 新增项目库开关配置
     *
     * @param pmsProjectSwitch 项目库开关配置
     * @return 结果
     */
    @Override
    public boolean insertPmsProjectSwitch(PmsProjectSwitch pmsProjectSwitch) {
        // 设置创建人
        pmsProjectSwitch.setGsdm("001");
        pmsProjectSwitch.setKjnd(String.valueOf(java.time.LocalDate.now().getYear()));
        pmsProjectSwitch.setCreateBy(LoginInfo.getCurEmployeeCode());
        return this.save(pmsProjectSwitch);
    }

    /**
     * 修改项目库开关配置
     *
     * @param pmsProjectSwitch 项目库开关配置
     * @return 结果
     */
    @Override
    public boolean updatePmsProjectSwitch(PmsProjectSwitch pmsProjectSwitch) {
        if (pmsProjectSwitch.getStartDate() == null) {
            pmsProjectSwitch.setStartDate(" ");
        }
        if (pmsProjectSwitch.getEndDate() == null) {
            pmsProjectSwitch.setEndDate(" ");
        }
        pmsProjectSwitch.setUpdateBy(LoginInfo.getCurEmployeeCode());
        return this.updateById(pmsProjectSwitch);
    }

    /**
     * /**
     * 批量删除项目库开关配置（逻辑删除）
     *
     * @param ids 需要删除的项目库开关配置主键
     * @return 结果
     */
    @Override
    public boolean deletePmsProjectSwitchByIds(Long[] ids) {
        String employeeCode = LoginInfo.getCurEmployeeCode();
        LambdaUpdateWrapper<PmsProjectSwitch> queryWrapper = new LambdaUpdateWrapper<>();
        queryWrapper.set(PmsProjectSwitch::getDel, 1)
                .set(PmsProjectSwitch::getUpdateBy, employeeCode)
                .in(ids.length > 0, PmsProjectSwitch::getProjectSwitchId, Arrays.asList(ids));

        return this.update(null, queryWrapper);
    }

    /**
     * 删除项目库开关配置信息（逻辑删除）
     *
     * @param id 项目库开关配置主键
     * @return 结果
     */
    @Override
    public boolean deletePmsProjectSwitchById(Long id) {
        String employeeCode = LoginInfo.getCurEmployeeCode();
        LambdaUpdateWrapper<PmsProjectSwitch> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(PmsProjectSwitch::getDel, 1)
                .set(PmsProjectSwitch::getUpdateBy, employeeCode)
                .eq(PmsProjectSwitch::getProjectSwitchId, id);
        return this.update(null, updateWrapper);
    }

    /**
     * Entity转VO
     *
     * @param entity 实体对象
     * @return VO对象
     */
    private PmsProjectSwitchVO convertToVO(PmsProjectSwitch entity) {
        PmsProjectSwitchVO vo = new PmsProjectSwitchVO();
        BeanUtils.copyProperties(entity, vo);
        return vo;
    }
}
