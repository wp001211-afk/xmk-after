package com.gg.grp.check.service.impl;

import cn.hutool.core.lang.UUID;
import com.alibaba.druid.pool.ha.node.NodeEvent;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.gg.grp.argument.dto.AcceptanceXmxxDTO;
import com.gg.grp.argument.dto.LzglXmxxDTO;
import com.gg.grp.argument.service.AcceptanceXmxxEntityService;
import com.gg.grp.argument.service.LzglXmxxEntityService;
import com.gg.grp.base.common.consts.AuditStatusConstants;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.enums.BillCheckStatusEnum;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.check.model.PubAuditLogEntity;
import com.gg.grp.check.model.PubObjFlowEntity;
import com.gg.grp.check.model.PubObjFlowTempEntity;
import com.gg.grp.check.model.PubWorkFlowEntity;
import com.gg.grp.check.param.CirculationParams;
import com.gg.grp.check.service.*;
import com.gg.grp.check.interfacefile.ProjectUpdateAudit;
import com.gg.grp.check.param.AuditParam;
import com.gg.grp.dingTalk.util.AuditComponent;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.dto.PmsXmylxDTO;
import com.gg.grp.project.service.PmsXmxxEntityService;
import com.gg.grp.project.service.PmsXmylxEntityService;
import com.gg.grp.projectLife.Interface.ProjectLifeService;
import com.itextpdf.text.pdf.AcroFields;
import lombok.RequiredArgsConstructor;
import org.apache.commons.compress.harmony.unpack200.bytecode.forms.IincForm;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.xml.soap.Node;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author: WangPeng
 * @createTime: 2025/11/14 17:38
 * @description:
 * @version: v1.0
 */
@Service
@RequiredArgsConstructor
public class AuditServiceImpl implements AuditService {

    private final ApplicationContext applicationContext;
    private final PubWorkFlowEntityService pubWorkFlowEntityService;
    private final ApplicationEventPublisher eventPublisher;
    //修改和查询的服务必须分开 每个单据审核后的扩展自己实现
    private final Map<String, ProjectUpdateAudit> projectUpdateAuditMap;
    private final PubObjFlowTempEntityService pubObjFlowTempEntityService;
    private final PubAuditLogEntityService pubAuditLogEntityService;
    private final PubObjFlowEntityService pubObjFlowEntityService;
    private final PmsXmxxEntityService pmsXmxxEntityService;
    private final LzglXmxxEntityService lzglXmxxEntityService;
    private final AcceptanceXmxxEntityService acceptanceXmxxEntityService;
    private final PmsXmylxEntityService pmsXmylxEntityService;
    //代办的 来自金职大 有需要去搬
    private final Map<String, ProjectLifeService> projectLifeServiceMap;

    private final CirculationEntityService circulationEntityService;

    private final AuditComponent auditComponent;

    //代办的 来自金职大 有需要去搬
//    private final WorkflowTaskEntityService workflowTaskEntityService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Object commit(AuditParam param, DocumentStatus status, BillnoType types) {
        // 获取单据服务
        ProjectUpdateAudit objectService = Optional.ofNullable(projectUpdateAuditMap.get(status.getObjectServiceName()))
                .orElseThrow(() -> new GlobalException("单据服务不存在，请联系管理员"));

        // 查询单据目前情况--判断单据是否存在
        Object obj = Optional.ofNullable(objectService.getByIdOrBh(param.getBillId(), param.getBillNo()))
                .orElseThrow(() -> new GlobalException("单据不存在"));
        String xmbh = null;
        if (BillnoType.LZD.equals(types) || BillnoType.POM.equals(types)|| BillnoType.PCO.equals(types)){
            List<LzglXmxxDTO> lzglXmxxDTOS = lzglXmxxEntityService.findByDjbh(param.getBillNo());
            xmbh=lzglXmxxDTOS.get(0).getXmbh();
        } else if (BillnoType.YSLZD.equals(types)) {
            List<AcceptanceXmxxDTO> acceptanceXmxxDTOS = acceptanceXmxxEntityService.findByDjbh(param.getBillNo());
            xmbh=acceptanceXmxxDTOS.get(0).getXmbh();
        } else{
            Class<?> objClass = obj.getClass();
            xmbh = getObjProjectBh(objClass, obj);
        }

        if (types.equals(BillnoType.PMB)){
            PmsXmylxDTO xmylxDTO = pmsXmylxEntityService.findByXmbh(param.getBillNo());
            param.setBusiness(xmylxDTO.getZxlxdm());
        }else {
            PmsXmxxDTO xmxxDTO = pmsXmxxEntityService.findByXmbh(xmbh);
            param.setBusiness(xmxxDTO.getZxlxdm());
        }
        // 检查单据状态，如果已经是已提交、审核中或已终审，则不允许重复提交
        Integer currentStatus = getShztFromObject(obj);
        if (currentStatus != null) {
            if (currentStatus.equals(BillCheckStatusEnum.COMMIT.getStatus())) {
                throw new GlobalException("单据状态为" + BillCheckStatusEnum.COMMIT.getName() + "，不允许重复提交");
            }
            if (currentStatus.equals(BillCheckStatusEnum.AUDIT.getStatus())) {
                throw new GlobalException("单据状态为" + BillCheckStatusEnum.AUDIT.getName() + "，不允许重复提交");
            }
//            if (currentStatus.equals(BillCheckStatusEnum.REVIEWED.getStatus())) {
//                throw new GlobalException("单据状态为" + BillCheckStatusEnum.REVIEWED.getName() + "，不允许重复提交");
//            }
        }

        // 获取工作流实体
        PubWorkFlowEntity workflow = pubWorkFlowEntityService
                .findByCon(types.getModCode(), types.getCode());
        String flowCode = workflow.getFlowCode();

        // 触发app
        AuditServiceImpl auditService = applicationContext.getBean(AuditServiceImpl.class);
        Map<Integer, List<PubObjFlowTempEntity>> integerListMap = auditService.commitProxy(types, param.getBillNo(), param.getMoney().doubleValue(), param.getAuditor(), objectService, param);


