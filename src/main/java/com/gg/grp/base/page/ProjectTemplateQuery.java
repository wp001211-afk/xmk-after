package com.gg.grp.base.page;

import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class ProjectTemplateQuery  {
    /**
     * 主键id
     */
    @JSONField(name = "uid")
    private Long id;
    /**
     * 项目名称（模糊查询）
     */
    private String projectName;
    
    /**
     * 所属领域
     */
    private String projectDomain;

    /**
     * 会计年度
     */
    private String kjnd;

    /**
     * 页数
     */
    @Schema(description = "页数")
    private Integer pageNum;

    /**
     * 页总行数（每页大小）
     */
    @Schema(description = "每页显示条数，默认 20", example = "20")
    private Integer pageSize;
}