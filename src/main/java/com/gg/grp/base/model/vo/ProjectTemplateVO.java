// 2. VO类 ProjectTemplateVO.java
package com.gg.grp.base.model.vo;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.Date;

@Data
@Schema(description = "项目模板视图对象")
public class ProjectTemplateVO {
    /**
     * 主键ID
     */
    @JSONField(name = "uid")
    @Schema(description = "主键ID")
    private Long id;
    
    /**
     * 项目名称
     */
    @Schema(description = "项目名称")
    private String projectName;
    
    /**
     * 所属领域
     */
    @Schema(description = "所属领域")
    private String projectDomain;
    
    /**
     * 申报书模板信息
     */
    @Schema(description = "申报书模板信息")
    @JSONField(name = "sbsTem")
    private TemplateFileVO applicationTemplate = new TemplateFileVO();
    
    /**
     * 采购方案模板信息
     */
    @Schema(description = "采购方案模板信息")
    @JSONField(name = "cgfaTem")
    private TemplateFileVO purchaseTemplate = new TemplateFileVO();
    
    /**
     * 建设方案模板信息
     */
    @Schema(description = "建设方案模板信息")
    @JSONField(name = "jsfaTem")
    private TemplateFileVO constructionTemplate = new TemplateFileVO();
    
}
