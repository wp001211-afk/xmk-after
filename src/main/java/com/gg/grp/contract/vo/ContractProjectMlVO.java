package com.gg.grp.contract.vo;

import cn.hutool.core.text.replacer.StrReplacer;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.base.model.vo.AttachmentVO;
import com.itextpdf.text.pdf.PRIndirectReference;
import com.sun.org.apache.xpath.internal.SourceTree;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.apache.poi.hwpf.model.SectionTable;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STEdGrp;
import org.springframework.data.redis.connection.ReactiveStringCommands;

import javax.print.attribute.standard.PrinterURI;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

/**
 * @author: WangPeng
 * @createTime: 2025/12/14 14:44
 * @description:
 * @version: v1.0
 */
@Data
public class ContractProjectMlVO {

    /**
     * 主键ID
     */
    @JSONField(name = "id")
    @Schema(description = "主键ID")
    private Integer id;

//    /**
//     * 公司代码
//     */
//    @JSONField(name = "gsdm")
//    @Schema(description = "公司代码")
//    private String gsdm;
//
//    /**
//     * 会计年度
//     */
//    @JSONField(name = "kjnd")
//    @Schema(description = "会计年度")
//    private String kjnd;

    /**
     * 单据编号
     */
    @JSONField(name = "djbh")
    @Schema(description = "单据编号")
    private String djbh;

    /**
     * 项目编号
     */
    @JSONField(name = "xmbh")
    @Schema(description = "项目编号")
    private String xmbh;

    /**
     * 项目名称
     */
    @JSONField(name = "xmmc")
    @Schema(description = "项目名称")
    private String xmmc;

    /**
     * 采购方案编号
     */
    @JSONField(name = "cgfabh")
    @Schema(description = "采购方案编号")
    private String cgfabh;

    /**
     * 采购方案名称
     */
    @JSONField(name = "cgfamc")
    @Schema(description = "采购方案名称")
    private String cgfamc;

    /**
     * 采购金额
     */
    @JSONField(name = "cgMoney")
    @Schema(description = "采购金额")
    private BigDecimal cgMoney;

    /**
     * 采购金额大写
     */
    @JSONField(name = "cgJedx")
    @Schema(description = "采购金额大写")
    private String cgJedx;

    /**
     * 采购类型代码
     */
    @JSONField(name = "cglxdm")
    @Schema(description = "采购类型代码")
    private String cglxdm;

    /**
     * 采购类型名称
     */
    @JSONField(name = "cglxmc")
    @Schema(description = "采购类型名称")
    private String cglxmc;

    /**
     * 中标金额
     */
    @JSONField(name = "zbje")
    @Schema(description = "中标金额")
    private BigDecimal zbje;

    /**
     * 关联项目申购流程
     */
    @JSONField(name = "glxmsglc")
    @Schema(description = "关联项目申购流程")
    private String glxmsglc;

    /**
     * 备注
     */
    @JSONField(name = "remark")
    @Schema(description = "备注")
    private String remark;

    /**
     * 审核状态
     */
    @JSONField(name = "shzt")
    @Schema(description = "审核状态")
    private Integer shzt;

    @JSONField(name = "state")
    @Schema(description = "审核状态")
    private String state;

    /**
     * 签定状态 已签订 未签定
     */
    @JSONField(name = "qdzt")
    @Schema(description = "签定状态")
    private String qdzt;

    /**
     * 申报年度
     */
    @JSONField(name = "sbnd")
    @Schema(description = "申报年度")
    private String sbnd;

    /**
     * 责任部门代码
     */
    @JSONField(name = "sybmdm")
    @Schema(description = "责任部门代码")
    private String sybmdm;

    /**
     * 责任部门名称
     */
    @JSONField(name = "sybmmc")
    @Schema(description = "责任部门名称")
    private String sybmmc;

    /**
     * 项目负责人代码
     */
    @JSONField(name = "xmfzrdm")
    @Schema(description = "项目负责人代码")
    private String xmfzrdm;

    /**
     * 项目负责人名称
     */
    @JSONField(name = "xmfzrmc")
    @Schema(description = "项目负责人名称")
    private String xmfzrmc;

    /**
     * 资金计划预算
     */
    @JSONField(name = "zjjhys")
    @Schema(description = "资金计划预算")
    private BigDecimal zjjhys;

    /**
     * 申报日期
     */
    @JSONField(name = "sbsj")
    @Schema(description = "申报日期")
    private LocalDateTime sbsj;

//    private String cgfabh;
//
//    private String cgfamc;
//
//    private String cgMoney;

    /**
     * 中标单位
    */
    @JSONField(name = "zbdw")
    @Schema(description = "中标单位")
    private String zbdw;

    /**
     * 是否备案
     */
    @JSONField(name = "isBeiAn")
    @Schema(description = "是否备案")
    private Boolean isBeiAn;

    /**
     * 是否备案
     */
    @JSONField(name = "sfBeiAn")
    @Schema(description = "是否备案")
    private String sfBeiAn;

    /**
     * 付款状态
     */
    @JSONField(name = "fkzt")
    @Schema(description = "付款状态")
    private String FKZT;

    /**
     * 合同编号
     */
    @JSONField(name = "htbh")
    @Schema(description = "合同编号")
    private String htbh;

    /**
     * 合同金额
     */
    @JSONField(name = "htje")
    private BigDecimal htje;

    /**
     * 文件列表
     */
    @JSONField(name = "fileDownloadList")
    @Schema(description = "文件列表")
    private JSONArray fileDownloadList;

//    /**
//     * 填报人代码
//     */
//    private String tbrdm;
//
//    /**
//     * 填报人名称
//     */
//    private String tbrmc;
//
//    /**
//     * 填报年度
//     */
//    private String tbnd;
//
//    /**
//     * 填报部门代码
//     */
//    private String tbbmdm;
//
//    /**
//     * 填报部门名称
//     */
//    private String tbbmmc;
//
//    /**
//     * 送审人ID
//     */
//    private String ssrid;
//
//    /**
//     * 送审人名称
//     */
//    private String ssrmc;
//
//    /**
//     * 送审日期
//     */
//    private LocalDateTime ssrq;
//
//    /**
//     * 审核流程代码
//     */
//    private String flowCode;
//
//    /**
//     * 当前审核节点
//     */
//    private Integer currentShjd;
//
//    /**
//     * 下一审核节点
//     */
//    private Integer nextShjd;
//
//    /**
//     * 审核人ID
//     */
//    private String shrid;
//
//    /**
//     * 审核人名称
//     */
//    private String shrmc;
//
//    /**
//     * 审核日期
//     */
//    private LocalDateTime shrq;

//    /**
//     * 创建人ID
//     */
//    private String createPeopleId;
//
//    /**
//     * 创建人名称
//     */
//    private String createPeopleName;
//
//    /**
//     * 创建时间
//     */
//    private LocalDateTime createTime;
//
//    /**
//     * 修改人ID
//     */
//    private String updatePeopleId;
//
//    /**
//     * 修改人名称
//     */
//    private String updatePeopleName;
//
//    /**
//     * 修改时间
//     */
//    private LocalDateTime updateTime;
//
//    /**
//     * 删除人ID
//     */
//    private String delPeopleId;
//
//    /**
//     * 删除人名称
//     */
//    private String delPeopleName;
//
//    /**
//     * 删除时间
//     */
//    private LocalDateTime delTime;
//
//    /**
//     * 是否删除（0 未删除；1 已删除）
//     */
//    private Boolean del;
}
