package com.gg.grp.check.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.StringTool;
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
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;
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

        // 不是指定状态 --> 提交给app处理
        param.setCzmc("提交");
        objectService.updateState(param, flowCode, 2, -9, 1);

        // 触发app
        AuditServiceImpl auditService = applicationContext.getBean(AuditServiceImpl.class);
        auditService.commitProxy(types, param.getBillNo(), param.getMoney().doubleValue(), param.getAuditor(), objectService);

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

        objectService.updateState(param, flowcode, 7, 0, -9);

        // 插入审核日志
        pubAuditLogEntityService.insertAuditLog(types, param, workflow,
                getObjNextShjd(objClass, obj), param.getMoney(), "收回", null);

        return projectLifeService.getDetail(null, param.getBillId(), param.getBillNo());
    }

    @Override
    public Object checkCallback(AuditParam param, DocumentStatus status, BillnoType types) {
        return null;
    }

    @Override
    public Object check(AuditParam param, BillnoType types, DocumentStatus status) {
        return null;
    }

    @Override
    public Object checkCallbackSkipAudit(AuditParam param, BillnoType types, DocumentStatus status) {
        return null;
    }

    @Override
    public JSONObject queryCheckLog(AuditParam param, BillnoType types, DocumentStatus status) {
        return null;
    }

    //    public Map<Integer, List<PubObjFlowTempEntity>> commitProxy(BillnoType bilUType, String mid, Double v, String auditor, ProjectUpdateAudit objectService) {
//        String gsdm = LoginInfo.getCurrCorpCode();
//        String kjnd = LoginInfo.getCurrAccountantYear();
//        // 记录日志
//        List<PubObjFlowTempEntity> pubObjFlowTempModels = pubObjFlowTempEntityService.setectListByDjlxid(bilUType.getCode())
//                .stream()
//                .filter(item -> {
//                    boolean flag = true;
//                    if (StringUtils.isNotBlank(item.getJdshtj())) {
//                        // 查看条件，在这个单据中是否符合
//                        flag = objectService.valldAuditMode(mid, item.getJdshtj(), kjnd, gsdm);
//                    }
//                    return flag;
//                })
//                .peek(item -> {
//                    if (StringUtils.isBlank(item.getShrdm())) {
//                        JSONObject auditorInfo = objectService.findAuditorInfo(mid, item.getShrtj(), kjnd, gsdm);
//                        item.setShrdm(auditorInfo.getString("SHRDM"));
//                        item.setShrzm(auditorInfo.getString("SHRMC"));
//                    }
//                })
//                .collect(Collectors.toList());
//
//        Map<Integer, List<PubObjFlowTempEntity>> listMap = pubObjFlowTempModels.stream()
//                .collect(Collectors.groupingBy(PubObjFlowTempEntity::getJddm));
//
//        if (StringUtils.isNotBlank(auditor)) {
//            List<PubObjFlowTempEntity> models = listMap.get(1);
//            PubObjFlowTempEntity model = models.get(0);
//            model.setShrdm(StringTool.getFHString(auditor));
//            model.setShrxm(StringTool.getEHString(auditor));
//            models.removeIf(item -> models.indexOf(item) != 0);
//        }
//        return listMap;
//    }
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
