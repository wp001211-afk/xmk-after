package com.gg.grp.check.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.check.model.PubAuditLogEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 审核日志映射器接口
 * @author rmx
 */
@Mapper
public interface PubAuditLogEntityMapper extends BaseMapper<PubAuditLogEntity> {

    /**
     * 根据单据ID查询审核日志
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @param billid 单据ID
     * @param flowcode 流程代码
     * @return 审核日志列表
     */
    List<PubAuditLogEntity> selectByBillId(@Param("gsdm") String gsdm,
                                           @Param("kjnd") String kjnd,
                                           @Param("billid") String billid,
                                           @Param("flowcode") String flowcode);
                                     
    /**
     * 查询最大日志ID
     * @return 最大日志ID
     */
    Integer selectMaxLogID();
} 