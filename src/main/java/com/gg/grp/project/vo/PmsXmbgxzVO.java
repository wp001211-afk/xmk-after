package com.gg.grp.project.vo;

import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 项目变更小组 VO
 */
@Data
@Schema(description = "项目变更小组 VO")
public class PmsXmbgxzVO {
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
     * 序号
     */
    @Schema(description = "序号")
    private Long xh;
    
    /**
     * 部门代码
     */
    @Schema(description = "部门代码")
    private String bmdm;
    
    /**
     * 部门名称
     */
    @Schema(description = "部门名称")
    private String bmmc;
    
    /**
     * 小组成员代码
     */
    @Schema(description = "小组成员代码")
    @JSONField(name = "xzyxdm")
    private String groupMemberId;
    
    /**
     * 小组成员名称
     */
    @Schema(description = "小组成员名称")
    @JSONField(name = "xzyxmc")
    private String groupMemberName;
    
    /**
     * 分工
     */
    @Schema(description = "分工")
    private String fg;
    
    /**
     * 备注
     */
    @Schema(description = "备注")
    private String remark;
    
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
}
