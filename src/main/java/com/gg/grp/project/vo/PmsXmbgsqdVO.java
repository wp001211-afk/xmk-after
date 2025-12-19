package com.gg.grp.project.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.base.common.deserializer.BillCheckStatusJsonDeserializer;
import com.gg.grp.base.common.serializer.BillCheckStatusObjectSerializer;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 项目变更申请单 VO
 */
@Data
@Schema(description = "项目变更申请单VO")
public class PmsXmbgsqdVO {
    /**
     * 主键ID
     */
    @Schema(description = "主键ID")
    private Long id;
    
    /**
     * 公司代码
     */
    @Schema(description = "公司代码")
    private String gsdm;
    
    /**
     * 会计年度
     */
    @Schema(description = "会计年度")
    private String kjnd;
    
    /**
     * 单据编号
     */
    @Schema(description = "单据编号")
    private String djbh;
    
    /**
     * 项目编号
     */
    @Schema(description = "项目编号")
    private String xmbh;
    
    /**
     * 项目名称
     */
    @Schema(description = "项目名称")
    private String xmmc;

    /**
     * 专项类型代码
     */
    @Schema(description = "专项类型代码")
    private String zxlxdm;

    /**
     * 专项类型名称
     */
    @Schema(description = "专项类型名称")
    private String zxlxmc;

    /**
     * 所属年份
     */
    @Schema(description = "所属年份")
    @JSONField(name = "sbnd")
    private String ssnd;
    
    /**
     * 申请人代码
     */
    @Schema(description = "申请人代码")
    private String sqrdm;
    
    /**
     * 申请人名称
     */
    @Schema(description = "申请人名称")
    private String sqrmc;
    
    /**
     * 申请日期
     */
    @Schema(description = "申请日期")
    private LocalDateTime sqrq;
    
    /**
     * 变更选项-负责人(0否1是)
     */
    @Schema(description = "变更选项-负责人(0否1是)")
    private Boolean bgxxFzr;
    
    /**
     * 变更选项-资金预算(0否1是)
     */
    @Schema(description = "变更选项-资金预算(0否1是)")
    private Boolean bgxxZjys;
    
    /**
     * 变更选项-申报书(0否1是)
     */
    @Schema(description = "变更选项-申报书(0否1是)")
    private Boolean bgxxSbs;
    
    /**
     * 变更选项-建设方案(0否1是)
     */
    @Schema(description = "变更选项-建设方案(0否1是)")
    private Boolean bgxxJsfa;
    
    /**
     * 变更选项-建设小组成员(0否1是)
     */
    @Schema(description = "变更选项-建设小组成员(0否1是)")
    private Boolean bgxxJsxzcy;
    
    /**
     * 变更事由
     */
    @Schema(description = "变更事由")
    private String bgsy;
    
    /**
     * 原项目负责人代码
     */
    @Schema(description = "原项目负责人代码")
    @JSONField(name = "xmfzrdm")
    private String yXmfzrdm;
    
    /**
     * 原项目负责人名称
     */
    @Schema(description = "原项目负责人名称")
    @JSONField(name = "xmfzrmc")
    private String yXmfzrmc;
    
    /**
     * 现项目负责人代码
     */
    @Schema(description = "现项目负责人代码")
    private String xXmfzrdm;
    
    /**
     * 现项目负责人名称
     */
    @Schema(description = "现项目负责人名称")
    private String xXmfzrmc;
    
    /**
     * 原项目预算
     */
    @Schema(description = "原项目预算")
    @JSONField(name = "zjjhys")
    private BigDecimal yXmys;
    
    /**
     * 现项目预算
     */
    @Schema(description = "现项目预算")
    private BigDecimal xXmys;
    
    /**
     * 备注
     */
    @Schema(description = "备注")
    private String remark;
    
    /**
     * 送审人ID
     */
    @Schema(description = "送审人ID")
    private String ssrid;
    
    /**
     * 送审人名称
     */
    @Schema(description = "送审人名称")
    private String ssrmc;
    
    /**
     * 送审日期
     */
    @Schema(description = "送审日期")
    private LocalDateTime ssrq;
    
    /**
     * 流程代码
     */
    @Schema(description = "流程代码")
    private String flowCode;
    
    /**
     * 当前审核节点
     */
    @Schema(description = "当前审核节点")
    private Integer currentShjd;
    
    /**
     * 下一审核节点
     */
    @Schema(description = "下一审核节点")
    private Integer nextShjd;
    
    /**
     * 审核人ID
     */
    @Schema(description = "审核人ID")
    private String shrid;
    
    /**
     * 审核人名称
     */
    @Schema(description = "审核人名称")
    private String shrmc;
    
    /**
     * 审核日期
     */
    @Schema(description = "审核日期")
    private LocalDateTime shrq;
    
    /**
     * 审核状态（1已保存，2已提交，3审核中，4已终审，5已退回）
     */
    @Schema(description = "审核状态（1已保存，2已提交，3审核中，4已终审，5已退回）")
    private Integer shzt;

    /**
     * 状态（字符串形式）
     */
    @Schema(description = "单据状态")
    @JSONField(name = "state",serializeUsing = BillCheckStatusObjectSerializer.class, deserializeUsing = BillCheckStatusJsonDeserializer.class)
    private String state;
    
    /**
     * 创建人ID
     */
    @Schema(description = "创建人ID")
    private String createPeopleId;
    
    /**
     * 创建人名称
     */
    @Schema(description = "创建人名称")
    private String createPeopleName;
    
    /**
     * 创建时间
     */
    @Schema(description = "创建时间")
    private LocalDateTime createTime;
    
    /**
     * 修改人ID
     */
    @Schema(description = "修改人ID")
    private String updatePeopleId;
    
    /**
     * 修改人名称
     */
    @Schema(description = "修改人名称")
    private String updatePeopleName;
    
    /**
     * 修改时间
     */
    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    /**
     * 使用部门代码
     */
    @Schema(description = "使用部门代码")
    @JSONField(name = "sbbmdm")
    private String sybmdm;

    /**
     * 使用部门名称
     */
    @Schema(description = "使用部门名称")
    @JSONField(name = "sbbmmc")
    private String sybmmc;

    /**
     * 申报时间
     */
    @Schema(description = "申报时间")
    private LocalDateTime sbsj;

    /**
     * 项目状态
     */
    @Schema(description = "项目状态（1已保存，2已提交，3审核中，4已终审，5已退回）")
    @JSONField(name = "xmState",serializeUsing = BillCheckStatusObjectSerializer.class, deserializeUsing = BillCheckStatusJsonDeserializer.class)
    private String xmState;

    /**
     * 项目状态
     */
    @Schema(description = "项目状态（1已保存，2已提交，3审核中，4已终审，5已退回）")
    private String xmzt;
}
