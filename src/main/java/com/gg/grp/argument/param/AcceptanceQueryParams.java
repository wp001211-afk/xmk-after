// NEW_FILE: C:\xmk\jsxmk-after\src\main\java\com\gg\grp\acceptance\param\AcceptanceQueryParams.java
package com.gg.grp.argument.param;

import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2025/11/29 11:08
 * @description: 验收论证查询参数
 * @version: v1.0
 */
@Data
@Schema(description = "验收论证查询参数")
public class AcceptanceQueryParams {
    @Schema(description = "页码")
    private Integer pageNum = 1;

    @Schema(description = "页面大小")
    private Integer pageSize = 10;

    @Schema(description = "搜索关键字")
    private String keyword;

    /**
     * 会议开始时间
     */
    @JSONField(name = "startTime")
    @Schema(description = "会议开始时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;

    /**
     * 会议结束时间
     */
    @JSONField(name = "endTime")
    @Schema(description = "会议结束时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;

    @Schema(description = "审核状态")
    private Integer shzt;

    @Schema(description = "项目编号")
    private String xmbh;

    @Schema(description = "部门代码")
    private String bmdm;

    @Schema(description = "补充会议纪要状态")
    private String bchyjyzt;

    @Schema(description = "会计年度")
    private String kjnd;

    private String condition;
}
