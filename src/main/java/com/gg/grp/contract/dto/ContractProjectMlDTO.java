package com.gg.grp.contract.dto;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.gg.grp.base.model.vo.AttachmentVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/14 14:44
 * @description:
 * @version: v1.0
 */
@Data
public class ContractProjectMlDTO {

    /**
     * 主键ID
     */
    private Integer id;

    /**
     * 公司代码
     */
    private String gsdm;

    /**
     * 会计年度
     */
    private String kjnd;

    /**
     * 单据编号
     */
    private String djbh;

    /**
     * 项目编号
     */
    private String xmbh;

    /**
     * 项目名称
     */
    private String xmmc;

    /**
     * 采购方案编号
     */
    private String cgfabh;

    /**
     * 采购方案名称
     */
    private String cgfamc;

    /**
     * 采购金额
     */
    private BigDecimal cgMoney;

    /**
     * 采购金额大写
     */
    private String cgJedx;

    /**
     * 采购类型代码
     */
    private String cglxdm;

    /**
     * 采购类型名称
     */
    private String cglxmc;

    /**
     * 中标金额
     */
    private BigDecimal zbje;

    /**
     * 关联项目申购流程
     */
    private String glxmsglc;

    /**
     * 备注
     */
    private String remark;

    /**
     * 填报人代码
     */
    private String tbrdm;

    /**
     * 填报人名称
     */
    private String tbrmc;

    /**
     * 填报年度
     */
    private String tbnd;

    /**
     * 填报部门代码
     */
    private String tbbmdm;

    /**
     * 填报部门名称
     */
    private String tbbmmc;

    /**
     * 送审人ID
     */
    private String ssrid;

    /**
     * 送审人名称
     */
    private String ssrmc;

    /**
     * 送审日期
     */
    private LocalDateTime ssrq;

    /**
     * 审核流程代码
     */
    private String flowCode;

    /**
     * 当前审核节点
     */
    private Integer currentShjd;

    /**
     * 下一审核节点
     */
    private Integer nextShjd;

    /**
     * 审核人ID
     */
    private String shrid;

    /**
     * 审核人名称
     */
    private String shrmc;

    /**
     * 审核日期
     */
    private LocalDateTime shrq;

    /**
     * 审核状态
     */
    private Integer shzt;

    /**
     * 创建人ID
     */
    private String createPeopleId;

    /**
     * 创建人名称
     */
    private String createPeopleName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人ID
     */
    private String updatePeopleId;

    /**
     * 修改人名称
     */
    private String updatePeopleName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除人ID
     */
    private String delPeopleId;

    /**
     * 删除人名称
     */
    private String delPeopleName;

    /**
     * 删除时间
     */
    private LocalDateTime delTime;

    /**
     * 是否删除（0 未删除；1 已删除）
     */
    private Boolean del;

    /**
     * 文件列表
     */
    @JSONField(name = "fileDownloadList")
    @Schema(description = "文件列表")
    private JSONArray fileDownloadList;


}
