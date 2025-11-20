package com.gg.grp.check.service;

import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.check.model.PubAuditLogEntity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.check.model.PubWorkFlowEntity;
import com.gg.grp.check.param.AuditParam;
import org.springframework.lang.NonNull;

import java.math.BigDecimal;

/**
 * @author 123
 * @description 针对表【PUBAUDITLOG(审核日志表)】的数据库操作Service
 * @createDate 2025-11-14 17:57:48
 */
public interface PubAuditLogEntityService extends IService<PubAuditLogEntity> {


    Integer selectMaxLogId();

    void insertAuditLog(BillnoType types, AuditParam param, PubWorkFlowEntity workflow, Integer tempCurrentSHJD, BigDecimal money, String atype,String nodeName);

    /**
     * 查询单据节点最后已审核通过的记录
     * @param flowCode 流程代码
     * @param mlid 目录id
     * @param node 节点
     * @return 最后审核记录
     */
    PubAuditLogEntity findLastAudit( String flowCode,  String mlid, Integer node);
}

