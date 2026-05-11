package com.gg.grp.subscribe.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.argument.dto.LzglXmxxDTO;
import com.gg.grp.argument.service.LzglXmxxEntityService;
import com.gg.grp.base.common.consts.AuditStatusConstants;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BillCheckStatusEnum;
import com.gg.grp.base.common.enums.BillEventType;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.check.interfacefile.ProjectUpdateAudit;
import com.gg.grp.check.mapper.CommonAuditMapper;
import com.gg.grp.check.param.AuditParam;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.check.service.CheckBillMet;
import com.gg.grp.check.vo.CheckBillVO;
import com.gg.grp.event.model.BillCommonEvent;
import com.gg.grp.project.dto.PmsFundsSourceDTO;
import com.gg.grp.project.dto.PmsGroupMemberDTO;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.mapStruct.PmsFundsSourceDVMapStruct;
import com.gg.grp.project.mapStruct.PmsGroupMemberDVMapStruct;
import com.gg.grp.project.mapStruct.PmsXmxxDVMapStruct;
import com.gg.grp.project.service.PmsFundsSourceEntityService;
import com.gg.grp.project.service.PmsGroupMemberEntityService;
import com.gg.grp.project.service.PmsXmxxEntityService;
import com.gg.grp.project.vo.PmsFundsSourceVO;
import com.gg.grp.project.vo.PmsGroupMemberVO;
import com.gg.grp.project.vo.PmsXmxxVO;
import com.gg.grp.projectLife.Interface.ProjectLifeService;
import com.gg.grp.subscribe.dto.SgProcurementInformationDTO;
import com.gg.grp.subscribe.dto.SgZjysmxDTO;
import com.gg.grp.subscribe.dto.SgglMlDTO;
import com.gg.grp.subscribe.mapStrust.SgProcurementInformationDVMapStruct;
import com.gg.grp.subscribe.mapStrust.SgZjysmxDVMapStrcut;
import com.gg.grp.subscribe.mapStrust.SgglMlDVMapStruct;
import com.gg.grp.subscribe.mapStrust.SgglMlEDMapStruct;
import com.gg.grp.subscribe.model.SgglMlEntity;
import com.gg.grp.subscribe.param.SubscribeBillParam;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import com.gg.grp.subscribe.service.SgProcurementInformationEntityService;
import com.gg.grp.subscribe.service.SgZjysmxEntityService;
import com.gg.grp.subscribe.service.SgglMlEntityService;
import com.gg.grp.subscribe.mapper.SgglMlEntityMapper;
import com.gg.grp.subscribe.vo.SgProcurementInformationVO;
import com.gg.grp.subscribe.vo.SgZjysmxVO;
import com.gg.grp.subscribe.vo.SgglMlVO;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
* @author 123
* @description 针对表【SGGL_ML(申购目录表)】的数据库操作Service实现
* @createDate 2025-12-09 19:24:59
*/
@Service("sgglMlEntityServiceImpl")
public class SgglMlEntityServiceImpl extends ServiceImpl<SgglMlEntityMapper, SgglMlEntity>
    implements SgglMlEntityService, ProjectLifeService,ProjectUpdateAudit, CheckBillMet {

    @Autowired
    private SgglMlEDMapStruct sgglMlEDMapStruct;
    @Autowired
    private PmsXmxxEntityService pmsXmxxService;
    @Autowired
    private CommonAuditMapper commonAuditMapper;
    @Autowired
    private SgglMlEntityService sgglMlEntityService;
    @Autowired
    private SgProcurementInformationEntityService sgProcurementInformationEntityService;
    @Autowired
    private SgZjysmxEntityService sgZjysmxEntityService;
    @Autowired
    private SgglMlDVMapStruct sgglMlDVMapStruct;
    @Autowired
    private SgProcurementInformationDVMapStruct sgProcurementInformationDVMapStruct;
    @Autowired
    private SgZjysmxDVMapStrcut sgZjysmxDVMapStrcut;
    @Autowired
    private PmsXmxxEntityService pmsXmxxEntityService;
    @Autowired
    private PmsXmxxDVMapStruct pmsXmxxDVMapStruct;
    @Autowired
    private LzglXmxxEntityService lzglXmxxEntityService;
    @Autowired
    private PmsFundsSourceEntityService pmsFundsSourceEntityService;
    @Autowired
    private PmsGroupMemberEntityService pmsGroupMemberEntityService;
    @Autowired
    private PmsFundsSourceDVMapStruct pmsFundsSourceDVMapStruct;
    @Autowired
    private PmsGroupMemberDVMapStruct pmsGroupMemberDVMapStruct;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;

    @Override
    public SgglMlDTO saveOne(SgglMlDTO sgglMlDTO, String djbh) {
        try {
            // 设置创建相关信息
            sgglMlDTO.setGsdm(LoginInfo.getCurrCorpCode());
            sgglMlDTO.setKjnd(LoginInfo.getCurrAccountantYear());
            sgglMlDTO.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
            sgglMlDTO.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
            sgglMlDTO.setCreateTime(LocalDateTime.now());
            sgglMlDTO.setDjbh(djbh);
            sgglMlDTO.setTbrdm(LoginInfo.getCurrEmployeeCode());
            sgglMlDTO.setTbrmc(LoginInfo.getCurrEmployeeName());
            sgglMlDTO.setTbbmdm(LoginInfo.getCurrDeptCode());
            sgglMlDTO.setTbbmmc(LoginInfo.getCurrDeptName());
            sgglMlDTO.setFlowCode(DocumentStatus.SGB.getFlowCode());
            sgglMlDTO.setShzt(BillCheckStatusEnum.SAVE.getStatus());
            sgglMlDTO.setDel(false);
            sgglMlDTO.setCurrentShjd(AuditStatusConstants.CURRENT_CHECK_NODE);
            sgglMlDTO.setNextShjd(AuditStatusConstants.START_CHECK_NODE);
            SgglMlEntity entity = sgglMlEDMapStruct.toEntity(sgglMlDTO);
            entity.setId(null);
            boolean saved = save(entity);
            if (saved) {
                return findByDjbh(djbh);
            } else {
                throw new GlobalException("保存异常");
            }
        } catch (Exception e) {
            throw new GlobalException("保存异常: " + e.getMessage());
        }
    }

    @Override
    public SgglMlDTO findByDjbh(String djbh) {
        LambdaQueryWrapper<SgglMlEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SgglMlEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(SgglMlEntity::getDel, false)
                .eq(SgglMlEntity::getDjbh, djbh);
        SgglMlEntity entity = getOne(wrapper);
        return sgglMlEDMapStruct.toDTO(entity);
    }
    @Override
    public SgglMlDTO findByXmbh(String xmbh) {
        LambdaQueryWrapper<SgglMlEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SgglMlEntity::getGsdm, LoginInfo.getCurrCorpCode())
//                .eq(SgglMlEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .eq(SgglMlEntity::getDel, false)
                .eq(SgglMlEntity::getXmbh, xmbh)
                .orderByDesc(SgglMlEntity::getCreateTime);
        List<SgglMlEntity> list = list(wrapper);
        if (list.isEmpty()) {
            return null;
        }else {
            return sgglMlEDMapStruct.toDTO(list.get(0));
        }
    }

    @Override
    public SgglMlDTO updateOne(SgglMlDTO sgglMlDTO, String djbh) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();

        // 设置更新相关信息
        sgglMlDTO.setUpdatePeopleId(LoginInfo.getCurrEmployeeCode());
        sgglMlDTO.setUpdatePeopleName(LoginInfo.getCurrEmployeeName());
        sgglMlDTO.setUpdateTime(LocalDateTime.now());
        sgglMlDTO.setShzt(BillCheckStatusEnum.SAVE.getStatus());

        SgglMlEntity entity = sgglMlEDMapStruct.toEntity(sgglMlDTO);

        LambdaUpdateWrapper<SgglMlEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(SgglMlEntity::getDjbh, djbh)
                .eq(SgglMlEntity::getGsdm, gsdm)
                .eq(SgglMlEntity::getDel, 0)
                .eq(SgglMlEntity::getKjnd, kjnd);
        boolean updated = update(entity, ew);
        if (updated) {
            return findByDjbh(djbh);
        } else {
            throw new GlobalException("系统异常，更新失败!");
        }
    }

    @Override
    public void del(String djbh) {
        LambdaUpdateWrapper<SgglMlEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(SgglMlEntity::getDjbh, djbh)
                .eq(SgglMlEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(SgglMlEntity::getDel, 0)
                .set(SgglMlEntity::getDel, 1)
                .set(SgglMlEntity::getDelPeopleId, LoginInfo.getCurrEmployeeCode())
                .set(SgglMlEntity::getDelPeopleName, LoginInfo.getCurrEmployeeName())
                .set(SgglMlEntity::getDelTime, LocalDateTime.now());
        boolean updated = update(ew);
        if (!updated) {
            throw new GlobalException("删除异常");
        }
    }

    @Override
    public String selectMaxDjbh() {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        String busiDate = LoginInfo.getCurrBusiDate();
        busiDate = busiDate.replace("-", "");
        busiDate = busiDate.substring(0,8);
        StringBuilder bef = new StringBuilder("SGB");
        LambdaQueryWrapper<SgglMlEntity> ew = new LambdaQueryWrapper<>();
        int maxBillCode = 0;
        ew.eq(SgglMlEntity::getGsdm, gsdm)
                .eq(SgglMlEntity::getKjnd, kjnd)
                .likeRight(SgglMlEntity::getDjbh, bef.append(busiDate))
                .orderByDesc(SgglMlEntity::getDjbh);

        List<SgglMlEntity> list = list(ew);
        if(!list.isEmpty()){
            SgglMlEntity sgglMlEntity = list.get(0);
            maxBillCode = Integer.parseInt(sgglMlEntity.getDjbh().substring(sgglMlEntity.getDjbh().length()-3, sgglMlEntity.getDjbh().length()));
        }
        int newBillCode = maxBillCode +1;
        String billCode = String.valueOf(newBillCode);
        while(true){
            if(billCode.length() == 3){
                break;
            }else{
                billCode = "0"+billCode;
            }
        }
        return bef.append(billCode).toString();
    }

    @Override
    public PageInfo<SgglMlVO> findSgList(SubscribeQryParam param) {

        String kjnd = LoginInfo.getCurrAccountantYear();
        String gsdm = LoginInfo.getCurrCorpCode();
        String zydm = LoginInfo.getCurEmployeeCode();

        PageHelper.startPage(param.getPageNum(), param.getPageSize());
        List<SgglMlVO> list =baseMapper.findSgList(param,gsdm,zydm);
        list.forEach(item -> {
            item.setXmfzrdm(stringToList(item.getFzrdm()));
            item.setXmfzrmc(stringToList(item.getFzrmc()));
            if (StringTool.isNotEmpty(item.getDjbh())){
                item.setSgzt("已申购");
            }else {
                item.setSgzt("未申购");
            }
        });
        return new PageInfo<>(list);
    }
    private List<String> stringToList(String value) {
        if (value == null || value.trim().isEmpty()) {
            return new ArrayList<>();
        }
        // 如果是JSON数组格式，去除方括号并按逗号分割
        String cleanedValue = value.trim();
        if (cleanedValue.startsWith("[") && cleanedValue.endsWith("]")) {
            String content = cleanedValue.substring(1, cleanedValue.length() - 1);
            return Arrays.stream(content.split(","))
                    .map(String::trim)
                    .collect(Collectors.toList());
        }
        // 如果不是JSON数组格式，按原逻辑处理
        return Collections.singletonList(value);
    }
    @Override
    public void updateState(AuditParam param, String flowCode, Integer shzt, Integer currSHJD, Integer nextSHJD) {
        SgglMlDTO entity = Optional.ofNullable(findByDjbh(param.getBillNo())).orElseThrow(() -> new GlobalException("项目申报单不存在！"));
        entity.setShzt(shzt);
        entity.setCurrentShjd(currSHJD);
        entity.setNextShjd(nextSHJD);
        entity.setFlowCode(flowCode);
        entity.setUpdatePeopleId(LoginInfo.getCurrEmployeeCode());
        entity.setUpdatePeopleName(LoginInfo.getCurrEmployeeName());
        entity.setUpdateTime(LocalDateTime.now());
        BillCommonEvent billCommonEvent = null;
        if (StringUtils.isNotBlank(param.getCzmc())) {
            switch (param.getCzmc()) {
                case "提交":
                    entity.setSsrid(LoginInfo.getCurrEmployeeCode());
                    entity.setSsrmc(LoginInfo.getCurrEmployeeName());
                    entity.setSsrq(LocalDateTime.now());
                    //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
                     billCommonEvent = new BillCommonEvent(this, DocumentStatus.YTJCG,
                            BillEventType.SGGLCOMMIT,Long.valueOf(entity.getId())
                            , entity.getDjbh(),entity.getXmbh(), null,DocumentStatus.SGJD.getModeCode());
                    applicationEventPublisher.publishEvent(billCommonEvent);
                    break;
                case "审核":
                    if (shzt == 4) {
                        //TODO 终审后修改金额 和附件
                        pmsXmxxService.updateLcztByXmbhList(entity.getXmbh(), 6);
                        //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
                         billCommonEvent = new BillCommonEvent(this, DocumentStatus.SGB,
                                BillEventType.SGBCHECK,Long.valueOf(entity.getId())
                                , entity.getDjbh(),entity.getXmbh(), null,DocumentStatus.SGJD.getModeCode());
                        applicationEventPublisher.publishEvent(billCommonEvent);
                    }
                    entity.setShrid(LoginInfo.getCurrEmployeeCode());
                    entity.setShrmc(LoginInfo.getCurrEmployeeName());
                    entity.setShrq(LocalDateTime.now());
                    break;
                default:
                    break;
            }
        }
        SgglMlEntity sgglMlEntity = sgglMlEDMapStruct.toEntity(entity);
        updateById(sgglMlEntity);
    }

    @Override
    public Object getByIdOrBh(Long id, String djbh) {
        if (id != null){
            return getById(id);
        }
        if (djbh != null){
            return findByDjbh(djbh);
        }
        return null;
    }

    @Override
    public boolean validAuditNode(String mlid, String jdshtj, String kjnd, String gsdm) {
        return commonAuditMapper.validAuditNodeCommon("JSXMK.SGGL_ML",
                mlid, jdshtj, kjnd, gsdm);
    }

    @Override
    public JSONObject findAuditorInfo(String mlid, String shtj, String kjnd, String gsdm) {
        return commonAuditMapper.findAuditorInfoCommon(mlid, shtj, kjnd, gsdm);
    }


    @Override
    public Object getDetail(String projectId, Long moduleId, String moduleNO) {
        SgglMlDTO sgglMlDTO = sgglMlEntityService.findByDjbh(moduleNO);
        SgglMlVO returnSgglMlVO = sgglMlDVMapStruct.toVO(sgglMlDTO);

        //查询项目项目信息补充表头信息
        PmsXmxxDTO xmxxDTO = pmsXmxxEntityService.findByXmbh(sgglMlDTO.getXmbh());
        PmsXmxxVO xmxxVO = pmsXmxxDVMapStruct.toVO(xmxxDTO);

        BeanUtils.copyProperties(xmxxVO, returnSgglMlVO);
        //查询论证阶段补充的项目信息
        LzglXmxxDTO lzglXmxxDTO = lzglXmxxEntityService.findByXmbh(sgglMlDTO.getXmbh());
        returnSgglMlVO.setIsdwhsd(lzglXmxxDTO.isIsdwhsd());
        returnSgglMlVO.setIsYbghsd(lzglXmxxDTO.isYbghsd());
        returnSgglMlVO.setShzt(sgglMlDTO.getShzt());
        returnSgglMlVO.setState(String.valueOf(sgglMlDTO.getShzt()));
        returnSgglMlVO.setDjbh(sgglMlDTO.getDjbh());


        List<SgProcurementInformationDTO> sgProcurementInformationDTOS = sgProcurementInformationEntityService.findByDjbh(sgglMlDTO.getDjbh());
        List<SgProcurementInformationVO> returnSgProcurementInformationVOList = sgProcurementInformationDVMapStruct.toVO(sgProcurementInformationDTOS);

        List<SgZjysmxDTO> sgZjysmxDTOS = sgZjysmxEntityService.findByDjbh(sgglMlDTO.getDjbh());
        List<SgZjysmxVO> returnSgZjysmxVOList = sgZjysmxDVMapStrcut.toVO(sgZjysmxDTOS);

        List<PmsFundsSourceDTO> pmsFundsSourceDTOS = pmsFundsSourceEntityService.findByBid(sgglMlDTO.getXmbh());
        List<PmsFundsSourceVO> returnFundsSourceVOS = pmsFundsSourceDVMapStruct.toVO(pmsFundsSourceDTOS);
        List<PmsGroupMemberDTO> pmsGroupMemberDTOS = pmsGroupMemberEntityService.findByBid(sgglMlDTO.getXmbh());
        List<PmsGroupMemberVO> returnGroupMemberVOS = pmsGroupMemberDVMapStruct.toVO(pmsGroupMemberDTOS);

        SubscribeBillParam param = new SubscribeBillParam();
        param.setSgglMlVO(returnSgglMlVO);
        param.setSgProcurementInformationVOList(returnSgProcurementInformationVOList);
        param.setSgZjysmxVOList(returnSgZjysmxVOList);
        param.setFundsSourceList(returnFundsSourceVOS);
        param.setGroupMemberList(returnGroupMemberVOS);
        return  param;
    }

    @Override
    public Long findCheckBillTotal(QueryCheckParam param) {
        return commonAuditMapper.findCheckBillTotal("JSXMK.SGGL_ML",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(),
                param,LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName());
    }

    @Override
    public List<CheckBillVO> queryCheckBill(QueryCheckParam param) {
        return queryCheckBill(param, 0L, 0L);
    }

    @Override
    public List<CheckBillVO> queryCheckBill(QueryCheckParam param, Long rn, Long total) {
        AtomicInteger xh = new AtomicInteger(1);
        return baseMapper.queryCheckBill(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                        rn, total, LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName()).stream()
                .map(item -> {
                    if (item != null) {
                        JSONArray jsonArray = new JSONArray();
                        CheckBillVO checkBillVO = new CheckBillVO();
                        BeanUtils.copyProperties(item, checkBillVO);
                        List<SgProcurementInformationDTO> sgmxDTOList = sgProcurementInformationEntityService.findByDjbh(item.getBillNo());
                        JSONObject json1 = new JSONObject();
                        json1.put("label", "年度");
                        json1.put("value", item.getSbnd() != null ? item.getSbnd() : "");
                        jsonArray.add(json1);
                        JSONObject json2 = new JSONObject();
                        json2.put("label", "项目名称");
                        json2.put("value", item.getXmmc() != null ? item.getXmmc() : "");
                        jsonArray.add(json2);
                        JSONObject json3 = new JSONObject();
                        json3.put("label", "资金执行预算");
                        json3.put("value", item.getZjzxys() != null ? item.getZjzxys() : 0);
                        jsonArray.add(json3);
                        sgmxDTOList.forEach(sgmxDTO -> {
                            int increment = xh.getAndIncrement();
                            JSONObject json4 = new JSONObject();
                            json4.put("label", "采购方案名称" + "-" + increment);
                            json4.put("value",sgmxDTO.getCgfamc());
                            JSONObject json5 = new JSONObject();
                            json5.put("label","采购金额"+ "-" + increment);
                            json5.put("value",sgmxDTO.getCgMoney());
                            jsonArray.add(json4);
                            jsonArray.add(json5);
                        });
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.SGB.getComment());
                        checkBillVO.setBillTypeId(BillnoType.SGB.getBillType());
                        return checkBillVO;
                    }
                    return null;
                }).collect(Collectors.toList());
    }

    @Override
    public Long findLogTotal(QueryCheckParam param) {
        return commonAuditMapper.findLogTotal("JSXMK.SGGL_ML",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                LoginInfo.getCurrEmployeeCode());
    }

    @Override
    public List<CheckBillVO> queryCheckedBill(QueryCheckParam param) {
        return queryCheckedBill(param, 0L, 0L);
    }

    @Override
    public List<CheckBillVO> queryCheckedBill(QueryCheckParam param, Long rn, Long total) {
        AtomicInteger xh = new AtomicInteger(1);
        return baseMapper.queryCheckedBill(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                        rn, total, LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName()).stream()
                .map(item -> {
                    if (item != null) {
                        JSONArray jsonArray = new JSONArray();
                        CheckBillVO checkBillVO = new CheckBillVO();
                        BeanUtils.copyProperties(item, checkBillVO);
                        List<SgProcurementInformationDTO> sgmxDTOList = sgProcurementInformationEntityService.findByDjbh(item.getBillNo());
                        JSONObject json1 = new JSONObject();
                        json1.put("label", "年度");
                        json1.put("value", item.getSbnd() != null ? item.getSbnd() : "");
                        jsonArray.add(json1);
                        JSONObject json2 = new JSONObject();
                        json2.put("label", "项目名称");
                        json2.put("value", item.getXmmc() != null ? item.getXmmc() : "");
                        jsonArray.add(json2);
                        JSONObject json3 = new JSONObject();
                        json3.put("label", "资金执行预算");
                        json3.put("value", item.getZjzxys() != null ? item.getZjzxys() : 0);
                        jsonArray.add(json3);
                        sgmxDTOList.forEach(sgmxDTO -> {
                            int increment = xh.getAndIncrement();
                            JSONObject json4 = new JSONObject();
                            json4.put("label", "采购方案名称" + "-" + increment);
                            json4.put("value",sgmxDTO.getCgfamc());
                            JSONObject json5 = new JSONObject();
                            json5.put("label","采购金额"+ "-" + increment);
                            json5.put("value",sgmxDTO.getCgMoney());
                            jsonArray.add(json4);
                            jsonArray.add(json5);
                        });
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.SGB.getComment());
                        checkBillVO.setBillTypeId(BillnoType.SGB.getBillType());
                        return checkBillVO;
                    }
                    return null;
                }).collect(Collectors.toList());
    }



    @Override
    public Long findMyApplicationsTotal(QueryCheckParam param) {
        return commonAuditMapper.findMyApplicationsTotal("JSXMK.SGGL_ML",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(),
                param,LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName());
    }

    @Override
    public List<CheckBillVO> queryMyApplications(QueryCheckParam param) {
        return queryMyApplications(param, 0L, 0L);
    }

    @Override
    public List<CheckBillVO> queryMyApplications(QueryCheckParam param, Long rn, Long total) {
        AtomicInteger xh = new AtomicInteger(1);
        return baseMapper.queryMyApplications(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                        rn, total, LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName()).stream()
                .map(item -> {
                    if (item != null) {
                        JSONArray jsonArray = new JSONArray();
                        CheckBillVO checkBillVO = new CheckBillVO();
                        BeanUtils.copyProperties(item, checkBillVO);
                        List<SgProcurementInformationDTO> sgmxDTOList = sgProcurementInformationEntityService.findByDjbh(item.getBillNo());
                        JSONObject json1 = new JSONObject();
                        json1.put("label", "年度");
                        json1.put("value", item.getSbnd() != null ? item.getSbnd() : "");
                        jsonArray.add(json1);
                        JSONObject json2 = new JSONObject();
                        json2.put("label", "项目名称");
                        json2.put("value", item.getXmmc() != null ? item.getXmmc() : "");
                        jsonArray.add(json2);
                        JSONObject json3 = new JSONObject();
                        json3.put("label", "资金执行预算");
                        json3.put("value", item.getZjzxys() != null ? item.getZjzxys() : 0);
                        jsonArray.add(json3);
                        sgmxDTOList.forEach(sgmxDTO -> {
                            int increment = xh.getAndIncrement();
                            JSONObject json4 = new JSONObject();
                            json4.put("label", "采购方案名称" + "-" + increment);
                            json4.put("value",sgmxDTO.getCgfamc());
                            JSONObject json5 = new JSONObject();
                            json5.put("label","采购金额"+ "-" + increment);
                            json5.put("value",sgmxDTO.getCgMoney());
                            jsonArray.add(json4);
                            jsonArray.add(json5);
                        });
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.SGB.getComment());
                        checkBillVO.setBillTypeId(BillnoType.SGB.getBillType());
                        return checkBillVO;
                    }
                    return null;
                }).collect(Collectors.toList());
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




