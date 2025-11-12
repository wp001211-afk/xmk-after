package com.gg.grp.projectBaseConfig.model.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.gg.grp.base.page.PageParams;
import com.gg.grp.projectBaseConfig.model.pojo.PmsProjectSwitch;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import java.util.Date;

/**
 * 项目库开关配置DTO
 * 
 * @author shan
 * @date 2025-11-11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "项目库开关配置查询对象")
public class PmsProjectSwitchDTO extends PageParams<PmsProjectSwitch>{

    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "专项名称")
    @NotBlank(message = "专项名称不能为空")
    private String specialProjectName;

    @Schema(description = "类型名称")
    @NotBlank(message = "类型名称不能为空")
    private String typeName;

    @Schema(description = "会计年度")
    private Integer kjnd;

    @Schema(description = "开始日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date startDate;

    @Schema(description = "截至日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date endDate;

    @Schema(description = "操作状态（0-关闭，1-开启）")
    private Integer operation;

    @Schema(description = "公司/机构代码")
    private String gsdm;

    @Schema(description = "删除标志（0-未删除，1-已删除）")
    private Integer del;

}
