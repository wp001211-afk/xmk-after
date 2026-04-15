package com.gg.grp.argument.vo;

import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2026/04/13 15:41
 * @description:
 * @version: v1.0
 */

/**
 * 论证管理-项目-专家意见表
 */
@Schema(description="论证管理-项目-专家意见表")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LzglXmZjyjVO implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @JSONField(name ="uid")
    @Schema(description="主键ID")
    private Long id;

    /**
     * 单据编号
     */
    @JSONField(name ="djbh")
    @Schema(description="单据编号")
    private String djbh;

    /**
     * 项目编号
     */
    @JSONField(name ="xmbh")
    @Schema(description="项目编号")
    private String xmbh;

    /**
     * 项目名称
     */
    @JSONField(name ="xmmc")
    @Schema(description="项目名称")
    private String xmmc;

    /**
     * 序号
     */
    @JSONField(name ="xh")
    @Schema(description="序号")
    private Long xh;

    /**
     * 专家代码
     */
    @JSONField(name ="zjdm")
    @Schema(description="专家代码")
    private String zjdm;

    /**
     * 专家姓名
     */
    @JSONField(name ="zjxm")
    @Schema(description="专家姓名")
    private String zjxm;

    /**
     * 专家意见
     */
    @JSONField(name ="zjyj")
    @Schema(description="专家意见")
    private String zjyj;

    /**
     * 单据类型
     */
    @JSONField(name ="djlx")
    @Schema(description="单据类型")
    private Long djlx;

    /**
     * 论证方式
     */
    @JSONField(name ="lzfs")
    @Schema(description="论证方式")
    private String lzfs;

}