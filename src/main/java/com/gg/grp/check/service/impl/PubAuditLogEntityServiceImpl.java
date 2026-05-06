package com.gg.grp.check.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.check.model.PubAuditLogEntity;
import com.gg.grp.check.model.PubObjFlowEntity;
import com.gg.grp.check.model.PubWorkFlowEntity;
import com.gg.grp.check.service.PubAuditLogEntityService;
import com.gg.grp.check.mapper.PubAuditLogEntityMapper;
import com.gg.grp.check.param.AuditParam;
import com.gg.grp.check.service.PubObjFlowEntityService;
import com.gg.grp.check.service.PubObjFlowTempEntityService;
import com.gg.grp.check.service.PubwfNodeEntityService;
import lombok.RequiredArgsConstructor;
import org.hibernate.validator.internal.metadata.PredefinedScopeBeanMetaDataManager;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.net.InetAddress;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * @author 123
 * @description 针对表【PUBAUDITLOG(审核日志表)】的数据库操作Service实现
 * @createDate 2025-11-14 17:57:48
 */
@Service
@RequiredArgsConstructor
public class PubAuditLogEntityServiceImpl extends ServiceImpl<PubAuditLogEntityMapper, PubAuditLogEntity>
        implements PubAuditLogEntityService{

    private final PubObjFlowTempEntityService pubObjFlowTempService;
    private final PubwfNodeEntityService pubwfNodeEntityService;
    private final PubObjFlowEntityService pubObjFlowEntityService;
    @Override
    public Integer selectMaxLogId() {
        return baseMapper.selectMaxLogID();
    }

    @Override
    public void insertAuditLog(BillnoType billType, AuditParam param, PubWorkFlowEntity workflow, Integer tempCurrentSHJD, BigDecimal money, String atype, String nodeName) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        PubAuditLogEntity pubauditLogModel = new PubAuditLogEntity();
        pubauditLogModel.setGsdm(gsdm);
        pubauditLogModel.setKjnd(kjnd);

        Integer newLogID = baseMapper.selectMaxLogID();
        if (newLogID == null) {
            newLogID = 1;
        }

        pubauditLogModel.setLogid(newLogID);
        pubauditLogModel.setLogseq(newLogID);
        // 储存网页端的单据编号
        pubauditLogModel.setBillid(param.getBillNo());
        pubauditLogModel.setBillname(workflow.getBizName());
        pubauditLogModel.setFlowcode(workflow.getFlowCode());
        pubauditLogModel.setFlowname(workflow.getFlowName());
        pubauditLogModel.setModname(billType.getModCode());
        pubauditLogModel.setBizname(workflow.getBizName());
        // 当前审核节点号
        pubauditLogModel.setNodeseq(tempCurrentSHJD);
        // 获取当前审核节点名称
        if (nodeName == null) {
//            nodeName = pubwfNodeEntityService.getNodeNameByNodeCode(workflow.getFlowCode(), tempCurrentSHJD);
//            nodeName = pubObjFlowTempService.selectJdmcByJddmAndDjlxid(billType.getCode(),
//                    tempCurrentSHJD);
            PubObjFlowEntity pubObjFlow = pubObjFlowEntityService.selectNowNodeByCon(workflow.getFlowCode(), String.valueOf(billType.getCode()), param.getBillNo(), tempCurrentSHJD);
            nodeName = pubObjFlow.getNodeName();
        }
        pubauditLogModel.setNodename(nodeName);
        //判断是不是知会的节点
        if (param.getZhjsmc()!= null && !param.getZhjsmc().isEmpty()){
            pubauditLogModel.setAuditorid(StringTool.listToString(param.getZhjsrList()));
            pubauditLogModel.setAuditor(param.getZhjsmc());
        }else {
            pubauditLogModel.setAuditorid(LoginInfo.getCurrEmployeeCode());
            pubauditLogModel.setAuditor(LoginInfo.getCurrEmployeeName());
        }
        pubauditLogModel.setCertigierid(0);
        pubauditLogModel.setCertigier("");
        //设置日期格式
        SimpleDateFormat df1 = new SimpleDateFormat("yyyyMMddHHmmss");
        pubauditLogModel.setAdatetime(df1.format(new Date()));
        pubauditLogModel.setAmt(money);
        pubauditLogModel.setRemark(param.getOpinion());
        pubauditLogModel.setAtype(atype);
        String pofId = UUID.randomUUID().toString();
        pubauditLogModel.setPofId(pofId);

        SimpleDateFormat df2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        pubauditLogModel.setServDateTime(LocalDateTime.now());
        //获取本机信息
        try {
            String computerMsg = InetAddress.getLocalHost().getHostName()
                    .concat("/")
                    .concat(InetAddress.getLocalHost().getHostAddress());
            pubauditLogModel.setComputerName(computerMsg);
        } catch (Exception e) {
            throw new GlobalException("获取本机信息失败");
        }

        baseMapper.insert(pubauditLogModel);

    }

    @Override
    public PubAuditLogEntity findLastAudit( String flowCode,  String mlid, Integer node) {
        LambdaQueryWrapper<PubAuditLogEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PubAuditLogEntity::getGsdm, LoginInfo.getCurrCorpCode())
//                .eq(PubAuditLogEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .eq(PubAuditLogEntity::getBillid, mlid)
                .eq(PubAuditLogEntity::getFlowcode, flowCode)
                .eq(PubAuditLogEntity::getAtype, "已审核")
                .eq(node != null, PubAuditLogEntity::getNodeseq, node)
                .orderByDesc(PubAuditLogEntity::getLogid);
        return list(wrapper).get(0);
//        return this.lambdaQuery()
//                .eq(PubAuditLogEntity::getGsdm, LoginInfo.getCurrCorpCode())
//                .eq(PubAuditLogEntity::getKjnd, LoginInfo.getCurrAccountantYear())
//                .eq(PubAuditLogEntity::getBillid, mlid)
//                .eq(PubAuditLogEntity::getFlowcode, flowCode)
//                .eq(PubAuditLogEntity::getAtype, "已审核")
//                .eq(node != null, PubAuditLogEntity::getNodeseq, node)
//                .orderByDesc(PubAuditLogEntity::getLogid)
//                .one();
    }
}