        Integer beginSHJD = integerListMap.keySet().stream()
                .min(Integer::compareTo)
                .map(integerListMap::get)
                .filter(list -> !list.isEmpty())
                .map(list -> list.get(0).getJddm())
                .orElse(null);
        // 不是指定状态 --> 提交给aop处理
        param.setCzmc("提交");
        objectService.updateState(param, flowCode, BillCheckStatusEnum.COMMIT.getStatus(), AuditStatusConstants.START_CHECK_NODE, beginSHJD);


        /* 获取下一审核节点 如果一下节点是知会节点 则进行知会 注意知会是配置在审核流程节点里的，但是并不进行实际审核操作
         *  调用checkNotice方法后会自动审核往下一个节点，使其单据流转到下一个正常需要审核的节点
         */
        Optional.ofNullable(
                pubObjFlowEntityService.selectNowNodeByCon(flowCode, Integer.toString(types.getCode()), param.getBillNo(), beginSHJD)
        ).ifPresent(item -> {
            if (item.getNodeName().contains("知会")){
                String shr1 = item.getShr1();
                List<String> zhrList = StringTool.shrToList(shr1);
                param.setZhjsrList(zhrList);
                checkNotice(param, types, status);
            }
        });
        // 获取项目生命周期服务并返回详情
        ProjectLifeService projectLifeService = projectLifeServiceMap.get(status.getObjectServiceName());
        //消息提醒下一个制单人
        auditComponent.auditSchool(types.getModCode(),
                String.valueOf(types.getCode()),
                param.getBillNo(),
                getObjCreateTime(obj.getClass(),obj),
                param.getMoney(),
                StringTool.getMergeString(getObjtbrdm(obj.getClass(),obj), getObjtbrmc(obj.getClass(),obj)),
                param.getBillNo(),
                ""
                );
        return projectLifeService.getDetail(null, param.getBillId(), param.getBillNo());
    }

    @Override
    public Map<Integer, List<PubObjFlowTempEntity>> commitProxy(BillnoType billType, String mlid, Double v, String auditor, ProjectUpdateAudit objectService,AuditParam param) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();

        // 记录日志
        List<PubObjFlowTempEntity> pubObjFlowTempModels = pubObjFlowTempEntityService.selectListByDjlxid(billType.getCode(),param.getBusiness())
                .stream()
                .filter(item -> {
                    boolean flag = true;
                    if (StringUtils.isNotBlank(item.getJdshtj())) {
                        // 查看条件，在这个单据中是否符合
                        flag = objectService.validAuditNode(mlid, item.getJdshtj(), kjnd, gsdm);
                    }
                    return flag;
                })
                .peek(item -> {
                    if (StringUtils.isBlank(item.getShrdm())) {
                        JSONObject auditorInfo = objectService.findAuditorInfo(mlid, item.getShtj(), kjnd, gsdm);
                        item.setShrdm(auditorInfo.getString("SHRDM"));
                        item.setShrxm(auditorInfo.getString("SHRMC"));
                    }
                })
                .collect(Collectors.toList());

        Map<Integer, List<PubObjFlowTempEntity>> listMap = pubObjFlowTempModels.stream()
                .collect(Collectors.groupingBy(PubObjFlowTempEntity::getJddm));

        if (StringUtils.isNotBlank(auditor)) {
            List<PubObjFlowTempEntity> models = listMap.get(1);
            PubObjFlowTempEntity model = models.get(0);
            model.setShrdm(StringTool.getFHString(auditor));
            model.setShrxm(StringTool.getFHString(auditor));
            models.removeIf(item -> models.indexOf(item) != 0);
        }

        return listMap;
    }

    @Override
    public Object callback(AuditParam param, DocumentStatus status, BillnoType types) {
        // 获取单据服务
        ProjectUpdateAudit objectService = Optional.ofNullable(projectUpdateAuditMap.get(status.getObjectServiceName()))
                .orElseThrow(() -> new GlobalException("单据服务不存在，请联系管理员"));

        // 查询单据目前情况--判断单据是否存在
        Object obj = Optional.ofNullable(objectService.getByIdOrBh(param.getBillId(), param.getBillNo()))
                .orElseThrow(() -> new GlobalException("单据不存在"));

        // 获取工作流实体
        PubWorkFlowEntity workflow = pubWorkFlowEntityService
                .findByCon(types.getModCode(), types.getCode());

        ProjectLifeService projectLifeService = projectLifeServiceMap.get(status.getObjectServiceName());
        String flowcode = workflow.getFlowCode();
        Class<?> objClass = obj.getClass();

        param.setCzmc("收回");
        objectService.updateState(param, flowcode, BillCheckStatusEnum.ACCOUNTED.getStatus(), AuditStatusConstants.CURRENT_CHECK_NODE, AuditStatusConstants.START_CHECK_NODE);

        // 插入审核日志
        pubAuditLogEntityService.insertAuditLog(types, param, workflow,
                getObjNextShjd(objClass, obj), param.getMoney(), "收回", "送审人");

        return projectLifeService.getDetail(null, param.getBillId(), param.getBillNo());
    }

    @Override
    public Object refused(AuditParam param, DocumentStatus status, BillnoType types) {
        ProjectUpdateAudit objectService = Optional.ofNullable(projectUpdateAuditMap.get(status.getObjectServiceName()))
                .orElseThrow(() -> new GlobalException("单据服务不存在，请联系管理员"));
        //查询单据目前情况--判断单据是否存在
        Object obj = Optional.ofNullable(objectService.getByIdOrBh(param.getBillId(), param.getBillNo()))
                .orElseThrow(() -> new GlobalException("单据不存在"));
        Class<?> objClass = obj.getClass();
        String shzt = getObjShzt(objClass, obj);
        //销审的校验
        if (shzt != null) {
            //审核状态要对应 BillCheckStatusEnum 枚举的状态
            switch (shzt) {
                case "1":
                    throw new GlobalException(400, "单据处于保存状态，无法拒绝");
                case "5":
                    throw new GlobalException(400, "单据处于退回状态，无法拒绝");
                case "4":
                    throw new GlobalException(400, "已终审，无法拒绝");
            }
        }
        PubWorkFlowEntity workFlowEntity = pubWorkFlowEntityService.findByCon(types.getModCode(), types.getCode());
        ProjectLifeService projectLifeService = projectLifeServiceMap.get(status.getObjectServiceName());
        String flowCode = workFlowEntity.getFlowCode();
        PubObjFlowEntity pubObjFlow = pubObjFlowEntityService.selectNowNodeByCon(flowCode, String.valueOf(types.getCode()), param.getBillNo(), getObjNextShjd(objClass, obj));
        objectService.updateState(param, flowCode, BillCheckStatusEnum.REFUSED.getStatus(),AuditStatusConstants.CURRENT_CHECK_NODE, AuditStatusConstants.START_CHECK_NODE);
        pubAuditLogEntityService.insertAuditLog(types, param, workFlowEntity,getObjNextShjd(objClass, obj), param.getMoney(), "拒绝",null);
        return projectLifeService.getDetail(null, param.getBillId(), param.getBillNo());
    }

    @Override
    public Object checkCallback(AuditParam param, DocumentStatus status, BillnoType types) {

        ProjectUpdateAudit objectService = Optional.ofNullable(projectUpdateAuditMap.get(status.getObjectServiceName()))
                .orElseThrow(() -> new GlobalException("单据服务不存在，请联系管理员"));
        //查询单据目前情况--判断单据是否存在
        Object obj = Optional.ofNullable(objectService.getByIdOrBh(param.getBillId(), param.getBillNo()))
                .orElseThrow(() -> new GlobalException("单据不存在"));
        PubWorkFlowEntity workFlowEntity = pubWorkFlowEntityService.findByCon(types.getModCode(), types.getCode());
        ProjectLifeService projectLifeService = projectLifeServiceMap.get(status.getObjectServiceName());
        param.setCzmc("退回制编人");
        String flowCode = workFlowEntity.getFlowCode();
        Class<?> objClass = obj.getClass();
        objectService.updateState(param, flowCode, BillCheckStatusEnum.RETURN.getStatus(),AuditStatusConstants.CURRENT_CHECK_NODE, AuditStatusConstants.START_CHECK_NODE);
        pubAuditLogEntityService.insertAuditLog(types, param, workFlowEntity,getObjNextShjd(objClass, obj), param.getMoney(), "退回制编人", null);
        return projectLifeService.getDetail(null, param.getBillId(), param.getBillNo());
    }

    @Override
    public Object check(AuditParam param, BillnoType types, DocumentStatus status) {
        ProjectUpdateAudit objectService = Optional.ofNullable(projectUpdateAuditMap.get(status.getObjectServiceName()))
                .orElseThrow(() -> new GlobalException("单据服务不存在，请联系管理员"));

        // 查询单据目前情况--判断单据是否存在
        Object obj = Optional.ofNullable(objectService.getByIdOrBh(param.getBillId(), param.getBillNo()))
                .orElseThrow(() -> new GlobalException("单据不存在"));

        PubWorkFlowEntity workflow = pubWorkFlowEntityService.findByCon(types.getModCode(), types.getCode());
        ProjectLifeService projectLifeService = projectLifeServiceMap.get(status.getObjectServiceName());
        String flowcode = workflow.getFlowCode();
        Class<?> objClass = obj.getClass();
        Integer objAxisjid = getObjNextShjd(objClass, obj);

        // 获取当前审核节点
        PubObjFlowEntity pubObjFlowEntity = Optional.ofNullable(
                pubObjFlowEntityService.selectNowNodeByCon(flowcode,
                        Integer.toString(types.getCode()), param.getBillNo(), objAxisjid)
        ).orElseThrow(() -> new GlobalException("审核任务不存在"));

        String auditFlag = pubObjFlowEntity.getAuditFlag();

        // 审核前加一个校验
        boolean whetherHaveAuthorityToReview = pubObjFlowEntityService.whetherHaveAuthorityToReview(param.getBillNo(), LoginInfo.getCurrEmployeeCode(), flowcode, auditFlag);
        if (!whetherHaveAuthorityToReview) {
            throw new GlobalException("当前节点已经审核完成，请不要重复审核");
        }

       // 注：这里审核状态使审核节点一步
        int tempCurrentSHJD = getObjCurrShjd(objClass, obj);
        int tempNextSHJD = getObjNextShjd(objClass, obj);
        //会审校验
        pubObjFlowEntityService.countersignCorrect(pubObjFlowEntity);
        pubObjFlowEntityService.updateByCon(pubObjFlowEntity, flowcode, Integer.toString(types.getCode()), param.getBillNo(), tempNextSHJD);
        if ("1".equals(pubObjFlowEntity.getIsaudit())){
            //更新临时审核节点
            tempCurrentSHJD = Integer.parseInt(pubObjFlowEntity.getAuditFlag());
            tempNextSHJD = Integer.parseInt(pubObjFlowEntity.getAuditAftFlag());
        }
        int curShjd = tempNextSHJD == AuditStatusConstants.END_CHECK_NODE ? AuditStatusConstants.FINAL_CHECK_NODE_FLAG : tempCurrentSHJD;
        Integer billState = tempNextSHJD == AuditStatusConstants.END_CHECK_NODE ? BillCheckStatusEnum.REVIEWED.getStatus() : BillCheckStatusEnum.AUDIT.getStatus();


        if(tempNextSHJD != AuditStatusConstants.END_CHECK_NODE && StringUtils.isNotBlank(param.getAuditor())){
            PubObjFlowEntity nextFlow = pubObjFlowEntityService.selectNowNodeByCon(flowcode, Integer.toString(types.getCode()),
                    param.getBillNo(), tempNextSHJD);

            nextFlow.setShr1(StringTool.getFHString(param.getAuditor()));
            nextFlow.setShrmc(StringTool.getEHString(param.getAuditor()));

            pubObjFlowEntityService.updateByCon(nextFlow, flowcode, Integer.toString(types.getCode()),
                    param.getBillNo(), tempNextSHJD);
        }
        //判断是是否审核完结，完结后需要发布事件将阶段的state与enddate进行更改
        

        param.setCzmc("审核");
        objectService.updateState(param, flowcode, billState, curShjd, tempNextSHJD);

        //如果是会审节点了 并且没有审核完日志的节点往后退一个节点
        if (pubObjFlowEntity.getCountersignFlag() && "0".equals(pubObjFlowEntity.getIsaudit())){
            tempCurrentSHJD = tempNextSHJD;
        }
        // 插入审核日志
        pubAuditLogEntityService.insertAuditLog(types, param, workflow,
                tempCurrentSHJD, param.getMoney(), "已审核", null);

        /* 获取下一审核节点 如果一下节点是知会节点 则进行知会 注意知会是配置在审核流程节点里的，但是并不进行实际审核操作
         * 调用checkNotice方法后会自动审核往下一个节点，使其单据流转到下一个正常需要审核的节点
         */
        Optional.ofNullable(
                pubObjFlowEntityService.selectNowNodeByCon(flowcode, Integer.toString(types.getCode()), param.getBillNo(), tempNextSHJD)
        ).ifPresent(item -> {
            if (item.getNodeName().contains("知会")){
                String shr1 = item.getShr1();
                param.setZhjsmc(item.getShrmc());
                List<String> zhrList = StringTool.shrToList(shr1);
                param.setZhjsrList(zhrList);
                checkNotice(param, types, status);
            }
        });

        return  projectLifeService.getDetail(null,param.getBillId(),param.getBillNo());

    }

    @Override
    public Object checkCallbackSkipAudit(AuditParam param, BillnoType types, DocumentStatus status) {
        return null;
    }

    @Override
    public JSONObject queryCheckLog(AuditParam param, BillnoType types, DocumentStatus status) {
        ProjectUpdateAudit objectService = Optional.ofNullable(projectUpdateAuditMap.get(status.getObjectServiceName()))
                .orElseThrow(() -> new GlobalException("单据服务不存在，请联系管理员"));
        Object object = Optional.ofNullable(objectService.getByIdOrBh(param.getBillId(), param.getBillNo()))
                .orElseThrow(() -> new GlobalException("单据不存在，请联系管理员"));


        List<PubObjFlowEntity> pubObjFlowModels = pubObjFlowEntityService.selectByCon(types.getCode().toString(),  param.getBillNo());
        if(pubObjFlowModels.isEmpty()){
            throw new GlobalException(400, "缺少审核流程");
        }
        List<Integer> auditFlagList = pubObjFlowModels.stream().map(item -> Integer.parseInt(item.getAuditFlag()))
                .collect(Collectors.toList());

        String xmbh = null;
        if (BillnoType.LZD.equals(types) || BillnoType.POM.equals(types)|| BillnoType.PCO.equals(types)){
            List<LzglXmxxDTO> lzglXmxxDTOS = lzglXmxxEntityService.findByDjbh(param.getBillNo());
            xmbh=lzglXmxxDTOS.get(0).getXmbh();
        }else if (BillnoType.YSLZD.equals(types)){
            List<AcceptanceXmxxDTO> acceptanceXmxxDTOS = acceptanceXmxxEntityService.findByDjbh(param.getBillNo());
            xmbh=acceptanceXmxxDTOS.get(0).getXmbh();
        }
        else{
            Class<?> objClass = object.getClass();
            xmbh = getObjProjectBh(objClass, object);
        }

        String zxlxdm ;
        if (BillnoType.PMB.equals(types)){
            zxlxdm = pmsXmylxEntityService.findByXmbh(xmbh).getZxlxdm();
        }else {
            zxlxdm = pmsXmxxEntityService.findByXmbh(xmbh).getZxlxdm();
        }

        List<PubObjFlowTempEntity> pubObjFlowTempModels = pubObjFlowTempEntityService.selectByDjlxidInJddm(types.getCode(), auditFlagList,zxlxdm);

        List<JSONObject> logTitleList = new LinkedList<>();
        pubObjFlowTempModels.forEach(model -> {
            JSONObject result = new JSONObject();
            result.put("nodename", model.getJdmc());
            result.put("gsdm", LoginInfo.getCurrCorpCode());
            result.put("nodeseq", model.getJddm());
            result.put("kjnd", LoginInfo.getCurrAccountantYear());

            PubObjFlowEntity pofm = pubObjFlowModels.stream()
                    .filter(pubObjFlowModel -> pubObjFlowModel.getAuditFlag().equals(model.getJddm().toString()))
                    .findFirst().orElse(null);
            assert pofm != null;
            result.put("isaudit", pofm.getIsaudit());
            result.put("auditor",StringTool.getNextAuditorFromFlowModel(pofm));
            logTitleList.add(result);
        });

        //1.获取审批流id
        PubWorkFlowEntity pubworkflowModel = pubWorkFlowEntityService.findByCon(types.getModCode(), types.getCode());
        String flowCode = pubworkflowModel.getFlowCode();

        LambdaQueryWrapper<PubAuditLogEntity> ew = new LambdaQueryWrapper<>();
                ew.eq(PubAuditLogEntity::getGsdm, LoginInfo.getCurrCorpCode())
//                .eq(PubAuditLogEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .eq(PubAuditLogEntity::getBillid, param.getBillNo())
                .eq(PubAuditLogEntity::getFlowcode, flowCode)
                .orderByAsc(PubAuditLogEntity::getLogid);
        List<PubAuditLogEntity> logList = pubAuditLogEntityService.list(ew);

        for(int i = 0; i < logList.size(); i++){
            PubAuditLogEntity model = logList.get(i);
            if(!"退回制编人".equals(model.getAtype())){
                String nextAuditor;
                //后面是否还有节点(true-有, false-无)
                boolean flag = i + 1 < logList.size();
                if (model.getNodeseq() == -9 && !flag) {
                    PubObjFlowEntity pubObjFlowModel = pubObjFlowModels.stream()
                            .min(Comparator.comparingInt(pfm -> Integer.parseInt(pfm.getAuditFlag()))).orElse(null);
                    nextAuditor = StringTool.getNextAuditorFromFlowModel(pubObjFlowModel);
                }else if(!flag){
                    //当前节点代码
                    String nodeseq = String.valueOf(model.getNodeseq());
                    //下一个节点代码
                    String auditFlag = pubObjFlowModels.stream()
                            .filter(flowModel -> nodeseq.equals(flowModel.getAuditFlag()))
                            .map(PubObjFlowEntity::getAuditAftFlag)
                            .findFirst()
                            .orElse("0");
                    PubObjFlowEntity pubObjFlowModel = pubObjFlowModels.stream()
                            .filter(flowModel -> auditFlag.equals(flowModel.getAuditFlag())).findFirst().orElse(null);
                    nextAuditor = StringTool.getNextAuditorFromFlowModel(pubObjFlowModel);
                }else{
                    PubAuditLogEntity afterModel = logList.get(i + 1);
                    nextAuditor = afterModel.getAuditor();
                }
                model.setShrmc(nextAuditor);
            }

        }

        JSONObject result = new JSONObject();
        result.put("logList", logList);
        result.put("logTitleList", logTitleList);

        return result;
    }

    @Override
    public Object noAudit(AuditParam param, BillnoType types, DocumentStatus status) {
        //获取单据对应的服务层
        ProjectUpdateAudit objectService = Optional.ofNullable(projectUpdateAuditMap.get(status.getObjectServiceName()))
                .orElseThrow(() -> new GlobalException("单据服务不存在，请联系管理员"));
        // 查询单据目前情况--判断单据是否存在
        Object obj = Optional.ofNullable(objectService.getByIdOrBh(param.getBillId(), param.getBillNo()))
                .orElseThrow(() -> new GlobalException("单据不存在"));
        //获取审批流id
        PubWorkFlowEntity workflow = pubWorkFlowEntityService.findByCon(types.getModCode(), types.getCode());
        ProjectLifeService projectLifeService = projectLifeServiceMap.get(status.getObjectServiceName());
        String flowCode = workflow.getFlowCode();
        Class<?> objClass = obj.getClass();
        //获取各个节点信息
        Integer beforeNode = 0;
        Integer nowNode = getObjCurrShjd(objClass, obj);
        Integer nextNode = getObjNextShjd(objClass, obj);
        String shzt = getObjShzt(objClass, obj);
        //销审的校验
        if (shzt != null) {
            //审核状态要对应 BillCheckStatusEnum 枚举的状态
            switch (shzt) {
                case "1":
                    throw new GlobalException(400, "单子处于保存状态，不能销审");
                case "2":
                    throw new GlobalException(400, "单子处于送审状态，不能销审");
                case "5":
                    throw new GlobalException(400, "单子处于退回状态，不能销审");
                //TODO 这里是加了终审后的判断，如果单子处于终审状态，不能销审 不需要去掉即可 不用改后面的判断逻辑
                case "4":
                throw new GlobalException(400, "单子处于终审状态，不能销审");
            }
        }
        //获取审核最新的一条日志记录id 只有自己审核的节点才能进行销审
        PubAuditLogEntity pubauditlogModel = pubAuditLogEntityService.findLastAudit(flowCode, param.getBillNo(), nowNode);
        if (pubauditlogModel == null) {
            throw new GlobalException(400, "未找到对应的审核记录，无法进行销审操作");
        } else if (!Objects.equals(LoginInfo.getCurrEmployeeCode(), pubauditlogModel.getAuditorid())) {
            throw new GlobalException(400, "当前用户：" + LoginInfo.getCurrEmployeeCode() + "不是审核人" + pubauditlogModel.getAuditorid() + "，无权执行销审操作");
        }
        List<PubObjFlowEntity> pubObjFlowModels = pubObjFlowEntityService.selectByBillno(param.getBillNo());
        //TODO 如果终审后需要销审，要走这个判断，现在是在前面加了校验 终审后不能销审如需要去掉前面的校验 这个地方不用改动 进入判断即可
        if (nowNode.equals(AuditStatusConstants.FINAL_CHECK_NODE_FLAG)) {
            PubObjFlowEntity nowFlow = pubObjFlowModels.stream()
//                    .filter(a -> "1".equals(a.getIsaudit()))
                    .max(Comparator.comparingInt(a -> Integer.parseInt(a.getAuditFlag())))
                    .orElseThrow(() -> new GlobalException(400, "未找到单据:" + param.getBillNo() + "的审核流程"));
            nowNode = Integer.parseInt(nowFlow.getAuditFlag());
        }
        //查询上一个审核节点及日志
        Integer finalNowNode = nowNode;
        PubObjFlowEntity beforeFlow = pubObjFlowModels.stream()
                .filter(item -> finalNowNode == Integer.parseInt(item.getAuditAftFlag()))
                .findFirst().orElse(null);
        // 获取当前审核节点
        PubObjFlowEntity pubObjFlowEntity = Optional.ofNullable(
                pubObjFlowEntityService.selectNowNodeByCon(flowCode,
                        Integer.toString(types.getCode()), param.getBillNo(), nextNode)
        ).orElseThrow(() -> new GlobalException("审核任务不存在"));
        //TODO 会签的销审
        if (pubObjFlowEntity != null && pubObjFlowEntity.getCountersignFlag()){
            //不需要修改节点信息 把节点信息在改回来
            beforeNode = nowNode;
            nowNode = nextNode;
            //获取当前已审核人
            String specificCheckPerson = pubObjFlowEntity.getSpecificCheckPerson();
            // 会签去除自己的审核 保留其他人的审核
            String newSpecificCheckPerson = StringTool.removeFromCommaSeparatedEnhanced(specificCheckPerson, LoginInfo.getCurrEmployeeName());
            // 更新 specificCheckPerson 字段
            pubObjFlowEntityService.updateIsAuditAndSpecificCheckPerson(flowCode, types.getCode().toString(), param.getBillNo(),
                    Integer.valueOf(pubObjFlowEntity.getAuditFlag()), "0", newSpecificCheckPerson);
        }else {
             beforeNode = beforeFlow != null ? Integer.parseInt(beforeFlow.getAuditFlag()) : -9;
            pubObjFlowEntityService.updateIsAuditAndSpecificCheckPerson(flowCode, types.getCode().toString(),param.getBillNo(), nowNode, "0", "");
        }
        if(beforeNode == -9){
            objectService.updateState(param, flowCode, BillCheckStatusEnum.COMMIT.getStatus(), beforeNode, nowNode);
        }
        // 插入审核日志
        param.setCzmc("销审");
        objectService.updateState(param, flowCode, BillCheckStatusEnum.AUDIT.getStatus(), beforeNode, nowNode);
        pubAuditLogEntityService.insertAuditLog(types, param, workflow,
                beforeNode, param.getMoney(), "退回上一步", "销审");
        return  projectLifeService.getDetail(null,param.getBillId(),param.getBillNo());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Object addSign(AuditParam param, BillnoType types, DocumentStatus status) {
        //校验单据,1：单据的审核状态是否正确，
        //获取单据对应的服务层
        ProjectUpdateAudit objectService = Optional.ofNullable(projectUpdateAuditMap.get(status.getObjectServiceName()))
                .orElseThrow(() -> new GlobalException("单据服务不存在，请联系管理员"));
        // 查询单据目前情况--判断单据是否存在
        Object obj = Optional.ofNullable(objectService.getByIdOrBh(param.getBillId(), param.getBillNo()))
                .orElseThrow(() -> new GlobalException("单据不存在"));
        String shzt = getObjShzt(obj.getClass(), obj);
        if (String.valueOf(BillCheckStatusEnum.SAVE.getStatus()).equals(shzt)){
            return Result.error("单据不在审核状态");
        }
        PubWorkFlowEntity workflow = pubWorkFlowEntityService.findByCon(types.getModCode(), types.getCode());
        String flowcode = workflow.getFlowCode();
        Integer objAxisjid = getObjNextShjd(obj.getClass(), obj);

        // 获取当前审核节点
        PubObjFlowEntity pubObjFlowEntity = Optional.ofNullable(
                pubObjFlowEntityService.selectNowNodeByCon(flowcode,
                        Integer.toString(types.getCode()), param.getBillNo(), objAxisjid)
        ).orElseThrow(() -> new GlobalException("审核任务不存在"));

        String auditFlag = pubObjFlowEntity.getAuditFlag();

        // 审核前加一个校验
        boolean whetherHaveAuthorityToReview = pubObjFlowEntityService.whetherHaveAuthorityToReview(param.getBillNo(), LoginInfo.getCurrEmployeeCode(), flowcode, auditFlag);
        if (!whetherHaveAuthorityToReview) {
            return Result.error("当前节点已经审核完成，无法加签");
        }
        String newAuditFlag =  pubObjFlowEntity.getAuditAftFlag().equals("-1")
                ?String.valueOf(objAxisjid+10)
                : String.valueOf((Integer.valueOf(pubObjFlowEntity.getAuditAftFlag())+10));
              //创建新的审核节点
        PubObjFlowEntity newPubObjFlowEntity = new PubObjFlowEntity();
        newPubObjFlowEntity.setPofId(UUID.fastUUID().toString())
                .setGsdm(LoginInfo.getCurrCorpCode())
                .setKjnd(LoginInfo.getCurrAccountantYear())
                .setModcode(types.getModCode())
                .setDjlx(String.valueOf(types.getCode()))//单据类型
                .setDjh(param.getBillNo())//单据编号
                .setShr1(getShr1(param.getAuditorDtos()))//审核人工号
                .setFlowcode(flowcode)//流程编号
                .setAuditFlag(newAuditFlag)
                .setIsaudit(String.valueOf(0))
                .setShrmc(getShrmc(param.getAuditorDtos()))//审核人名称
                .setNodeName("加审")
                .setCountersignFlag(Integer.valueOf(1).equals(param.getCountersignFlag()))
        ;
        //获取下一个审核节点
        PubObjFlowEntity nextPubObjFlowEntity =
                pubObjFlowEntityService.selectNowNodeByCon(flowcode,
                    Integer.toString(types.getCode()), param.getBillNo(), Integer.valueOf(pubObjFlowEntity.getAuditAftFlag()));

        //修改单据的下一个审核节点
        if (nextPubObjFlowEntity==null){
            newPubObjFlowEntity.setAuditAftFlag("-1");
            pubObjFlowEntity.setAuditAftFlag(newPubObjFlowEntity.getAuditFlag());
            pubObjFlowEntityService.updateByCon(newPubObjFlowEntity,flowcode,String.valueOf(types.getCode()),param.getBillNo(),objAxisjid);
            pubObjFlowEntityService.save(newPubObjFlowEntity);
        }else{
            newPubObjFlowEntity.setAuditAftFlag(nextPubObjFlowEntity.getAuditFlag());
            pubObjFlowEntity.setAuditAftFlag(newPubObjFlowEntity.getAuditFlag());
            pubObjFlowEntityService.updateByCon(pubObjFlowEntity,flowcode,String.valueOf(types.getCode()),param.getBillNo(),objAxisjid);
            pubObjFlowEntityService.save(newPubObjFlowEntity);
        }

        //返回单据详情
        ProjectLifeService projectLifeService = projectLifeServiceMap.get(status.getObjectServiceName());

        return  projectLifeService.getDetail(null,param.getBillId(),param.getBillNo());
    }

    @Override
    public Object notice(AuditParam param, BillnoType types, DocumentStatus status) {
        ProjectUpdateAudit objectService = Optional.ofNullable(projectUpdateAuditMap.get(status.getObjectServiceName()))
                .orElseThrow(() -> new GlobalException("单据服务不存在，请联系管理员"));

        // 查询单据目前情况--判断单据是否存在
        Object obj = Optional.ofNullable(objectService.getByIdOrBh(param.getBillId(), param.getBillNo()))
                .orElseThrow(() -> new GlobalException("单据不存在"));

        PubWorkFlowEntity workflow = pubWorkFlowEntityService.findByCon(types.getModCode(), types.getCode());
        ProjectLifeService projectLifeService = projectLifeServiceMap.get(status.getObjectServiceName());
        String flowcode = workflow.getFlowCode();
        Class<?> objClass = obj.getClass();
        Integer objAxisjid = getObjNextShjd(objClass, obj);
        String tbrdm = getObjtbrdm(objClass, obj);
        String tbrmc = getObjtbrmc(objClass, obj);
        // 注：这里审核状态使审核节点一步
        int tempCurrentSHJD = getObjCurrShjd(objClass, obj);
        int tempNextSHJD = getObjNextShjd(objClass, obj);
        // 获取当前审核节点
        PubObjFlowEntity pubObjFlowEntity = Optional.ofNullable(
                pubObjFlowEntityService.selectNowNodeByCon(flowcode,
                        Integer.toString(types.getCode()), param.getBillNo(), objAxisjid)
        ).orElseThrow(() -> new GlobalException("审核任务不存在"));
        String nodeName = pubObjFlowEntity.getNodeName();
        //如果是会审节点了 并且没有审核完日志的节点往后退一个节点
        if (pubObjFlowEntity.getCountersignFlag() && "0".equals(pubObjFlowEntity.getIsaudit())){
            tempCurrentSHJD = tempNextSHJD;
        }
        // 插入审核日志
        pubAuditLogEntityService.insertAuditLog(types, param, workflow,
                tempCurrentSHJD, param.getMoney(), "已知会", "知会");
        CirculationParams circulationParams = new CirculationParams();
        circulationParams.setDjlx(Integer.toString(types.getCode()));
        circulationParams.setDjbh(param.getBillNo());
        circulationParams.setIsRead("0");
        circulationParams.setNodeName(nodeName);
        circulationParams.setCyjsrList(param.getZhjsrList());
        circulationParams.setTbrdm(tbrdm);
        circulationParams.setTbrmc(tbrmc);
        circulationEntityService.saveCirculation(circulationParams);
        param.setCzmc("知会");

        return  projectLifeService.getDetail(null,param.getBillId(),param.getBillNo());
    }

    @Override
    public Object checkNotice(AuditParam param, BillnoType types, DocumentStatus status) {
        ProjectUpdateAudit objectService = Optional.ofNullable(projectUpdateAuditMap.get(status.getObjectServiceName()))
                .orElseThrow(() -> new GlobalException("单据服务不存在，请联系管理员"));

        // 查询单据目前情况--判断单据是否存在
        Object obj = Optional.ofNullable(objectService.getByIdOrBh(param.getBillId(), param.getBillNo()))
                .orElseThrow(() -> new GlobalException("单据不存在"));

        PubWorkFlowEntity workflow = pubWorkFlowEntityService.findByCon(types.getModCode(), types.getCode());
        ProjectLifeService projectLifeService = projectLifeServiceMap.get(status.getObjectServiceName());
        String flowcode = workflow.getFlowCode();
        Class<?> objClass = obj.getClass();
        Integer objAxisjid = getObjNextShjd(objClass, obj);

        // 获取当前审核节点
        PubObjFlowEntity pubObjFlowEntity = Optional.ofNullable(
                pubObjFlowEntityService.selectNowNodeByCon(flowcode,
                        Integer.toString(types.getCode()), param.getBillNo(), objAxisjid)
        ).orElseThrow(() -> new GlobalException("审核任务不存在"));

        String auditFlag = pubObjFlowEntity.getAuditFlag();
        String tbrdm = getObjtbrdm(objClass, obj);
        String tbrmc = getObjtbrmc(objClass, obj);

        // 审核前加一个校验
        boolean whetherHaveAuthorityToReview = pubObjFlowEntityService.whetherHaveAuthorityToReview(param.getBillNo(), LoginInfo.getCurrEmployeeCode(), flowcode, auditFlag);
        if (!whetherHaveAuthorityToReview) {
            throw new GlobalException("当前节点已经审核完成，请不要重复审核");
        }

        // 注：这里审核状态使审核节点一步
        int tempCurrentSHJD = getObjCurrShjd(objClass, obj);
        int tempNextSHJD = getObjNextShjd(objClass, obj);
        //会审校验
        pubObjFlowEntityService.countersignCorrect(pubObjFlowEntity);
        pubObjFlowEntityService.updateByCon(pubObjFlowEntity, flowcode, Integer.toString(types.getCode()), param.getBillNo(), tempNextSHJD);
        if ("1".equals(pubObjFlowEntity.getIsaudit())){
            //更新临时审核节点
            tempCurrentSHJD = Integer.parseInt(pubObjFlowEntity.getAuditFlag());
            tempNextSHJD = Integer.parseInt(pubObjFlowEntity.getAuditAftFlag());
        }
        int curShjd = tempNextSHJD == AuditStatusConstants.END_CHECK_NODE ? AuditStatusConstants.FINAL_CHECK_NODE_FLAG : tempCurrentSHJD;
        Integer billState = tempNextSHJD == AuditStatusConstants.END_CHECK_NODE ? BillCheckStatusEnum.REVIEWED.getStatus() : BillCheckStatusEnum.AUDIT.getStatus();


        param.setCzmc("审核");
        objectService.updateState(param, flowcode, billState, curShjd, tempNextSHJD);

        //如果是会审节点了 并且没有审核完日志的节点往后退一个节点
        if (pubObjFlowEntity.getCountersignFlag() && "0".equals(pubObjFlowEntity.getIsaudit())){
            tempCurrentSHJD = tempNextSHJD;
        }
       // 插入审核日志
        pubAuditLogEntityService.insertAuditLog(types, param, workflow,
                tempCurrentSHJD, param.getMoney(), "已知会",pubObjFlowEntity.getNodeName());

        // 获取下一审核节点名称
        String  nodeName = Optional.ofNullable(
                        pubObjFlowEntityService.selectNowNodeByCon(flowcode,
                                Integer.toString(types.getCode()), param.getBillNo(), tempNextSHJD)
                ).map(item -> item.getNodeName())
                .orElse(null);

        CirculationParams circulationParams = new CirculationParams();
        circulationParams.setDjlx(Integer.toString(types.getCode()));
        circulationParams.setDjbh(param.getBillNo());
        circulationParams.setIsRead("0");
        circulationParams.setNodeName(nodeName);
        circulationParams.setCyjsrList(param.getZhjsrList());
        circulationParams.setTbrdm(tbrdm);
        circulationParams.setTbrmc(tbrmc);
        circulationEntityService.saveCirculation(circulationParams);

        /* 获取下一审核节点 如果一下节点是知会节点 则进行知会 注意知会是配置在审核流程节点里的，但是并不进行实际审核操作
         * 调用checkNotice方法后会自动审核往下一个节点，使其单据流转到下一个正常需要审核的节点
         */
        Optional.ofNullable(
                pubObjFlowEntityService.selectNowNodeByCon(flowcode, Integer.toString(types.getCode()), param.getBillNo(), tempNextSHJD)
        ).ifPresent(item -> {
            if (item.getNodeName().contains("知会")){
                String shr1 = item.getShr1();
                List<String> zhrList = StringTool.shrToList(shr1);
                param.setZhjsrList(zhrList);
                param.setZhjsmc(item.getShrmc());
                checkNotice(param, types, status);
            }
        });

        return  projectLifeService.getDetail(null,param.getBillId(),param.getBillNo());
    }

    private String getShrmc(List<AuditParam.AuditorDto> auditorDtos) {
        String result1 = auditorDtos.stream()
                .map(s -> "," + s.getAuditor() )
                .collect(Collectors.joining());
        return result1;
    }

    private String getShr1(List<AuditParam.AuditorDto> auditorDtos) {
        String result1 = auditorDtos.stream()
                .map(s -> "," + s.getAuditorCode() )
                .collect(Collectors.joining());
        return result1;
    }

    private static String getObtFlowCode(Class<?> objClass, Object obj) {
        try {
            Field field = objClass.getDeclaredField("flowCode");
            field.setAccessible(true);
            return String.valueOf(field.get(obj));
        } catch (Exception e) {
            throw new GlobalException("单据未拥有填报人字段，请联系管理员查看");
        }
    }
    private static String getObjShzt(Class<?> objClass, Object obj) {
        try {
            Field field = objClass.getDeclaredField("shzt");
            field.setAccessible(true);
            return String.valueOf(field.get(obj));
        } catch (Exception e) {
            throw new GlobalException("单据未拥有审核字段，请联系管理员查看");
        }
    }

    private static Integer getObjNextShjd(Class<?> objClass, Object obj) {
        try {
            Field field = objClass.getDeclaredField("nextShjd");
            field.setAccessible(true);
            return Integer.valueOf(field.get(obj).toString());
        } catch (Exception e) {
            throw new GlobalException("单据未拥有审核字段，请联系管理员查看");
        }
    }
    private static String getObjCreateTime(Class<?> objClass, Object obj) {
        try {
            Field field = objClass.getDeclaredField("createTime");
            field.setAccessible(true);
            return String.valueOf(field.get(obj).toString());
        } catch (Exception e) {
            throw new GlobalException("单据未拥有添加时间字段，请联系管理员查看");
        }
    }
    private static Integer getObjCurrShjd(Class<?> objClass, Object obj) {
        try {
            Field field = objClass.getDeclaredField("currentShjd");
            field.setAccessible(true);
            return Integer.valueOf(field.get(obj).toString());
        } catch (Exception e) {
            throw new GlobalException("单据未拥有审核字段，请联系管理员查看");
        }
    }

    private static String getObjProjectBh(Class<?> objClass, Object obj) {
        try {
            Field field = objClass.getDeclaredField("xmbh");
            field.setAccessible(true);
            return String.valueOf(field.get(obj));
        } catch (Exception e) {
            throw new GlobalException("单据未拥有项目编号字段，请联系管理员查看");
        }
    }

    private static String getObjtbrmc(Class<?> objClass, Object obj) {
        try {
            Field field = objClass.getDeclaredField("tbrmc");
            field.setAccessible(true);
            return String.valueOf(field.get(obj));
        } catch (Exception e) {
            throw new GlobalException("单据未拥有填报人字段，请联系管理员查看");
        }
    }

    private static String getObjtbrdm(Class<?> objClass, Object obj) {
        try {
            Field field = objClass.getDeclaredField("tbrdm");
            field.setAccessible(true);
            return String.valueOf(field.get(obj));
        } catch (Exception e) {
            throw new GlobalException("单据未拥有填报人字段，请联系管理员查看");
        }
    }

    /**
     * 通过反射获取单据的审核状态
     * @param obj 单据对象
     * @return 审核状态，如果获取失败返回null
     */
    private Integer getShztFromObject(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            Class<?> objClass = obj.getClass();
            // 先尝试通过getter方法获取
            try {
                Method getShztMethod = objClass.getMethod("getShzt");
                Object result = getShztMethod.invoke(obj);
                if (result instanceof Integer) {
                    return (Integer) result;
                }
            } catch (NoSuchMethodException e) {
                // 如果getter方法不存在，尝试直接获取字段
                Field field = objClass.getDeclaredField("shzt");
                field.setAccessible(true);
                Object result = field.get(obj);
                if (result instanceof Integer) {
                    return (Integer) result;
                }
            }
        } catch (Exception e) {
            // 如果获取失败，返回null，不抛出异常，允许继续执行
            return null;
        }
        return null;
    }

}
