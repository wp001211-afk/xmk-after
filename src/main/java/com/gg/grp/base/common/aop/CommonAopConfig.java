package com.gg.grp.base.common.aop;

import com.alibaba.fastjson.JSONArray;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BillCheckStatusEnum;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.check.interfacefile.ProjectUpdateAudit;
import com.gg.grp.check.mapper.PaoShFlowEntityMapper;
import com.gg.grp.check.model.*;
import com.gg.grp.check.param.AuditParam;
import com.gg.grp.check.service.PubAuditLogEntityService;
import com.gg.grp.check.service.PubObjFlowEntityService;
import com.gg.grp.check.service.PubWorkFlowEntityService;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.stereotype.Component;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.DefaultTransactionDefinition;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
import java.net.InetAddress;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Aspect
@Component
public class CommonAopConfig {

    @Autowired
    private DataSourceTransactionManager transactionManager;

    @Autowired
    private PubObjFlowEntityService pubObjFlowService;

    @Autowired
    private PubWorkFlowEntityService pubworkflowService;

    @Autowired
    private PaoShFlowEntityMapper paoSHFlowMapper;

//    @Autowired
//    private IOERBillHVOService hvoService;

    @Autowired
    private PubAuditLogEntityService pubAuditLogEntityService;

//    @Autowired
//    private IIndexUseService indexUseService;
//    @Autowired
//    private IEwRuleService ruleService;

    @Pointcut(value = "execution(* com.gg.grp.*.service.impl.*.commitProxy(*, String, Double, ..))")
    private void commitCut(){};
    @Pointcut(value = "execution(* com.gg.grp.*.controller.*.*(..))")
    public void transactionalCut(){};

    @Around("transactionalCut()")
    public Object commitAround(ProceedingJoinPoint joinPoint){
        String requestURI = logInfo(joinPoint);
        DefaultTransactionDefinition transactionDefinition  = new DefaultTransactionDefinition();
        //开启事务(隔离级别为新建事务)
        transactionDefinition.setPropagationBehavior(DefaultTransactionDefinition.PROPAGATION_REQUIRED);
        TransactionStatus transactionStatus = transactionManager.getTransaction(transactionDefinition);
        Object result;
        try{
            result = joinPoint.proceed(joinPoint.getArgs());
            transactionManager.commit(transactionStatus);
        } catch (Throwable e){
            //异常回滚
            transactionManager.rollback(transactionStatus);
            log.error("请求：request:"+requestURI+" 失败。。failed..",  e);
            throw new GlobalException(500, e.getMessage());
        }
        log.info("请求：request:{} 完成。。completed..", requestURI);
        return result;
    }

