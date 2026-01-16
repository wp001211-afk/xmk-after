package com.gg.grp.projectBaseConfig.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.projectBaseConfig.mapper.PmsYearlySpecialProjectMapper;
import com.gg.grp.projectBaseConfig.model.dto.PmsYearlySpecialProjectDTO;
import com.gg.grp.projectBaseConfig.model.pojo.PmsYearlySpecialProject;
import com.gg.grp.projectBaseConfig.model.vo.PmsYearlySpecialProjectVO;
import com.gg.grp.projectBaseConfig.service.IPmsYearlySpecialProjectService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 年度专项信息Service业务层处理
 *
 * @author shan
 * @date 2025-11-12
 */
@Service
public class PmsYearlySpecialProjectServiceImpl extends ServiceImpl<PmsYearlySpecialProjectMapper, PmsYearlySpecialProject> implements IPmsYearlySpecialProjectService {

    /**
     * 分页查询年度专项信息列表
     *
     * @param dto 查询条件
     * @return 分页结果
     */
    @Override
    public IPage<PmsYearlySpecialProjectVO> selectPmsYearlySpecialProjectPage(PmsYearlySpecialProjectDTO dto) {
        // 创建分页对象
        Page<PmsYearlySpecialProject> page = dto.getPage();
        String keyword = dto.getKeyword();
        String gsdm = LoginInfo.getCurrCorpCode();

        // 构建查询条件
        LambdaQueryWrapper<PmsYearlySpecialProject> queryWrapper = new LambdaQueryWrapper<>();

        // 如果keyword不为空，则模糊查询typeName和specialProjectName
        if (StringUtils.hasText(keyword)) {
            queryWrapper.and(wrapper ->
                    wrapper.like(PmsYearlySpecialProject::getTypeName, keyword)
                    .or()
                    .like(PmsYearlySpecialProject::getSpecialProjectName, keyword));
        }

        queryWrapper
//                .eq(dto.getKjnd() != null,
//                       PmsYearlySpecialProject::getKjnd, dto.getKjnd())
                   .like(StringUtils.hasText(dto.getSpecialProjectName()), 
                         PmsYearlySpecialProject::getSpecialProjectName, dto.getSpecialProjectName())
                   .like(StringUtils.hasText(dto.getTypeName()), 
                         PmsYearlySpecialProject::getTypeName, dto.getTypeName())
                   .like(StringUtils.hasText(dto.getProjectNumber()), 
                         PmsYearlySpecialProject::getProjectNumber, dto.getProjectNumber())
                   .like(StringUtils.hasText(dto.getProjectName()), 
                         PmsYearlySpecialProject::getProjectName, dto.getProjectName())
                   .eq(PmsYearlySpecialProject::getGsdm, gsdm)
                   .orderByDesc(PmsYearlySpecialProject::getCreateTime);
        
        // 执行分页查询
        IPage<PmsYearlySpecialProject> entityPage = this.page(page, queryWrapper);
        
        // 转换为VO
        Page<PmsYearlySpecialProjectVO> voPage = new Page<>(entityPage.getCurrent(), entityPage.getSize(), entityPage.getTotal());
        List<PmsYearlySpecialProjectVO> voList = entityPage.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        voPage.setRecords(voList);
        
        return voPage;
    }

    /**
     * 查询年度专项信息详情
     *
     * @param id 年度专项信息主键
     * @return 年度专项信息VO
     */
    @Override
    public PmsYearlySpecialProjectVO selectPmsYearlySpecialProjectById(Long id) {
        PmsYearlySpecialProject entity = this.getById(id);
        return entity != null ? convertToVO(entity) : null;
    }

    /**
     * 新增年度专项信息
     *
     * @param pmsYearlySpecialProject 年度专项信息
     * @return 结果
     */
    @Override
    public boolean insertPmsYearlySpecialProject(PmsYearlySpecialProject pmsYearlySpecialProject) {
        pmsYearlySpecialProject.setGsdm("001");
        pmsYearlySpecialProject.setCreateBy(LoginInfo.getCurEmployeeCode());
        return this.save(pmsYearlySpecialProject);
    }

    /**
     * 修改年度专项信息
     *
     * @param pmsYearlySpecialProject 年度专项信息
     * @return 结果
     */
    @Override
    public boolean updatePmsYearlySpecialProject(PmsYearlySpecialProject pmsYearlySpecialProject) {
        if (pmsYearlySpecialProject.getStartDate() == null) {
            pmsYearlySpecialProject.setStartDate("");
        }
        if (pmsYearlySpecialProject.getEndDate() == null) {
            pmsYearlySpecialProject.setEndDate("");
        }
        pmsYearlySpecialProject.setUpdateBy(LoginInfo.getCurEmployeeCode());
        return this.updateById(pmsYearlySpecialProject);
    }

    /**
     * 批量删除年度专项信息（逻辑删除）
     *
     * @param ids 需要删除的年度专项信息主键
     * @return 结果
     */
    @Override
    public boolean deletePmsYearlySpecialProjectByIds(Long[] ids) {
        String employeeCode = LoginInfo.getCurEmployeeCode();
        LambdaUpdateWrapper<PmsYearlySpecialProject> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(PmsYearlySpecialProject::getDel, 1)
                .set(PmsYearlySpecialProject::getUpdateBy, employeeCode)
                .in(ids.length > 0, PmsYearlySpecialProject::getYearlySpecialProjectId, Arrays.asList(ids));
        return this.update(null, updateWrapper);
    }

    /**
     * 删除年度专项信息信息（逻辑删除）
     *
     * @param id 年度专项信息主键
     * @return 结果
     */
    @Override
    public boolean deletePmsYearlySpecialProjectById(Long id) {
        String employeeCode = LoginInfo.getCurEmployeeCode();
        LambdaUpdateWrapper<PmsYearlySpecialProject> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(PmsYearlySpecialProject::getDel, 1)
                .set(PmsYearlySpecialProject::getUpdateBy, employeeCode)
                .eq(PmsYearlySpecialProject::getYearlySpecialProjectId, id);
        return this.update(null, updateWrapper);
    }

    @Override
    public boolean updateOperation(PmsYearlySpecialProject pmsYearlySpecialProject) {
        pmsYearlySpecialProject.setUpdateBy(LoginInfo.getCurEmployeeCode());
        return this.updateById(pmsYearlySpecialProject);
    }

    /**
     * Entity转VO
     *
     * @param entity 实体对象
     * @return VO对象
     */
    private PmsYearlySpecialProjectVO convertToVO(PmsYearlySpecialProject entity) {
        PmsYearlySpecialProjectVO vo = new PmsYearlySpecialProjectVO();
        BeanUtils.copyProperties(entity, vo);
        return vo;
    }
}

