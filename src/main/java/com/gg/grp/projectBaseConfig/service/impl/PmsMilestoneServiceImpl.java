package com.gg.grp.projectBaseConfig.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.projectBaseConfig.mapper.PmsMilestoneMapper;
import com.gg.grp.projectBaseConfig.model.dto.PmsMilestoneDTO;
import com.gg.grp.projectBaseConfig.model.pojo.PmsMilestone;
import com.gg.grp.projectBaseConfig.model.vo.PmsMilestoneVO;
import com.gg.grp.projectBaseConfig.service.IPmsMilestoneService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 里程碑信息Service实现
 *
 * @author shan
 * @date 2025-11-18
 */
@Service
public class PmsMilestoneServiceImpl extends ServiceImpl<PmsMilestoneMapper, PmsMilestone>
        implements IPmsMilestoneService {

    @Override
    public IPage<PmsMilestoneVO> selectPmsMilestonePage(PmsMilestoneDTO dto) {
        Page<PmsMilestone> page = dto.getPage();
        String gsdm = LoginInfo.getCurrCorpCode();

        LambdaQueryWrapper<PmsMilestone> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(StringUtils.hasText(dto.getKjnd()), PmsMilestone::getKjnd, dto.getKjnd())
                .like(StringUtils.hasText(dto.getMilestoneCode()), PmsMilestone::getMilestoneCode, dto.getMilestoneCode())
                .like(StringUtils.hasText(dto.getStatusName()), PmsMilestone::getStatusName, dto.getStatusName())
                .eq(PmsMilestone::getGsdm, gsdm)
                .orderByDesc(PmsMilestone::getMilestoneCode);

        IPage<PmsMilestone> entityPage = this.page(page, queryWrapper);
        Page<PmsMilestoneVO> voPage = new Page<>(entityPage.getCurrent(), entityPage.getSize(), entityPage.getTotal());
        List<PmsMilestoneVO> voList = entityPage.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        voPage.setRecords(voList);
        return voPage;
    }

    @Override
    public PmsMilestoneVO selectPmsMilestoneById(Long id) {
        PmsMilestone entity = this.getById(id);
        return entity != null ? convertToVO(entity) : null;
    }

    @Override
    public boolean insertPmsMilestone(PmsMilestone entity) {
        entity.setGsdm(LoginInfo.getCurrCorpCode());
        entity.setCreateBy(LoginInfo.getCurEmployeeCode());
        return this.save(entity);
    }

    @Override
    public boolean updatePmsMilestone(PmsMilestone entity) {
        entity.setUpdateBy(LoginInfo.getCurEmployeeCode());
        return this.updateById(entity);
    }

    @Override
    public boolean deletePmsMilestoneByIds(Long[] ids) {
        if (ids == null || ids.length == 0) {
            return false;
        }
        String employeeCode = LoginInfo.getCurEmployeeCode();
        LambdaUpdateWrapper<PmsMilestone> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(PmsMilestone::getDel, 1)
                .set(PmsMilestone::getUpdateBy, employeeCode)
                .in(PmsMilestone::getMilestoneId, Arrays.asList(ids));
        return this.update(null, updateWrapper);
    }

    @Override
    public boolean deletePmsMilestoneById(Long id) {
        String employeeCode = LoginInfo.getCurEmployeeCode();
        LambdaUpdateWrapper<PmsMilestone> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(PmsMilestone::getDel, 1)
                .set(PmsMilestone::getUpdateBy, employeeCode)
                .eq(PmsMilestone::getMilestoneId, id);
        return this.update(null, updateWrapper);
    }

    private PmsMilestoneVO convertToVO(PmsMilestone entity) {
        PmsMilestoneVO vo = new PmsMilestoneVO();
        BeanUtils.copyProperties(entity, vo);
        return vo;
    }
}




