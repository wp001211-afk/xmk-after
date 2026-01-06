package com.gg.grp.projectLife.model.vo;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.base.model.vo.AttachmentVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Schema(description = "项目确认书信息")
@Data
public class ProjectConfitmationsVO {


    @Schema(description = "确认书编号")
    private String qrsbh;


    @Schema(description = "确认书金额(元)")
    private BigDecimal qrsje;


    @Schema(description = "确认书附件")
    private List<AttachmentVO> confirationFileList;

    @Schema(description = "采购内容名称")
    @JSONField(name = "cgfamc")
    private String cgnrmc;


    @Schema(description = "采购方案编号")
    private String cgfabh;


    @Schema(description = "采购方案金额(元)")
    private BigDecimal cgfaje;

    @JSONField(name = "fileDownloadList")
    @Schema(description = "文件列表")
    private JSONArray fileDownloadList;

}
