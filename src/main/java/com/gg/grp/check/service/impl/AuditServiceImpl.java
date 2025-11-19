package com.gg.grp.check.service.impl;

import cn.hutool.core.date.DateUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.gg.grp.base.common.consts.AuditStatusConstants;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BillCheckStatusEnum;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.check.mapper.PubAuditLogEntityMapper;
import com.gg.grp.check.model.PubAuditLogEntity;
import com.gg.grp.check.model.PubObjFlowEntity;
import com.gg.grp.check.model.PubObjFlowTempEntity;
import com.gg.grp.check.model.PubWorkFlowEntity;
import com.gg.grp.check.service.PubAuditLogEntityService;
import com.gg.grp.check.service.PubObjFlowEntityService;
import com.gg.grp.check.service.PubObjFlowTempEntityService;
import com.gg.grp.check.service.PubWorkFlowEntityService;
import com.gg.grp.check.interfacefile.ProjectUpdateAudit;
import com.gg.grp.check.param.AuditParam;
import com.gg.grp.check.service.AuditService;
import com.gg.grp.projectLife.service.ProjectLifeService;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.net.InetAddress;
import java.text.SimpleDateFormat;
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
    // 修改和查询的服务必须分开 每个单据审核后的扩展自己实现
    private final Map<String, ProjectUpdateAudit> projectUpdateAuditMap;
    private final PubObjFlowTempEntityService pubObjFlowTempEntityService;
    private final PubAuditLogEntityService pubAuditLogEntityService;
    private final PubObjFlowEntityService pubObjFlowEntityService;

    //代办的 来自金职大 有需要去搬
    private final Map<String, ProjectLifeService> projectLifeServiceMap;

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

        // 获取工作流实体
        PubWorkFlowEntity workflow = pubWorkFlowEntityService
                .findByCon(String.valueOf(types.getCode()), types.getCode());
        String flowCode = workflow.getFlowCode();

        // 不是指定状态 --> 提交给aop处理
        param.setCzmc("提交");
        objectService.updateState(param, flowCode, BillCheckStatusEnum.COMMIT.getStatus(), AuditStatusConstants.START_CHECK_NODE, 1);

        // 触发app
        AuditServiceImpl auditService = applicationContext.getBean(AuditServiceImpl.class);
        Map<Integer, List<PubObjFlowTempEntity>> integerListMap = auditService.commitProxy(types, param.getBillNo(), param.getMoney().doubleValue(), param.getAuditor(), objectService);
        // 获取项目生命周期服务并返回详情
        ProjectLifeService projectLifeService = projectLifeServiceMap.get(status.getServiceName());
        return projectLifeService.getDetail(null, param.getBillId(), param.getBillNo());
    }

    @Override
    public Map<Integer, List<PubObjFlowTempEntity>> commitProxy(BillnoType billType, String mlid, Double v, String auditor, ProjectUpdateAudit objectService) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();

        // 记录日志
        List<PubObjFlowTempEntity> pubObjFlowTempModels = pubObjFlowTempEntityService.selectListByDjlxid(billType.getCode())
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
                        item.setShrxm(auditorInfo.getString("SHRWC"));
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
                .findByCon(String.valueOf(types.getCode()), types.getCode());

        ProjectLifeService projectLifeService = projectLifeServiceMap.get(status.getServiceName());
        String flowcode = workflow.getFlowCode();
        Class<?> objClass = obj.getClass();

        objectService.updateState(param, flowcode, BillCheckStatusEnum.RETURN.getStatus(), AuditStatusConstants.CURRENT_CHECK_NODE, AuditStatusConstants.START_CHECK_NODE);

        // 插入审核日志
        pubAuditLogEntityService.insertAuditLog(types, param, workflow,
                getObjNextShjd(objClass, obj), param.getMoney(), "收回", null);

        return projectLifeService.getDetail(null, param.getBillId(), param.getBillNo());
    }

    @Override
    public Object checkCallback(AuditParam param, DocumentStatus status, BillnoType types) {

        ProjectUpdateAudit objectService = Optional.ofNullable(projectUpdateAuditMap.get(status.getObjectServiceName()))
                .orElseThrow(() -> new GlobalException("单据服务不存在，请联系管理员"));
        //查询单据目前情况--判断单据是否存在
        Object obj = Optional.ofNullable(objectService.getByIdOrBh(param.getBillId(), param.getBillNo()))
                .orElseThrow(() -> new GlobalException("单据不存在"));
        PubWorkFlowEntity workFlowEntity = pubWorkFlowEntityService.findByCon(String.valueOf(types.getCode()), types.getCode());
        ProjectLifeService projectLifeService = projectLifeServiceMap.get(status.getServiceName());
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

        PubWorkFlowEntity workflow = pubWorkFlowEntityService.findByCon(String.valueOf(types.getCode()), types.getCode());
        ProjectLifeService projectLifeService = projectLifeServiceMap.get(status.getServiceName());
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
        // 插入审核日志
        param.setCzmc("审核");
        objectService.updateState(param, flowcode, billState, curShjd, tempNextSHJD);
        pubAuditLogEntityService.insertAuditLog(types, param, workflow,
                tempCurrentSHJD, param.getMoney(), "已审核", null);

        return  projectLifeService.getDetail(null,param.getBillId(),param.getBillNo());

    }

    @Override
    public Object checkCallbackSkipAudit(AuditParam param, BillnoType types, DocumentStatus status) {
        return null;
    }

    @Override
    public JSONObject queryCheckLog(AuditParam param, BillnoType types, DocumentStatus status) {
        ProjectUpdateAudit objectService = Optional.ofNullable(projectUpdateAuditMap.get(status.getServiceName()))
                .orElseThrow(() -> new GlobalException("单据服务不存在，请联系管理员"));
        Object object = Optional.ofNullable(objectService.getByIdOrBh(param.getBillId(), param.getBillNo()))
                .orElseThrow(() -> new GlobalException("单据不存在，请联系管理员"));

        List<PubObjFlowEntity> pubObjFlowModels = pubObjFlowEntityService.selectByCon(types.getCode().toString(),  param.getBillNo());
        if(pubObjFlowModels.isEmpty()){
            throw new GlobalException(400, "缺少审核流程");
        }
        List<Integer> auditFlagList = pubObjFlowModels.stream().map(item -> Integer.parseInt(item.getAuditFlag()))
                .collect(Collectors.toList());
        List<PubObjFlowTempEntity> pubObjFlowTempModels = pubObjFlowTempEntityService.selectByDjlxidInJddm(types.getCode(), auditFlagList);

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
            logTitleList.add(result);
        });

        //1.获取审批流id
        PubWorkFlowEntity pubworkflowModel = pubWorkFlowEntityService.findByCon(types.getModCode(), types.getCode());
        String flowCode = pubworkflowModel.getFlowCode();

        LambdaQueryWrapper<PubAuditLogEntity> ew = new LambdaQueryWrapper<>();
                ew.eq(PubAuditLogEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(PubAuditLogEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .eq(PubAuditLogEntity::getBillid, param.getBillNo())
                .eq(PubAuditLogEntity::getFlowcode, flowCode)
                .orderByAsc(PubAuditLogEntity::getLogid);
        List<PubAuditLogEntity> logList = pubAuditLogEntityService.list(ew);

        for(int i = 0; i < logList.size(); i++){
            PubAuditLogEntity model = logList.get(i);
            if(!"退回编制人".equals(model.getAtype())){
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

        com.alibaba.fastjson.JSONObject result = new com.alibaba.fastjson.JSONObject();
        result.put("logList", logList);
        result.put("logTitleList", logTitleList);

        return result;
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

}
