package com.gg.grp.budget.vo;

import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author: WangPeng
 * @createTime: 2025/12/09 20:01
 * @description:
 * @version: v1.0
 */
@Data
@Schema(description = "预算申请——资金预算明细VO")
public class YssqZjysmxVO {
    /**
     * 主键id
     */
    @JSONField(name = "uid")
    @Schema(description = "主键id")
    private Integer id;

    /**
     * 单据编号
     */
    @JSONField(name = "djbh")
    @Schema(description = "单据编号")
    private String djbh;

    /**
     * 项目编号
     */
    @JSONField(name = "xmbh")
    @Schema(description = "项目编号")
    private String xmbh;

    /**
     * 采购方案编号
     */
    @JSONField(name = "cgfabh")
    @Schema(description = "采购方案编号")
    private String cgfabh;

    /**
     * 序号
     */
    @JSONField(name = "xh")
    @Schema(description = "序号")
    private Integer xh;

    /**
     * 资金预算年度
     */
    @JSONField(name = "zjysnd")
    @Schema(description = "资金预算年度")
    private String zjysnd;

    /**
     * 财务系统项目代码
     */
    @JSONField(name = "cwxtxmdm")
    @Schema(description = "财务系统项目代码")
    private String cwxtxmdm;

    /**
     * 财务系统项目名称
     */
    @JSONField(name = "cwxtxmmc")
    @Schema(description = "财务系统项目名称")
    private String cwxtxmmc;

    /**
     * 经费类型代码
     */
    @JSONField(name = "jflxdm")
    @Schema(description = "经费类型代码")
    private String jflxdm;

    /**
     * 经费类型名称
     */
    @JSONField(name = "jflxmc")
    @Schema(description = "经费类型名称")
    private String jflxmc;

    /**
     * 金额
     */
    @JSONField(name = "money")
    @Schema(description = "金额")
    private BigDecimal money;

    /**
     * 金额大写
     */
    @JSONField(name = "jedx")
    @Schema(description = "金额大写")
    private String jedx;
}
