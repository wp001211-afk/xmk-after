//package com.gg.grp.jsxmk.common.aop;
//
//import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
//import com.gg.grp.jsxmk.common.consts.LoginInfo;
//import com.gg.grp.jsxmk.common.enums.BillnoConstant;
//import com.gg.grp.jsxmk.common.enums.BillnoType;
//import com.gg.grp.jsxmk.mapper.*;
//import com.gg.grp.jsxmk.model.pojo.*;
//import com.gg.grp.jsxmk.service.PubObjFlowService;
//import lombok.extern.slf4j.Slf4j;
//import org.aspectj.lang.JoinPoint;
//import org.aspectj.lang.ProceedingJoinPoint;
//import org.aspectj.lang.annotation.AfterReturning;
//import org.aspectj.lang.annotation.Around;
//import org.aspectj.lang.annotation.Aspect;
//import org.aspectj.lang.annotation.Pointcut;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Component;
//
//import java.math.BigDecimal;
//import java.net.InetAddress;
//import java.text.SimpleDateFormat;
//import java.util.*;
//import java.util.stream.Collectors;
//
///**
// * 资产业务通用AOP配置
// * 支持资产申请、资产登记、资产处置和资产管理的工作流程创建逻辑
// * 参考采购申请的提交方法实现，业务逻辑完全一致
// * @author rmx
// */
//@Slf4j
//@Aspect
//@Component
//public class ZcCommitAop {
//
//    @Autowired
//    private PubObjFlowService pubObjFlowService;
//
//    @Autowired
//    private PubWorkflowMapper pubWorkflowMapper;
//
//    @Autowired
//    private PubAuditLogEntityMapper pubAuditLogMapper;
//
//    @Autowired
//    private ZcSqmlMapper zcSqmlMapper;
//
//    @Autowired
//    private ZcglMlMapper zcglMapper;
//
//    @Autowired
//    private ZcDjmlMapper zcDjmlMapper;
//
//    @Autowired
//    private ZcCzmlMapper zcCzmlMapper;
//
//    @Autowired
//    private ZcyhywmlMapper zcyhywmlMapper;
//
//    @Autowired
//    private ZcPzmlMapper zcPzmlMapper;
//
//    /**
//     * 拦截资产申请、资产登记、资产处置、资产配置和资产保修的提交方法
//     */
//    @Pointcut(value = "execution(* com.gg.grp.jsxmk.service.impl.ZcSqmlServiceImpl.commitProxyByZcsqmlbh(*, String, double, String)) || " +
//            "execution(* com.gg.grp.jsxmk.service.impl.ZcDjmlServiceImpl.commitProxyByZcdjmlbh(*, String, double, String))  || " +
//            "execution(* com.gg.grp.jsxmk.service.impl.ZcCzmlServiceImpl.commitProxyByZcczbh(*, String, double, String)) || " +
//            "execution(* com.gg.grp.jsxmk.service.impl.ZcglMlServiceImpl.commitProxyByZcglbh(*, String, Double, String)) || " +
//            "execution(* com.gg.grp.jsxmk.service.impl.ZcyhywmlServiceImpl.commitProxyByZcyhywbh(*, String, double, String)) || " +
//            "execution(* com.gg.grp.jsxmk.service.impl.ZcPzmlServiceImpl.commitProxyByZcpzbh(*, String, double, String))")
//    private void assetCommitCut(){};
//
//    /**
//     * 资产业务提交的AOP拦截器
//     * 实现完整的工作流程创建逻辑
//     */
//    @Around("assetCommitCut()")
//    public Object assetCommitAround(ProceedingJoinPoint pjp) throws Throwable {
//        Object[] args = pjp.getArgs();
//        String gsdm = LoginInfo.getCurrCorpCode();
//        String kjnd = LoginInfo.getCurrAccountantYear();
//        BillnoType billType = (BillnoType) args[0];
//        String billId = args[1].toString();
//        Double money = (Double) args[2];
//        Boolean flag = false;
//
//        // 判断业务类型
//        String methodName = pjp.getSignature().getName();
//        String businessType;
//        if ("commitProxyByZcsqmlbh".equals(methodName)) {
//            businessType = "资产申请";
//            // 检查资产申请状态
//            LambdaUpdateWrapper<ZcSqml> wrapper = new LambdaUpdateWrapper<>();
//            wrapper.eq(ZcSqml::getZcsqmlbh, billId);
//            ZcSqml zcSqml = zcSqmlMapper.selectOne(wrapper);
//            if (zcSqml != null && "5".equals(zcSqml.getZt())){
//                flag = true;
//            }
//        } else if ("commitProxyByZcczbh".equals(methodName)) {
//            businessType = "资产处置";
//            // 检查资产处置状态
//            LambdaUpdateWrapper<ZcCzml> wrapper = new LambdaUpdateWrapper<>();
//            wrapper.eq(ZcCzml::getZcczbh, billId);
//            ZcCzml zcCzml = zcCzmlMapper.selectOne(wrapper);
//            if (zcCzml != null && "5".equals(zcCzml.getZt())){
//                flag = true;
//            }
//        } else if ("commitProxyByZcglbh".equals(methodName)) {
//            businessType = BillnoConstant.ZCGL.getBusinessType();
//            // 检查资产管理状态
//            LambdaUpdateWrapper<ZcglMl> wrapper = new LambdaUpdateWrapper<>();
//            wrapper.eq(ZcglMl::getZcbh, billId);
//            ZcglMl zcSqml = zcglMapper.selectOne(wrapper);
//            if (zcSqml != null && "5".equals(zcSqml.getZt())){
//                flag = true;
//            }
//        } else if ("commitProxyByZcyhywbh".equals(methodName)) {
//            // 检查资产用户业务状态
//            LambdaUpdateWrapper<Zcyhywml> wrapper = new LambdaUpdateWrapper<>();
//            wrapper.eq(Zcyhywml::getZcyhywbh, billId);
//            Zcyhywml zcyhywml = zcyhywmlMapper.selectOne(wrapper);
//            if (zcyhywml != null && "5".equals(zcyhywml.getZt())){
//                flag = true;
//            }
//            businessType = BillnoType.findByBillType(zcyhywml.getType()).getComment();
//        } else if ("commitProxyByZcpzbh".equals(methodName)) {
//            businessType = "资产配置";
//            // 检查资产配置状态
//            LambdaUpdateWrapper<ZcPzml> wrapper = new LambdaUpdateWrapper<>();
//            wrapper.eq(ZcPzml::getZcpzbh, billId);
//            ZcPzml zcPzml = zcPzmlMapper.selectOne(wrapper);
//            if (zcPzml != null && "5".equals(zcPzml.getZt())){
//                flag = true;
//            }
//        } else {
//            businessType = "资产登记";
//            // 检查资产登记状态
//            LambdaUpdateWrapper<ZcDjml> wrapper = new LambdaUpdateWrapper<>();
//            wrapper.eq(ZcDjml::getZcdjmlbh, billId);
//            ZcDjml zcDjml = zcDjmlMapper.selectOne(wrapper);
//            if (zcDjml != null && "5".equals(zcDjml.getZt())){
//                flag = true;
//            }
//        }
//
//        try {
//            log.info("开始处理{}提交流程，标识符：{}", businessType, billId);
//
//            // 1. 删除已存在的流程数据
//            if (!flag){
//                pubObjFlowService.deleteByBillno(billId);
//            }
//
//            // 2. 调用原始方法（更新状态等）
//            Map<Integer, List<PubObjFlowTempEntity>> nodeMap = (Map<Integer, List<PubObjFlowTempEntity>>) pjp.proceed(args);
//
//            // 3. 处理工作流程模板节点，按节点代码排序
//            Map<Integer, List<PubObjFlowTempEntity>> sortedNodeMap = new TreeMap<>(nodeMap);
//
//            // 4. 查询工作流程配置
//            PubWorkflow workflow = pubWorkflowMapper.selectByModAndBiz(gsdm, kjnd,
//                    billType.getModCode(), billType.getCode().toString());
//
//            // 根据业务类型设置默认流程配置
//            String flowCode, flowName, bizName;
//            if ("资产申请".equals(businessType)) {
//                flowCode = "ZCSQ_FLOW_001";
//                flowName = "资产申请审核流程";
//                bizName = "资产申请";
//            } else if ("资产处置".equals(businessType)) {
//                flowCode = "ZCCZ_FLOW_001";
//                flowName = "资产处置审核流程";
//                bizName = "资产处置";
//            } else if (BillnoConstant.ZCGL.getBusinessType().equals(businessType)) {
//                flowCode = BillnoConstant.ZCGL.getFlowCode();
//                flowName = BillnoConstant.ZCGL.getFlowName();
//                bizName = BillnoConstant.ZCGL.getBizName();
//            } else if ("资产配置".equals(businessType)) {
//                flowCode = "ZCPZ_FLOW_001";
//                flowName = "资产配置审核流程";
//                bizName = "资产配置";
//            }else if ("资产保修".equals(businessType)) {
//                flowCode = "ZCBX_FLOW_001";
//                flowName = "资产保修审核流程";
//                bizName = "资产保修";
//            }  else if ("资产转移".equals(businessType)) {
//                flowCode = "ZCZY_FLOW_001";
//                flowName = "资产转移审核流程";
//                bizName = "资产转移";
//            } else if ("资产更新".equals(businessType)) {
//                flowCode = "ZCGX_FLOW_001";
//                flowName = "资产更新审核流程";
//                bizName = "资产更新";
//            } else if ("资产延用".equals(businessType)) {
//                flowCode = "ZCYY_FLOW_001";
//                flowName = "资产延用审核流程";
//                bizName = "资产延用";
//            } else if ("资产报失".equals(businessType)) {
//                flowCode = "ZCBS_FLOW_001";
//                flowName = "资产报失审核流程";
//                bizName = "资产报失";
//            } else if ("离职移交".equals(businessType)) {
//                flowCode = "LZYJ_FLOW_001";
//                flowName = "离职移交审核流程";
//                bizName = "离职移交";
//            } else if ("资产交库".equals(businessType)) {
//                flowCode = "ZCJK_FLOW_001";
//                flowName = "资产交库审核流程";
//                bizName = "资产交库";
//            }else {
//                flowCode = "ZCDJ_FLOW_001";
//                flowName = "资产登记审核流程";
//                bizName = "资产登记";
//            }
//
//            if (workflow != null) {
//                flowCode = workflow.getFlowcode();
//                flowName = workflow.getFlowname();
//                bizName = workflow.getBizname();
//            }
//
//            // 5. 创建工作流程实例
//            if (!flag){
//                createWorkflowInstance(sortedNodeMap, billType, billId, flowCode, gsdm, kjnd);
//            }
//
//            // 6. 创建提交审核日志
//            createSubmitAuditLog(billType, billId, money, workflow, flowCode, flowName, bizName, gsdm, kjnd);
//
//            log.info("{}提交流程处理完成，标识符：{}", businessType, billId);
//            return sortedNodeMap;
//
//        } catch (Exception e) {
//            log.error("处理{}提交流程失败，标识符：{}，错误：{}", businessType, billId, e.getMessage(), e);
//            throw e;
//        }
//    }
//
//    /**
//     * 资产业务提交后置处理
//     * 根据业务类型分别更新对应的表
//     */
//    @AfterReturning(value = "assetCommitCut()", returning = "res")
//    public void assetCommitAfterAround(JoinPoint joinPoint, Object res) {
//        try {
//            Map<Integer, List<PubObjFlowTempEntity>> listMap = (Map<Integer, List<PubObjFlowTempEntity>>) res;
//            Map<Integer, List<PubObjFlowTempEntity>> nodeMap = new TreeMap<>(listMap);
//
//            Object[] args = joinPoint.getArgs();
//            BillnoType billnoType = (BillnoType) args[0];
//            String flowId = args[1].toString();
//
//            // 判断业务类型
//            String methodName = joinPoint.getSignature().getName();
//            String businessType;
//            if ("commitProxyByZcsqmlbh".equals(methodName)) {
//                businessType = "资产申请";
//            } else if ("commitProxyByZcczbh".equals(methodName)) {
//                businessType = "资产处置";
//            } else if (BillnoConstant.ZCGL.getMethod().equals(methodName)) {
//                businessType = BillnoConstant.ZCGL.getBusinessType();
//            } else if ("commitProxyByZcbxbh".equals(methodName)) {
//                businessType = "资产保修";
//            } else if ("commitProxyByZcpzbh".equals(methodName)) {
//                businessType = "资产配置";
//            } else {
//                businessType = "资产登记";
//            }
//
//            // 获取第一个审核节点
//            int nextNode = nodeMap.keySet().stream()
//                    .min(Integer::compareTo)
//                    .orElse(1); // 如果没有节点，默认为1
//
//            String gsdm = LoginInfo.getCurrCorpCode();
//            String kjnd = LoginInfo.getCurrAccountantYear();
//
//            // 查询工作流程配置
//            PubWorkflow workflow = pubWorkflowMapper.selectByModAndBiz(gsdm, kjnd,
//                    billnoType.getModCode(), billnoType.getCode().toString());
//
//            String flowCode = workflow != null ? workflow.getFlowcode() : getDefaultFlowCode(businessType);
//
//            // 根据业务类型进行后置处理
//            if ("资产申请".equals(businessType)) {
//                updateZcSqmlAfterCommit(flowId, flowCode, nextNode);
//            } else if ("资产处置".equals(businessType)) {
//                updateZcCzmlAfterCommit(flowId, flowCode, nextNode);
//            } else if (BillnoConstant.ZCGL.getBusinessType().equals(businessType)){
//                updateZcglAfterCommit(flowId, flowCode, nextNode);
//            } else if ("资产保修".equals(businessType)) {
//                updateZcbxmlAfterCommit(flowId, flowCode, nextNode);
//            } else if ("资产配置".equals(businessType)) {
//                updateZcPzmlAfterCommit(flowId, flowCode, nextNode);
//            } else {
//                updateZcDjmlAfterCommit(flowId, flowCode, nextNode);
//            }
//
//            log.info("{}提交后置处理完成，标识符：{}，当前审核节点：-9，下一审核节点：{}，流程代码：{}",
//                    businessType, flowId, nextNode, flowCode);
//
//        } catch (Exception e) {
//            log.error("资产业务提交后置处理失败，错误：{}", e.getMessage(), e);
//            throw new RuntimeException("资产业务提交后置处理失败：" + e.getMessage(), e);
//        }
//    }
//
//    /**
//     * 更新资产申请提交后的状态
//     */
//    private void updateZcSqmlAfterCommit(String zcsqmlbh, String flowCode, int nextNode) {
//        // 更新资产申请状态为已提交(2)
//        LambdaUpdateWrapper<ZcSqml> updateWrapper = new LambdaUpdateWrapper<>();
//        updateWrapper.eq(ZcSqml::getZcsqmlbh, zcsqmlbh)
//                .set(ZcSqml::getZt, "2"); // 2-已提交状态
//
//        int result = zcSqmlMapper.update(null, updateWrapper);
//
//        log.info("资产申请状态已更新为已提交(2)，zcsqmlbh：{}，流程代码：{}，下一审核节点：{}", zcsqmlbh, flowCode, nextNode);
//    }
//
//    /**
//     * 更新资产处置提交后的状态
//     */
//    private void updateZcCzmlAfterCommit(String zcczbh, String flowCode, int nextNode) {
//        // 更新资产处置状态为已提交(2)
//        LambdaUpdateWrapper<ZcCzml> updateWrapper = new LambdaUpdateWrapper<>();
//        updateWrapper.eq(ZcCzml::getZcczbh, zcczbh)
//                .set(ZcCzml::getZt, "2") // 2-已提交状态
//                .set(ZcCzml::getXgrq, new Date()); // 更新修改时间
//
//        zcCzmlMapper.update(null, updateWrapper);
//
//        log.info("资产处置状态已更新为已提交(2)，zcczbh：{}，流程代码：{}，下一审核节点：{}", zcczbh, flowCode, nextNode);
//    }
//
//    /**
//     * 更新资产登记提交后的状态
//     */
//    private void updateZcDjmlAfterCommit(String zcdjmlbh, String flowCode, int nextNode) {
//        // 更新资产登记状态为已提交(2)
//        LambdaUpdateWrapper<ZcDjml> updateWrapper = new LambdaUpdateWrapper<>();
//        updateWrapper.eq(ZcDjml::getZcdjmlbh, zcdjmlbh)
//                .set(ZcDjml::getZt, "2") // 2-已提交状态
//                .set(ZcDjml::getXgrq, new Date()); // 更新修改时间
//
//        zcDjmlMapper.update(null, updateWrapper);
//
//        log.info("资产登记状态已更新为已提交(2)，zcdjmlbh：{}，流程代码：{}，下一审核节点：{}", zcdjmlbh, flowCode, nextNode);
//    }
//
//    /**
//     * 更新资产管理提交后的状态
//     */
//    private void updateZcglAfterCommit(String zcglbh, String flowCode, int nextNode) {
//        // 更新资产登记状态为已提交(2)
//        LambdaUpdateWrapper<ZcglMl> updateWrapper = new LambdaUpdateWrapper<>();
//        updateWrapper.eq(ZcglMl::getZcbh, zcglbh)
//                .set(ZcglMl::getZt, "2"); // 2-已提交状态
//
//        int result = zcglMapper.update(null, updateWrapper);
//
//        log.info("资产管理状态已更新为已提交(2)，zcdjmlbh：{}，流程代码：{}，下一审核节点：{}", zcglbh, flowCode, nextNode);
//    }
//
//    /**
//     * 根据业务类型获取默认流程代码
//     */
//    private String getDefaultFlowCode(String businessType) {
//        if ("资产申请".equals(businessType)) {
//            return "ZCSQ_FLOW_001";
//        } else if ("资产处置".equals(businessType)) {
//            return "ZCCZ_FLOW_001";
//        } else if (BillnoConstant.ZCGL.getBusinessType().equals((businessType))) {
//            return BillnoConstant.ZCGL.getFlowCode();
//        } else if ("资产保修".equals(businessType)) {
//            return "ZCBX_FLOW_001";
//        } else if ("资产配置".equals(businessType)) {
//            return "ZCPZ_FLOW_001";
//        } else {
//            return "ZCDJ_FLOW_001";
//        }
//    }
//
//    /**
//     * 创建工作流程实例
//     */
//    private void createWorkflowInstance(Map<Integer, List<PubObjFlowTempEntity>> nodeMap,
//                                      BillnoType billType, String flowId, String flowCode,
//                                      String gsdm, String kjnd) {
//        List<Integer> keys = nodeMap.keySet().stream().sorted().collect(Collectors.toList());
//
//        for (int i = 0; i < keys.size(); i++) {
//            List<PubObjFlowTempEntity> models = nodeMap.get(keys.get(i));
//            StringBuilder shrid = new StringBuilder(",");
//            StringBuilder shrxm = new StringBuilder(",");
//
//            models.forEach(model -> {
//                shrid.append(model.getShrdm()).append(",");
//                shrxm.append(model.getShrxm()).append(",");
//            });
//
//            // 创建工作流程实例
//            PubObjFlowEntity pubObjFlow = new PubObjFlowEntity();
//            pubObjFlow.setPofId(UUID.randomUUID().toString().replace("-", "").substring(0, 20));
//            pubObjFlow.setGsdm(gsdm);
//            pubObjFlow.setKjnd(kjnd);
//            pubObjFlow.setModcode(billType.getModCode());
//            pubObjFlow.setDjlx(billType.getCode().toString());
//            pubObjFlow.setDjh(flowId); // 资产申请用ZCSQMLBH，资产登记用ZCDJMLBH
//            pubObjFlow.setFlowcode(flowCode);
//            pubObjFlow.setShr1(shrid.toString());
//
//            String xm = shrxm.length() > 0 ? shrxm.substring(0, shrxm.length() - 1) : "";
//            pubObjFlow.setShrmc(xm);
//
//            // 当前节点
//            pubObjFlow.setAuditFlag(models.get(0).getXh());
//
//            // 获取下一个节点
//            String auditAftFlag = "-1";
//            if (i + 1 < keys.size()) {
//                auditAftFlag = nodeMap.get(keys.get(i+1)).get(0).getXh();
//            }
//
//            pubObjFlow.setAuditAftFlag(auditAftFlag);
//            pubObjFlow.setIsaudit("0");
//            pubObjFlow.setSpecificCheckPerson("");
//            pubObjFlow.setNodeName(models.get(0).getJdmc());
//
//            pubObjFlowService.insert(pubObjFlow);
//        }
//    }
//
//    /**
//     * 创建提交审核日志
//     */
//    private void createSubmitAuditLog(BillnoType billType, String flowId, Double money,
//                                    PubWorkflow workflow, String flowCode, String flowName,
//                                    String bizName, String gsdm, String kjnd) {
//        PubAuditLog auditLog = new PubAuditLog();
//        auditLog.setGsdm(gsdm);
//        auditLog.setKjnd(kjnd);
//
//        // 获取新的日志ID
//        Integer newLogID = pubAuditLogMapper.selectMaxLogID();
//        if (newLogID == null) {
//            newLogID = 1;
//        } else {
//            newLogID = newLogID + 1;
//        }
//        auditLog.setLogid(newLogID);
//
//        // 设置单据信息
//        auditLog.setBillid(flowId); // 资产申请用ZCSQMLBH，资产登记用ZCDJMLBH
//        auditLog.setBillname(bizName);
//        auditLog.setFlowcode(flowCode);
//        auditLog.setFlowname(flowName);
//        auditLog.setModname(billType.getModCode());
//        auditLog.setBizname(bizName);
//
//        // 设置审核节点信息（-9表示送审人）
//        auditLog.setNodeseq(-9);
//        auditLog.setNodename("送审人");
//        auditLog.setLogseq(newLogID); // 使用同样的ID作为序列号
//
//        // 设置审核人信息
//        auditLog.setAuditorid(LoginInfo.getCurrEmployeeCode());
//        auditLog.setAuditor(LoginInfo.getCurrEmployeeName());
//        auditLog.setCertigierid(0);
//        auditLog.setCertigier("");
//
//        // 设置审核时间
//        SimpleDateFormat df1 = new SimpleDateFormat("yyyyMMddHHmmss");
//        auditLog.setAdatetime(df1.format(new Date()));
//
//        // 设置金额和备注
//        auditLog.setAmt(money != null ? new BigDecimal(money) : BigDecimal.ZERO);
//        auditLog.setRemark("");
//        auditLog.setAtype("送审");
//
//        // 设置服务器时间
//        SimpleDateFormat df2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//        auditLog.setServDateTime(df2.format(new Date()));
//
//        // 设置计算机信息
//        try {
//            String computerMsg = InetAddress.getLocalHost().getHostName()
//                    + "/" + InetAddress.getLocalHost().getHostAddress();
//            auditLog.setComputerName(computerMsg);
//        } catch (Exception e) {
//            auditLog.setComputerName("Unknown");
//        }
//
//        // 保存审核日志
//        pubAuditLogMapper.insert(auditLog);
//    }
//
//    /**
//     * 更新资产保修提交后的状态
//     */
//    private void updateZcbxmlAfterCommit(String zcbxbh, String flowCode, int nextNode) {
//        // 更新资产保修状态为已提交(2)
//        LambdaUpdateWrapper<Zcyhywml> updateWrapper = new LambdaUpdateWrapper<>();
//        updateWrapper.eq(Zcyhywml::getZcyhywbh, zcbxbh)
//                .set(Zcyhywml::getZt, "2") // 2-已提交状态
//                .set(Zcyhywml::getXgrq, new Date()); // 更新修改时间
//
//        zcyhywmlMapper.update(null, updateWrapper);
//
//        log.info("资产保修状态已更新为已提交(2)，zcbxbh：{}，流程代码：{}，下一审核节点：{}", zcbxbh, flowCode, nextNode);
//    }
//
//    /**
//     * 更新资产配置提交后的状态
//     */
//    private void updateZcPzmlAfterCommit(String zcpzbh, String flowCode, int nextNode) {
//        // 更新资产配置状态为已提交(2)
//        LambdaUpdateWrapper<ZcPzml> updateWrapper = new LambdaUpdateWrapper<>();
//        updateWrapper.eq(ZcPzml::getZcpzbh, zcpzbh)
//                .set(ZcPzml::getZt, "2") // 2-已提交状态
//                .set(ZcPzml::getXgrq, new Date()); // 更新修改时间
//
//        zcPzmlMapper.update(null, updateWrapper);
//
//        log.info("资产配置状态已更新为已提交(2)，zcpzbh：{}，流程代码：{}，下一审核节点：{}", zcpzbh, flowCode, nextNode);
//    }
//}