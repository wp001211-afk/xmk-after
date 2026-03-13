package com.gg.grp.check.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author: WangPeng
 * @createTime: 2026/03/06 11:05
 * @description:
 * @version: v1.0
 */
/**
 * 知会信息记录表
 */
@Schema(description="知会信息记录表")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "JSXMK.CIRCULATION")
public class CirculationEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "ID", type = IdType.AUTO)
    @Schema(description="主键ID")
    private Long id;

    /**
     * 公司代码
     */
    @TableField(value = "GSDM")
    @Schema(description="公司代码")
    private String gsdm;

    /**
     * 会计年度
     */
    @TableField(value = "KJND")
    @Schema(description="会计年度")
    private String kjnd;

    /**
     * 单据编号
     */
    @TableField(value = "DJBH")
    @Schema(description="单据编号")
    private String djbh;

    /**
     * 单据类型
     */
    @TableField(value = "DJLX")
    @Schema(description="单据类型")
    private String djlx;

    /**
     * 发起人ID
     */
    @TableField(value = "FQRID")
    @Schema(description="发起人ID")
    private String fqrid;

    /**
     * 发起时间
     */
    @TableField(value = "FQSJ")
    @Schema(description="发起时间")
    private LocalDateTime fqsj;

    /**
     * 发起附言
     */
    @TableField(value = "FQFY")
    @Schema(description="发起附言")
    private String fqfy;
}