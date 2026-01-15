package com.gg.grp.project.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.AuditStatusConstants;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BillCheckStatusEnum;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.check.interfacefile.ProjectUpdateAudit;
import com.gg.grp.check.param.AuditParam;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.check.service.CheckBillMet;
import com.gg.grp.check.vo.CheckBillVO;
import com.gg.grp.project.dto.PmsFundsSourceDTO;
import com.gg.grp.project.dto.PmsXmylxDTO;
import com.gg.grp.project.mapStruct.PmsFundsSourceDVMapStruct;
import com.gg.grp.project.mapStruct.PmsXmylxDVMapStruct;
import com.gg.grp.project.mapStruct.PmsXmylxEDMapStruct;
import com.gg.grp.project.mapper.PmsXmylxEntityMapper;
import com.gg.grp.project.model.PmsXmylxEntity;
import com.gg.grp.project.param.ProjectPreParam;
import com.gg.grp.project.param.ProjectPreQueryParams;
import com.gg.grp.project.service.PmsFundsSourceEntityService;
import com.gg.grp.project.service.PmsXmylxEntityService;
import com.gg.grp.project.vo.PmsFundsSourceVO;
import com.gg.grp.project.vo.PmsXmylxVO;
import com.gg.grp.project.vo.ProjectStatisticsVO;
import com.gg.grp.projectLife.Interface.ProjectLifeService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 项目预立项Service实现
 *
 * @author: shan
 * @description 针对表【PMS_XMYLX(项目预立项表)】的数据库操作Service实现
 * @createDate 2025-11-14
 */
