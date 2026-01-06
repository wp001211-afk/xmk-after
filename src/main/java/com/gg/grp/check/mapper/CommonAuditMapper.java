package com.gg.grp.check.mapper;

import com.alibaba.fastjson.JSONObject;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.project.vo.CheckProjectBillVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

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
     * @param mlid 模块ID/单据编号
     * @param con 审核条件
     * @param kjnd 会计年度
     * @param gsdm 公司代码
     * @return 是否有效
     */
    Boolean validAuditNodeCommon(@Param("tableName") String tableName,
                                 @Param("mlid") String mlid,
                                 @Param("con") String con,
                                 @Param("kjnd") String kjnd,
                                 @Param("gsdm") String gsdm);

    /**
     * 查找审核人信息（通用方法）
     * 固定使用 DJBH（单据编号）作为查询条件
     * @param mlid 模块ID/单据编号
     * @param con SQL条件（完整的子查询）
     * @param kjnd 会计年度
     * @param gsdm 公司代码
     * @return 审核人信息
     */
    JSONObject findAuditorInfoCommon(@Param("mlid") String mlid,
                                     @Param("con") String con,
                                     @Param("kjnd") String kjnd,
                                     @Param("gsdm") String gsdm);


    /**
     * 查询审核日志记录数
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @param param QuerySimpleParam模型
     * @param proposer 审核人
     * @return 审核日志记录数
     */
    Long findLogTotal(@Param("tableName") String tableName,@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
                      @Param("p") QueryCheckParam param, @Param("proposer") String proposer);


    /**
     * 获取审核总条数
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @param tableName 表名
     * @param param QuerySimpleParam模型
     * @param zydm 职员代码
     * @param zyxm 职员姓名
     * @return 待审核的总条数
     */
    Long findCheckBillTotal(@Param("tableName") String tableName,@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
                            @Param("p") QueryCheckParam param, @Param("zydm") String zydm, @Param("zyxm") String zyxm);


    /**
     * 获取我的申请记录数
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @param param QuerySimpleParam模型
     * @param zydm 职员代码
     * @param zyxm 职员姓名
     * @return 我的申请记录数
     */
    Long findMyApplicationsTotal(@Param("tableName") String tableName,@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
                                 @Param("p") QueryCheckParam param, @Param("zydm") String zydm, @Param("zyxm") String zyxm);
}

