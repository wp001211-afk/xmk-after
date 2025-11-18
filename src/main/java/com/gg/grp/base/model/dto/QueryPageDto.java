package com.gg.grp.base.model.dto;

import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.base.common.tool.FieldValidator;
import lombok.Data;

/**
 * @author: WangPeng
 * @createTime: 2025/11/14 16:24
 * @description:
 * @version: v1.0
 */
@Data
public class QueryPageDto {
    @JSONField(name = "pageSize")
    private Integer pageSize;

    @JSONField(name = "pageNum")
    private Integer pageNum;

    @JSONField(name = "gsdm")
    private String gsdm; // 公司代码，后台传递

    @JSONField(name = "kjnd")
    private String kjnd; // 会计年度

    /**
     * 分页参数校验
     */
    public void validatePage() {
        FieldValidator.requireNonNull(this.getPageNum(), "页码");
        FieldValidator.requireNonNull(this.getPageSize(), "每页大小");
    }
}