@Service("pmsXmylxEntityServiceImpl")
public class PmsXmylxEntityServiceImpl extends ServiceImpl<PmsXmylxEntityMapper, PmsXmylxEntity>
        implements PmsXmylxEntityService, ProjectLifeService, ProjectUpdateAudit, CheckBillMet {

    @Autowired
    private PmsXmylxEDMapStruct pmsXmylxEDMapStruct;

    @Autowired
    private PmsXmylxDVMapStruct pmsXmylxDVMapStruct;

    @Autowired
    private PmsFundsSourceEntityService pmsFundsSourceEntityService;

    @Autowired
    private PmsFundsSourceDVMapStruct pmsFundsSourceDVMapStruct;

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
            dto.setFlowCode(DocumentStatus.PMB.getFlowCode());
            dto.setXmbh(xmbh);
            dto.setShzt(1);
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
        if (queryParams.getBxxm() != null) {
            params.put("bxxm", queryParams.getBxxm());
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
    public Long findCheckBillTotal(QueryCheckParam param) {
        return baseMapper.findCheckBillTotal(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName());
    }

    @Override
    public List<CheckBillVO> queryCheckBill(QueryCheckParam param) {
        return queryCheckBill(param, 0L, 0L);
    }

    @Override
    public List<CheckBillVO> queryCheckBill(QueryCheckParam param, Long rn, Long total) {
        return baseMapper.queryCheckBill(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                        rn, total, LoginInfo.getCurrEmployeeCode(), LoginInfo.getCurrEmployeeName()).stream()
                .map(item -> {
                    if (item != null) {
                        JSONArray jsonArray = new JSONArray();
                        CheckBillVO checkBillVO = new CheckBillVO();
                        BeanUtils.copyProperties(item, checkBillVO);
                        JSONObject json1 = new JSONObject();
                        json1.put(AuditStatusConstants.LABEL_KEY, "年度");
                        json1.put(AuditStatusConstants.VALUE_KEY, item.getYear());
                        JSONObject json2 = new JSONObject();
                        json2.put(AuditStatusConstants.LABEL_KEY, "类型");
                        json2.put(AuditStatusConstants.VALUE_KEY, item.getXmlx());
                        JSONObject json3 = new JSONObject();
                        json3.put(AuditStatusConstants.LABEL_KEY, "项目名称");
                        json3.put(AuditStatusConstants.VALUE_KEY, item.getBillName());
                        JSONObject json4 = new JSONObject();
                        json4.put(AuditStatusConstants.LABEL_KEY, "申报部门");
                        json4.put(AuditStatusConstants.VALUE_KEY, item.getSbbmmc());
                        JSONObject json5 = new JSONObject();
                        json5.put(AuditStatusConstants.LABEL_KEY, "项目负责人");
                        json5.put(AuditStatusConstants.VALUE_KEY, item.getXmfzrmc());
                        JSONObject json6 = new JSONObject();
                        json6.put(AuditStatusConstants.LABEL_KEY, "项目性质");
                        json6.put(AuditStatusConstants.VALUE_KEY, item.getXmxz());
                        JSONObject json7 = new JSONObject();
                        json7.put(AuditStatusConstants.LABEL_KEY, "项目计划预算");
                        json7.put(AuditStatusConstants.VALUE_KEY, item.getMoney());
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        jsonArray.add(json4);
                        jsonArray.add(json5);
                        jsonArray.add(json6);
                        jsonArray.add(json7);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.PMS.getComment());
                        checkBillVO.setBillTypeId(BillnoType.PMS.getBillType());
                        return checkBillVO;
                    }
                    return null;
                }).filter(item -> item != null).collect(Collectors.toList());
    }

    @Override
    public Long findLogTotal(QueryCheckParam param) {
        return baseMapper.findLogTotal(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                LoginInfo.getCurrEmployeeCode());
    }

    @Override
    public List<CheckBillVO> queryCheckedBill(QueryCheckParam param) {
        return queryCheckedBill(param, 0L, 0L);
    }

    @Override
    public List<CheckBillVO> queryCheckedBill(QueryCheckParam param, Long rn, Long total) {
        return baseMapper.queryCheckedBill(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                        rn, total, LoginInfo.getCurrEmployeeCode(), LoginInfo.getCurrEmployeeName()).stream()
                .map(item -> {
                    if (item != null) {
                        JSONArray jsonArray = new JSONArray();
                        CheckBillVO checkBillVO = new CheckBillVO();
                        BeanUtils.copyProperties(item, checkBillVO);
                        JSONObject json1 = new JSONObject();
                        json1.put(AuditStatusConstants.LABEL_KEY, "年度");
                        json1.put(AuditStatusConstants.VALUE_KEY, item.getYear());
                        JSONObject json2 = new JSONObject();
                        json2.put(AuditStatusConstants.LABEL_KEY, "类型");
                        json2.put(AuditStatusConstants.VALUE_KEY, item.getXmlx());
                        JSONObject json3 = new JSONObject();
                        json3.put(AuditStatusConstants.LABEL_KEY, "项目名称");
                        json3.put(AuditStatusConstants.VALUE_KEY, item.getBillName());
                        JSONObject json4 = new JSONObject();
                        json4.put(AuditStatusConstants.LABEL_KEY, "申报部门");
                        json4.put(AuditStatusConstants.VALUE_KEY, item.getSbbmmc());
                        JSONObject json5 = new JSONObject();
                        json5.put(AuditStatusConstants.LABEL_KEY, "项目负责人");
                        json5.put(AuditStatusConstants.VALUE_KEY, item.getXmfzrmc());
                        JSONObject json6 = new JSONObject();
                        json6.put(AuditStatusConstants.LABEL_KEY, "项目性质");
                        json6.put(AuditStatusConstants.VALUE_KEY, item.getXmxz());
                        JSONObject json7 = new JSONObject();
                        json7.put(AuditStatusConstants.LABEL_KEY, "项目计划预算");
                        json7.put(AuditStatusConstants.VALUE_KEY, item.getMoney());
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        jsonArray.add(json4);
                        jsonArray.add(json5);
                        jsonArray.add(json6);
                        jsonArray.add(json7);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.PMS.getComment());
                        checkBillVO.setBillTypeId(BillnoType.PMS.getBillType());
                        return checkBillVO;
                    }
                    return null;
                }).filter(item -> item != null).collect(Collectors.toList());
    }

    @Override
    public Object getDetail(String projectId, Long moduleId, String moduleNO) {
        PmsXmylxDTO pmsXmylxDTO = findByXmbh(moduleNO);
        PmsXmylxVO pmsXmylxVO = pmsXmylxDVMapStruct.toVO(pmsXmylxDTO);

        List<PmsFundsSourceDTO> fundsSourceDTOS = pmsFundsSourceEntityService.findByBid(moduleNO);
        List<PmsFundsSourceVO> fundsSourceVOS = pmsFundsSourceDVMapStruct.toVO(fundsSourceDTOS);

        ProjectPreParam param = new ProjectPreParam();
        param.setBaseInfo(pmsXmylxVO);
        param.setFundsSourceList(fundsSourceVOS);
        return param;
    }


    @Override
    public Long findMyApplicationsTotal(QueryCheckParam param) {
        return baseMapper.findMyApplicationsTotal(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName());
    }

    @Override
    public List<CheckBillVO> queryMyApplications(QueryCheckParam param) {
        return queryMyApplications(param, 0L, 0L);
    }

    @Override
    public List<CheckBillVO> queryMyApplications(QueryCheckParam param, Long rn, Long total) {
        return baseMapper.queryMyApplications(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                        rn, total, LoginInfo.getCurrEmployeeCode(), LoginInfo.getCurrEmployeeName()).stream()
                .map(item -> {
                    if (item != null) {
                        JSONArray jsonArray = new JSONArray();
                        CheckBillVO checkBillVO = new CheckBillVO();
                        BeanUtils.copyProperties(item, checkBillVO);
                        JSONObject json1 = new JSONObject();
                        json1.put(AuditStatusConstants.LABEL_KEY, "年度");
                        json1.put(AuditStatusConstants.VALUE_KEY, item.getYear());
                        JSONObject json2 = new JSONObject();
                        json2.put(AuditStatusConstants.LABEL_KEY, "类型");
                        json2.put(AuditStatusConstants.VALUE_KEY, item.getXmlx());
                        JSONObject json3 = new JSONObject();
                        json3.put(AuditStatusConstants.LABEL_KEY, "项目名称");
                        json3.put(AuditStatusConstants.VALUE_KEY, item.getBillName());
                        JSONObject json4 = new JSONObject();
                        json4.put(AuditStatusConstants.LABEL_KEY, "申报部门");
                        json4.put(AuditStatusConstants.VALUE_KEY, item.getSbbmmc());
                        JSONObject json5 = new JSONObject();
                        json5.put(AuditStatusConstants.LABEL_KEY, "项目负责人");
                        json5.put(AuditStatusConstants.VALUE_KEY, item.getXmfzrmc());
                        JSONObject json6 = new JSONObject();
                        json6.put(AuditStatusConstants.LABEL_KEY, "项目性质");
                        json6.put(AuditStatusConstants.VALUE_KEY, item.getXmxz());
                        JSONObject json7 = new JSONObject();
                        json7.put(AuditStatusConstants.LABEL_KEY, "项目计划预算");
                        json7.put(AuditStatusConstants.VALUE_KEY, item.getMoney());
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        jsonArray.add(json4);
                        jsonArray.add(json5);
                        jsonArray.add(json6);
                        jsonArray.add(json7);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.PMS.getComment());
                        checkBillVO.setBillTypeId(BillnoType.PMS.getBillType());
                        return checkBillVO;
                    }
                    return null;
                }).filter(item -> item != null).collect(Collectors.toList());
    }

    @Override
    public Long findMyPendingTasksTotal(QueryCheckParam param) {
        param.setStatus(BillCheckStatusEnum.SAVE.getStatus());
        return findMyApplicationsTotal( param);
    }

    @Override
    public List<CheckBillVO> queryMyPendingTasks(QueryCheckParam param) {
        param.setStatus(BillCheckStatusEnum.SAVE.getStatus());
        return queryMyApplications(param, 0L, 0L);
    }

    @Override
    public List<CheckBillVO> queryMyPendingTasks(QueryCheckParam param, Long rn, Long total) {
        param.setStatus(BillCheckStatusEnum.SAVE.getStatus());
        return queryMyApplications(param, rn, total);
    }
}


