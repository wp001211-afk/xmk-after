package com.gg.grp.projectBaseConfig.model.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * 项目库开关配置VO
 *
 * @author shan
 * @date 2025-11-11
 */
@Data
@Schema(description = "项目库开关配置返回对象")
public class PmsProjectSwitchVO {

    @Schema(description = "主键ID")
    private Long projectSwitchId;

    @Schema(description = "专项名称")
    private String specialProjectName;

    @Schema(description = "类型名称")
    private String typeName;

    @Schema(description = "会计年度")
    private String kjnd;

    @Schema(description = "开始日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date startDate;

    @Schema(description = "截至日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date endDate;

    @Schema(description = "操作状态（开启/关闭）")
    private String operation;

    @Schema(description = "计划外项目申报（开启/关闭）")
    private String planOutsideApply;

    @Schema(description = "公司/机构代码")
    private String gsdm;

    @Schema(description = "备注")
    private String remark;

}
