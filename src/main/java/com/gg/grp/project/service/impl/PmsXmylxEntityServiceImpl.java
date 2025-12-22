package com.gg.grp.project.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.check.param.AuditParam;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.check.service.CheckBillMet;
import com.gg.grp.check.vo.CheckBillVO;
import com.gg.grp.project.dto.PmsXmylxDTO;
import com.gg.grp.project.mapStruct.PmsXmylxEDMapStruct;
import com.gg.grp.project.mapper.PmsXmylxEntityMapper;
import com.gg.grp.project.model.PmsXmylxEntity;
import com.gg.grp.project.param.ProjectPreQueryParams;
import com.gg.grp.project.service.PmsXmylxEntityService;
import com.gg.grp.project.vo.ProjectStatisticsVO;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * 项目预立项Service实现
 *
 * @author: shan
 * @description 针对表【PMS_XMYLX(项目预立项表)】的数据库操作Service实现
 * @createDate 2025-11-14
 */
@Service("pmsXmylxEntityServiceImpl")
public class PmsXmylxEntityServiceImpl extends ServiceImpl<PmsXmylxEntityMapper, PmsXmylxEntity>
        implements PmsXmylxEntityService, CheckBillMet {

    @Autowired
    private PmsXmylxEDMapStruct pmsXmylxEDMapStruct;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public PmsXmylxDTO saveOne(PmsXmylxDTO dto, Integer xmlsh, String xmbh) {
        try {
            // 设置创建相关信息
            dto.setGsdm(LoginInfo.getCurrCorpCode());
            dto.setKjnd(LoginInfo.getCurrAccountantYear());
            dto.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
            dto.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
            dto.setXmlsh(xmlsh);
            dto.setXmbh(xmbh);
            dto.setSbzt("未申报");

            PmsXmylxEntity entity = pmsXmylxEDMapStruct.toEntity(dto);
            boolean saved = save(entity);
            if (saved) {
                return pmsXmylxEDMapStruct.toDTO(entity);
            } else {
                throw new GlobalException("保存异常");
            }
        } catch (Exception e) {
            throw new GlobalException("保存异常: " + e.getMessage());
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public PmsXmylxDTO findByXmbh(String xmbh) {
        LambdaQueryWrapper<PmsXmylxEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(PmsXmylxEntity::getXmbh, xmbh)
                .eq(PmsXmylxEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(PmsXmylxEntity::getDel, 0)
                .eq(PmsXmylxEntity::getKjnd, LoginInfo.getCurrAccountantYear());
        PmsXmylxEntity entity = getOne(ew);
        return entity != null ? pmsXmylxEDMapStruct.toDTO(entity) : null;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public PmsXmylxDTO findByXmlshAndXmbh(Integer xmlsh, String xmbh) {
        LambdaQueryWrapper<PmsXmylxEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(PmsXmylxEntity::getXmlsh, xmlsh)
                .eq(PmsXmylxEntity::getXmbh, xmbh)
                .eq(PmsXmylxEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(PmsXmylxEntity::getDel, 0)
                .eq(PmsXmylxEntity::getKjnd, LoginInfo.getCurrAccountantYear());
        PmsXmylxEntity entity = getOne(ew);
        return entity != null ? pmsXmylxEDMapStruct.toDTO(entity) : null;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public PmsXmylxDTO updateOne(PmsXmylxDTO dto, Integer xmlsh, String xmbh) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();

        // 设置更新相关信息
        dto.setUpdatePeopleId(LoginInfo.getCurrEmployeeCode());
        dto.setUpdatePeopleName(LoginInfo.getCurrEmployeeName());

        PmsXmylxEntity entity = pmsXmylxEDMapStruct.toEntity(dto);

        LambdaUpdateWrapper<PmsXmylxEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(PmsXmylxEntity::getXmlsh, xmlsh)
                .eq(PmsXmylxEntity::getXmbh, xmbh)
                .eq(PmsXmylxEntity::getGsdm, gsdm)
                .eq(PmsXmylxEntity::getDel, 0)
                .eq(PmsXmylxEntity::getKjnd, kjnd);

        boolean updated = update(entity, ew);
        if (updated) {
            return findByXmlshAndXmbh(xmlsh, xmbh);
        } else {
            throw new GlobalException("更新异常");
        }
    }

    @Override
    public void updateSbzt(String xmbh, String status) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        LambdaUpdateWrapper<PmsXmylxEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(PmsXmylxEntity::getXmbh, xmbh)
                .eq(PmsXmylxEntity::getGsdm, gsdm)
                .eq(PmsXmylxEntity::getDel, 0)
                .eq(PmsXmylxEntity::getKjnd, kjnd)
                .set(PmsXmylxEntity::getSbzt, status);
        update(ew);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void del(String xmbh) {
        LambdaUpdateWrapper<PmsXmylxEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(PmsXmylxEntity::getXmbh, xmbh)
                .eq(PmsXmylxEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(PmsXmylxEntity::getDel, 0)
                .eq(PmsXmylxEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .set(PmsXmylxEntity::getDel, 1)
                .set(PmsXmylxEntity::getDelPeopleId, LoginInfo.getCurrEmployeeCode())
                .set(PmsXmylxEntity::getDelPeopleName, LoginInfo.getCurrEmployeeName())
                .set(PmsXmylxEntity::getDelTime, LocalDateTime.now());
        boolean updated = update(ew);
        if (!updated) {
            throw new GlobalException("删除异常");
        }
    }

    /**
     * 获取最新项目编号
     *
     * @return
     */
    @Override
    public String getNewXmbh(String gsdm, String kjnd) {
        String newXmbh = "PMS" + LoginInfo.getCurrAccountantYear();

        Map<String, Object> params = new HashMap<>();
        params.put("gsdm", gsdm);
        params.put("kjnd", kjnd);
        Integer newXmlsh = baseMapper.getNewXmlsh(params);

        if (newXmlsh == null) {
            newXmbh = newXmbh.concat("000001");
        } else {
            newXmbh = newXmbh.concat(StringUtils.leftPad(String.valueOf(newXmlsh), 6, "0"));
        }

        return newXmbh;
    }

    @Override
    public Integer getNewXmlsh(String gsdm, String kjnd) {
        Map<String, Object> params = new HashMap<>();
        params.put("gsdm", gsdm);
        params.put("kjnd", kjnd);
        Integer newXmlsh = baseMapper.getNewXmlsh(params);

        if (newXmlsh == null) {
            newXmlsh = 1;
        }
        return newXmlsh;
    }

    @Override
    public PageInfo<PmsXmylxDTO> queryPreList(ProjectPreQueryParams queryParams) {
        // 构建查询参数
        Map<String, Object> params = new HashMap<>();
        params.put("gsdm", LoginInfo.getCurrCorpCode());

        // 添加查询条件
        if (StringUtils.isNotBlank(queryParams.getKjnd())) {
            params.put("kjnd", queryParams.getKjnd());
        }
        if (StringUtils.isNotBlank(queryParams.getXmbh())) {
            params.put("xmbh", queryParams.getXmbh());
        }
        if (StringUtils.isNotBlank(queryParams.getXmmc())) {
            params.put("xmmc", queryParams.getXmmc());
        }
        if (StringUtils.isNotBlank(queryParams.getJscybmmc())) {
            params.put("jscybmmc", queryParams.getJscybmmc());
        }
        if (StringUtils.isNotBlank(queryParams.getXmfzrmc())) {
            params.put("xmfzrmc", queryParams.getXmfzrmc());
        }
        if (StringUtils.isNotBlank(queryParams.getSbzt())) {
            params.put("sbzt", queryParams.getSbzt());
        }
        if (StringUtils.isNotBlank(queryParams.getZxdm())) {
            params.put("zxdm", queryParams.getZxdm());
        }
        if (StringUtils.isNotBlank(queryParams.getZxmc())) {
            params.put("zxmc", queryParams.getZxmc());
        }
        if (StringUtils.isNotBlank(queryParams.getZxlxdm())) {
            params.put("zxlxdm", queryParams.getZxlxdm());
        }
        if (StringUtils.isNotBlank(queryParams.getZxlxmc())) {
            params.put("zxlxmc", queryParams.getZxlxmc());
        }
        if (queryParams.getStartTime() != null) {
            params.put("startTime", queryParams.getStartTime());
        }
        if (queryParams.getEndTime() != null) {
            params.put("endTime", queryParams.getEndTime());
        }

        // 执行分页查询
        PageHelper.startPage(queryParams.getPageNum(), queryParams.getPageSize());
        List<PmsXmylxEntity> entities = baseMapper.queryPreList(params);
        PageInfo<PmsXmylxEntity> pageInfo = new PageInfo<>(entities);

        // 转换为DTO
        PageInfo<PmsXmylxDTO> result = new PageInfo<>();
        result.setTotal(pageInfo.getTotal());
        result.setPageNum(pageInfo.getPageNum());
        result.setPageSize(pageInfo.getPageSize());
        result.setPages(pageInfo.getPages());
        result.setList(pmsXmylxEDMapStruct.toDTO(entities));

        return result;
    }

    @Override
    public List<ProjectStatisticsVO> queryProjectStatistics() {
        return baseMapper.queryProjectStatistics(LoginInfo.getCurrEmployeeCode());
    }

    @Override
    public PageInfo<PmsXmylxDTO> queryBxxmList(ProjectPreQueryParams queryParams) {
        // 构建查询参数
        Map<String, Object> params = new HashMap<>();
        params.put("gsdm", LoginInfo.getCurrCorpCode());
        
        // 添加查询条件
        if (StringUtils.isNotBlank(queryParams.getKjnd())) {
            params.put("kjnd", queryParams.getKjnd());
        }
        if (StringUtils.isNotBlank(queryParams.getXmbh())) {
            params.put("xmbh", queryParams.getXmbh());
        }
        if (StringUtils.isNotBlank(queryParams.getXmmc())) {
            params.put("xmmc", queryParams.getXmmc());
        }
        if (StringUtils.isNotBlank(queryParams.getJscybmmc())) {
            params.put("jscybmmc", queryParams.getJscybmmc());
        }
        if (StringUtils.isNotBlank(queryParams.getXmfzrmc())) {
            params.put("xmfzrmc", queryParams.getXmfzrmc());
        }
        if (StringUtils.isNotBlank(queryParams.getSbzt())) {
            params.put("sbzt", queryParams.getSbzt());
        }
        if (StringUtils.isNotBlank(queryParams.getZxdm())) {
            params.put("zxdm", queryParams.getZxdm());
        }
        if (StringUtils.isNotBlank(queryParams.getZxmc())) {
            params.put("zxmc", queryParams.getZxmc());
        }
        if (StringUtils.isNotBlank(queryParams.getZxlxdm())) {
            params.put("zxlxdm", queryParams.getZxlxdm());
        }
        if (StringUtils.isNotBlank(queryParams.getZxlxmc())) {
            params.put("zxlxmc", queryParams.getZxlxmc());
        }
        if (queryParams.getStartTime() != null) {
            params.put("startTime", queryParams.getStartTime());
        }
        if (queryParams.getEndTime() != null) {
            params.put("endTime", queryParams.getEndTime());
        }

        // 执行分页查询
        PageHelper.startPage(queryParams.getPageNum(), queryParams.getPageSize());
        List<PmsXmylxEntity> entities = baseMapper.queryBxxmList(params);
        PageInfo<PmsXmylxEntity> pageInfo = new PageInfo<>(entities);
        
        // 转换为DTO
        PageInfo<PmsXmylxDTO> result = new PageInfo<>();
        result.setTotal(pageInfo.getTotal());
        result.setPageNum(pageInfo.getPageNum());
        result.setPageSize(pageInfo.getPageSize());
        result.setPages(pageInfo.getPages());
        result.setList(pmsXmylxEDMapStruct.toDTO(entities));
        
        return result;
    }

    @Override
    public void updateState(AuditParam param, String flowCode, Integer shzt, Integer currSHJD, Integer nextSHJD) {
        PmsXmylxDTO dto = Optional.ofNullable(findByXmbh(param.getBillNo()))
                .orElseThrow(() -> new GlobalException("项目预立项不存在！"));
        dto.setShzt(shzt);
        dto.setCurrentShjd(currSHJD);
        dto.setNextShjd(nextSHJD);
        dto.setFlowCode(flowCode);
        dto.setUpdatePeopleId(LoginInfo.getCurrEmployeeCode());
        dto.setUpdatePeopleName(LoginInfo.getCurrEmployeeName());
        dto.setUpdateTime(LocalDateTime.now());

        if (StringUtils.isNotBlank(param.getCzmc())) {
            switch (param.getCzmc()) {
                case "提交":
                    dto.setSsrid(LoginInfo.getCurrEmployeeCode());
                    dto.setSsrmc(LoginInfo.getCurrEmployeeName());
                    dto.setSsrq(LocalDateTime.now());
                    break;
                case "审核":
                    dto.setShrid(LoginInfo.getCurrEmployeeCode());
                    dto.setShrmc(LoginInfo.getCurrEmployeeName());
                    dto.setShrq(LocalDateTime.now());
                    break;
                default:
                    break;
            }
        }
        PmsXmylxEntity entity = pmsXmylxEDMapStruct.toEntity(dto);
        updateById(entity);
    }

    @Override
    public Object getByIdOrBh(Long id, String bh) {
        if (id != null) {
            return getById(id);
        }
        if (bh != null) {
            return findByXmbh(bh);
        }
        return null;
    }

    @Override
    public boolean validAuditNode(String mlid, String jdshtj, String kjnd, String gsdm) {
        return baseMapper.validAuditNode(mlid, jdshtj, kjnd, gsdm);
    }

    @Override
    public JSONObject findAuditorInfo(String mlid, String shtj, String kjnd, String gsdm) {
        return baseMapper.findAuditorInfo(mlid, shtj, kjnd, gsdm);
    }

    @Override
    public List<CheckBillVO> queryCheckBill(QueryCheckParam param) {
        // 项目预立项审核查询功能待实现
        return new java.util.ArrayList<>();
    }

    @Override
    public List<CheckBillVO> queryCheckBill(QueryCheckParam param, Long rn, Long total) {
        // 项目预立项审核查询功能待实现
        return new java.util.ArrayList<>();
    }

    @Override
    public Long findLogTotal(QueryCheckParam param) {
        // 项目预立项审核日志总数查询功能待实现
        return 0L;
    }

    @Override
    public List<CheckBillVO> queryCheckedBill(QueryCheckParam param) {
        // 项目预立项已审核查询功能待实现
        return new java.util.ArrayList<>();
    }

    @Override
    public List<CheckBillVO> queryCheckedBill(QueryCheckParam param, Long rn, Long total) {
        // 项目预立项已审核查询功能待实现
        return new java.util.ArrayList<>();
    }
}