    /**
     * 日志信息整理
     * @param joinPoint 请求参数
     * @return 请求的uri
     */
    private String logInfo(ProceedingJoinPoint joinPoint) {
        try {
            ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            HttpServletRequest request = attributes.getRequest();
            String remoteAddr = request.getRemoteAddr();
            String remoteHost = request.getRemoteHost();
            String requestURI = request.getRequestURI();
            UUID uuid = UUID.randomUUID();
            String uuidString = uuid.toString().replace("-", "");
            Thread.currentThread().setName(uuidString);
            Object[] args = joinPoint.getArgs();
            if (null != LoginInfo.getLoginInfo()) {
                String gsdm = LoginInfo.getCurrCorpCode();
                String kjnd = LoginInfo.getCurrBusiDate();
                String zy = StringTool.getMergeString(LoginInfo.getCurrEmployeeCode(),
                        LoginInfo.getCurrEmployeeName());
                String loginInfo = gsdm + " " + kjnd + zy;
                JSONArray argsJson = new JSONArray(Collections
                        .singletonList(Arrays.stream(args)
                                .filter(arg -> (!(arg instanceof HttpServletResponse
                                        || arg instanceof HttpServletRequest)))
                                .collect(Collectors.toList())));
                log.info("{}的{}用户：user:[{}] 使用事务：use transaction:[{}] 请求：request:{} 接到参数：{}",
                        remoteAddr, remoteHost, loginInfo, uuidString, requestURI, argsJson);
            }
            return requestURI;
        }catch (Exception e){
            log.warn("请求信息获取异常", e);
            return "";
        }
    }
    @Around("commitCut()")
    public Object billCommitAround(ProceedingJoinPoint pjp) throws Throwable {
        Object[] args = pjp.getArgs();
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        BillnoType billType = (BillnoType) args[0];
        String mlid = args[1].toString();
        Integer deleteCount = pubObjFlowService.deleteByCon(billType.getModCode(), billType.getCode(), mlid);

        Map<Integer, List<PubObjFlowTempEntity>> nodeMap = (Map<Integer, List<PubObjFlowTempEntity>>) pjp.proceed(args);

        if(!nodeMap.containsKey(0)){
            List<Integer> nodes = nodeMap.keySet().stream()
                    .sorted(Comparator.comparingInt(Integer::intValue).reversed()).collect(Collectors.toList());
            List<Integer> filterNode = new LinkedList<>();
            for(int i = 0; i < nodes.size(); i++){
                Integer node = nodes.get(i);
                String shrdm = nodeMap.get(node).stream()
                        .map(PubObjFlowTempEntity::getShrdm)
                        .reduce("", (all, a) -> {
                            all = all + "," + a;
                            return all;
                        });

                for(int j = i + 1; j < nodes.size(); j++){
                    Integer beforeNode = nodes.get(j);
                    String beforeShrdm = nodeMap.get(beforeNode).stream()
                            .map(PubObjFlowTempEntity::getShrdm)
                            .reduce("", (all, a) -> {
                                all = all + "," + a;
                                return all;
                            });

                    if(shrdm.equals(beforeShrdm)){
                        filterNode.add(node);
                    }
                }
            }

            for(Integer node : filterNode){
                nodeMap.remove(node);
            }
        }else{
            nodeMap.remove(0);
        }

        List<Integer> nodes = nodeMap.keySet().stream()
                .sorted(Comparator.comparingInt(Integer::intValue)).collect(Collectors.toList());

        PubWorkFlowEntity pubworkflowModel = pubworkflowService.findByCon(billType.getModCode(), billType.getCode());
        String flowCode = pubworkflowModel.getFlowCode();
        for (int i = 0; i < nodes.size(); i++) {
            List<PubObjFlowTempEntity> models = nodeMap.get(nodes.get(i));
            StringBuilder shrid = new StringBuilder(",");
            StringBuilder shrxm = new StringBuilder();
            models.forEach(model -> {
                shrid.append(model.getShrdm()).append(",");
                shrxm.append(model.getShrxm()).append(",");
            });

            //4.储存PUB_OBJ_FLOW
            PubObjFlowEntity pubObjFlowModel = new PubObjFlowEntity();
            pubObjFlowModel.setPofId(UUID.randomUUID().toString().toUpperCase());
            pubObjFlowModel.setGsdm(gsdm);
            pubObjFlowModel.setKjnd(kjnd);
            pubObjFlowModel.setModcode(billType.getModCode());
            pubObjFlowModel.setDjlx(String.valueOf(billType.getCode()));
            pubObjFlowModel.setDjh(mlid);
            pubObjFlowModel.setFlowcode(flowCode);
            pubObjFlowModel.setShr1(shrid.toString());
            String xm = shrxm.substring(0, shrxm.length() - 1);
            pubObjFlowModel.setShrmc(xm);

            //当前节点
            pubObjFlowModel.setAuditFlag(String.valueOf(nodes.get(i)));
            //获取下一个节点
            String auditAftFlag = "-1";
            if(i + 1 < nodes.size()){
                auditAftFlag = String.valueOf(nodes.get(i + 1));
            }

            pubObjFlowModel.setAuditAftFlag(auditAftFlag);
            pubObjFlowModel.setIsaudit("0");
            pubObjFlowModel.setSpecificCheckPerson("");
            pubObjFlowModel.setNodeName(models.get(0).getJdmc());
            //设置会签标识
            pubObjFlowModel.setCountersignFlag(models.get(0).getCountersignFlag());
            pubObjFlowService.insert(pubObjFlowModel);
            try {
                if (i==0){
                    ProjectUpdateAudit projectUpdateAudit = (ProjectUpdateAudit) args[4];
                    AuditParam auditParam = (AuditParam) args[0];
                    if (!Objects.isNull(projectUpdateAudit)){
                        projectUpdateAudit.updateState(auditParam, flowCode, BillCheckStatusEnum.COMMIT.getStatus(), -9, Integer.valueOf(pubObjFlowModel.getAuditFlag()));
                    }
                }
            } catch (Exception e) {
                throw new GlobalException("提交时单据类型异常，请联系管理员！");
            }
            //只插入向 PAO_SHFlow 插入最后一条审核信息
            if(i==(nodes.size()-1)) {
                paoSHFlowMapper.deletePAOSHFlowByMXDH(mlid);
                PaoShFlowEntity paoShowModel = new PaoShFlowEntity();
                paoShowModel.setGsdm(gsdm);
                paoShowModel.setMxdh(mlid);
                paoShowModel.setCzyid("1");
                paoShowModel.setCzyidcs("5");
                paoShowModel.setCzyname("审批节点");
                paoShowModel.setBizcode(pubworkflowModel.getBizCode());
//                paoShowModel.setBizcode("LX" + org.apache.commons.lang3.StringUtils.leftPad(String.valueOf(billType.getCode()), 5, "0"));
                paoShowModel.setFlowcode(flowCode);
                paoShowModel.setLnodeid(1);
                paoShowModel.setLnodename("部门领导审批");
                paoShowModel.setLshrid(shrid.toString());
                paoShowModel.setLshrname(shrxm.toString());
                paoShowModel.setLzt("1");
                paoShowModel.setRnodeid(1000);
                paoShowModel.setRnodename("已终审");
                paoShowModel.setRzt("2");
                paoShowModel.setOpertype("审核");
                paoShowModel.setFzrsign(0);
                paoSHFlowMapper.insert(paoShowModel);
            }
        }

        double money = (Double) args[2];
        //储存日志表PUBAUDITLOG
        PubAuditLogEntity pubauditlogModel = new PubAuditLogEntity();
        pubauditlogModel.setGsdm(gsdm);
        pubauditlogModel.setKjnd(kjnd);

        Integer newLogID = pubAuditLogEntityService.selectMaxLogId();
        if (newLogID == null) {
            newLogID = 1;
        }
        pubauditlogModel.setLogid(newLogID);
        //储存网页端的单据编号
        pubauditlogModel.setBillid(mlid);
        pubauditlogModel.setBillname(pubworkflowModel.getBizName());
        pubauditlogModel.setFlowcode(flowCode);
        pubauditlogModel.setFlowname(pubworkflowModel.getFlowName());
        pubauditlogModel.setModname(billType.getModCode());
        pubauditlogModel.setBizname(pubworkflowModel.getBizName());
        //当前审核节点号
        pubauditlogModel.setNodeseq(-9);
        //获取当前审核节点名称
//        String nodeName = pubwfnodeService.getNodeNameByNodeCode(flowCode, -9);

        pubauditlogModel.setNodename("送审人");

        pubauditlogModel.setAuditorid(LoginInfo.getCurrEmployeeCode());
        pubauditlogModel.setAuditor(LoginInfo.getCurrEmployeeName());
        pubauditlogModel.setCertigierid(0);
        pubauditlogModel.setCertigier("");
        //设置日期格式
        SimpleDateFormat df1 = new SimpleDateFormat("yyyyMMddHHmmss");
        pubauditlogModel.setAdatetime(df1.format(new Date()));


        pubauditlogModel.setAmt(BigDecimal.valueOf(money));
        pubauditlogModel.setRemark("");
        pubauditlogModel.setAtype("送审");

        SimpleDateFormat df2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        pubauditlogModel.setServDateTime(df2.format(new Date()));

        //获取本机信息
        try {
            String computerMsg = InetAddress.getLocalHost().getHostName()
                    .concat("/")
                    .concat(InetAddress.getLocalHost().getHostAddress());
            pubauditlogModel.setComputerName(computerMsg);
        } catch (Exception e) {
            throw new RuntimeException("获取本机信息异常");
        }

        pubAuditLogEntityService.save(pubauditlogModel);
//        OERBillHVOModel hvoModel = hvoService.queryHVOModel(mlid, null);
//        if (null != hvoModel) {
//            ruleService.checkRule(hvoModel.getBillCode(), CheckPoint.save);
//        }else{
//            ruleService.checkRule(mlid, CheckPoint.save);
//        }
        return nodeMap;
    }
}
