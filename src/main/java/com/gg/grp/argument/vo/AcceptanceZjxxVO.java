// NEW_FILE: C:\xmk\jsxmk-after\src\main\java\com\gg\grp\acceptance\vo\AcceptanceZjxxVO.java
package com.gg.grp.argument.vo;

import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2025/11/28 10:27
 * @description: 项目验收论证专家信息VO
 * @version: v1.0
 */
@Data
@Schema(description = "验收论证专家信息返回对象")
public class AcceptanceZjxxVO {
    /**
     * 主键ID
     */
    @JSONField(name = "uid")
    @Schema(description = "主键ID")
    private Long id;

//    /**
//     * 公司代码
//     */
//    @JSONField(name = "gsdm")
//    @Schema(description = "公司代码")
//    private String gsdm;
//
//    /**
//     * 会计年度
//     */
//    @JSONField(name = "kjnd")
//    @Schema(description = "会计年度")
//    private String kjnd;

    /**
     * 目录ID
     */
    @JSONField(name = "mlid")
    @Schema(description = "目录ID")
    private String mlid;

    /**
     * 单据编号
     */
    @JSONField(name = "djbh")
    @Schema(description = "单据编号")
    private String djbh;

    /**
     * 序号
     */
    @JSONField(name = "xh")
    @Schema(description = "序号")
    private Integer xh;

    /**
     * 专家账号
     */
    @JSONField(name = "zjZh")
    @Schema(description = "专家账号")
    private String zjZh;
    /**
     * 专家姓名
     */
    @JSONField(name = "zjName")
    @Schema(description = "专家姓名")
    private String zjxm;

    /**
     * 专家部门/单位代码
     */
    @JSONField(name = "unitDm")
    @Schema(description = "专家部门/单位代码")
    private String zjbmdm;

    /**
     * 专家部门/单位名称
     */
    @JSONField(name = "unit")
    @Schema(description = "专家部门/单位名称")
    private String zjbmmc;

    /**
     * 专家职务
     */
    @JSONField(name = "zw")
    @Schema(description = "专家职务")
    private String zjzw;

    /**
     * 专家手机号
     */
    @JSONField(name = "tel")
    @Schema(description = "专家手机号")
    private String zjPhone;

    /**
     * 专家类型代码
     */
    @JSONField(name = "zjlxdm")
    @Schema(description = "专家类型代码")
    private String zjlxdm;

    /**
     * 专家类型
     */
    @JSONField(name = "zjlx")
    @Schema(description = "专家类型")
    private String zjlxmc;

//    /**
//     * 创建人ID
//     */
//    @JSONField(name = "createPeopleId")
//    @Schema(description = "创建人ID")
//    private String createPeopleId;
//
//    /**
//     * 创建人名称
//     */
//    @JSONField(name = "createPeopleName")
//    @Schema(description = "创建人名称")
//    private String createPeopleName;
//
//    /**
//     * 创建时间
//     */
//    @JSONField(name = "createTime")
//    @Schema(description = "创建时间")
//    private LocalDateTime createTime;
//
//    /**
//     * 修改人ID
//     */
//    @JSONField(name = "updatePeopleId")
//    @Schema(description = "修改人ID")
//    private String updatePeopleId;
//
//    /**
//     * 修改人名称
//     */
//    @JSONField(name = "updatePeopleName")
//    @Schema(description = "修改人名称")
//    private String updatePeopleName;
//
//    /**
//     * 修改时间
//     */
//    @JSONField(name = "updatePeopleTime")
//    @Schema(description = "修改时间")
//    private LocalDateTime updatePeopleTime;
//
//    /**
//     * 是否删除
//     */
//    @JSONField(name = "del")
//    @Schema(description = "是否删除")
//    private boolean del;
//
//    /**
//     * 删除人ID
//     */
//    @JSONField(name = "delPeopleId")
//    @Schema(description = "删除人ID")
//    private String delPeopleId;
//
//    /**
//     * 删除人名称
//     */
//    @JSONField(name = "delPeopleName")
//    @Schema(description = "删除人名称")
//    private String delPeopleName;
//
//    /**
//     * 删除人时间
//     */
//    @JSONField(name = "delTime")
//    @Schema(description = "删除人时间")
//    private LocalDateTime delTime;
}
