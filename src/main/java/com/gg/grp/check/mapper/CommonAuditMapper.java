package com.gg.grp.check.mapper;

import com.alibaba.fastjson.JSONObject;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 通用审核 Mapper
 * 提供审核相关的通用方法，避免在各个 Mapper 中重复定义
 * 
 * @author: system
 * @createTime: 2025/12/19
 * @description: 通用审核Mapper接口
 * @version: v1.0
 */
@Mapper
public interface CommonAuditMapper {

    /**
     * 验证审核节点（通用方法）
     * @param tableName 表名
     * @param pkField 主键字段名
     * @param mlid 模块ID/单据编号
     * @param con 审核条件
     * @param kjnd 会计年度
     * @param gsdm 公司代码
     * @return 是否有效
     */
    Boolean validAuditNodeCommon(@Param("tableName") String tableName,
                                 @Param("pkField") String pkField,
                                 @Param("mlid") String mlid,
                                 @Param("con") String con,
                                 @Param("kjnd") String kjnd,
                                 @Param("gsdm") String gsdm);

    /**
     * 查找审核人信息（通用方法）
     * @param pkField 主键字段名
     * @param mlid 模块ID/单据编号
     * @param con SQL条件（完整的子查询）
     * @param kjnd 会计年度
     * @param gsdm 公司代码
     * @return 审核人信息
     */
    JSONObject findAuditorInfoCommon(@Param("pkField") String pkField,
                                     @Param("mlid") String mlid,
                                     @Param("con") String con,
                                     @Param("kjnd") String kjnd,
                                     @Param("gsdm") String gsdm);
}

