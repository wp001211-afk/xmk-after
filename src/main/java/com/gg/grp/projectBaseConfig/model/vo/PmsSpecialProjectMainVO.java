package com.gg.grp.projectBaseConfig.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 专项维护VO
 *
 * @author shan
 * @date 2025-11-12
 */
@Data
@Schema(description = "专项维护返回对象")
public class PmsSpecialProjectMainVO {

    @Schema(description = "主键ID")
    private String specialProjectMainId;

    @Schema(description = "公司/机构代码")
    private String gsdm;

    @Schema(description = "会计年度")
    private String kjnd;

    @Schema(description = "专项编号")
    private String code;

    @Schema(description = "专项名称")
    private String name;

    @Schema(description = "专项类型配置列表")
    private List<PmsSpecialProjectTypeVO> pmsSpecialProjectTypeVOList;

}

