// NEW_FILE: C:\xmk\jsxmk-after\src\main\java\com\gg\grp\acceptance\vo\AcceptanceXmxxVO.java
package com.gg.grp.argument.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.base.model.vo.AttachmentVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/11/28 10:27
 * @description: 项目验收论证项目信息VO
 * @version: v1.0
 */
@Data
@Schema(description = "验收论证项目信息返回对象")
public class AcceptanceXmxxVO {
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
     * 项目编号
     */
    @JSONField(name = "xmbh")
    @Schema(description = "项目编号")
    private String xmbh;

    /**
     * 项目名称
     */
    @JSONField(name = "xmmc")
    @Schema(description = "项目名称")
    private String xmmc;

    /**
     * 项目负责人代码
     */
    @JSONField(name = "xmfzrdm")
    @Schema(description = "项目负责人代码")
    private String xmfzrdm;

    /**
     * 项目负责人名称
     */
    @JSONField(name = "xmfzrmc")
    @Schema(description = "项目负责人名称")
    private String xmfzrmc;

    /**
     * 项目预算
     */
    @JSONField(name = "zjjhys")
    @Schema(description = "项目预算")
    private BigDecimal xmys;

    /**
     * 技术论证
     */
    @JSONField(name = "jslz")
    @Schema(description = "技术论证")
    private List<String> jslz;

    /**
     * 是否上传申报书
     */
    @JSONField(name = "sfscsbs")
    @Schema(description = "是否上传申报书")
    private  boolean sfscsbs;

    /**
     * 是否上传建设方案
     */
    @JSONField(name = "sfscjsfa")
    @Schema(description = "是否上传建设方案")
    private  boolean sfscjsfa;

    /**
     * 论证结果
     */
    @JSONField(name = "lzjg")
    @Schema(description = "论证结果")
    private String lzjg;

    /**
     * 专家意见附件id
     */
    @JSONField(name = "zjyjfjid")
    @Schema(description = "专家意见附件id")
    private String zjyjfjid;

    /**
     * 是否提请院办公会审定通过后实施采购
     */
    @JSONField(name = "isYbghsd")
    @Schema(description = "是否提请院办公会审定通过后实施采购")
    private boolean isYbghsd;

    /**
     * 是否提请党委会审定通过后实施采购
     */
    @JSONField(name = "isDwhsd")
    @Schema(description = "是否提请党委会审定通过后实施采购")
    private boolean isdwhsd;

    /**
     * 附件
     */
    @JSONField(name = "fileList")
    @Schema(description = "附件")
    private List<AttachmentVO> files;

    /**
     * 校办公会附件
     */
    @JSONField(name = "xbghFiles")
    @Schema(description = "校办公会附件")
    private List<AttachmentVO> xbghFiles;

    /**
     * 党委会附件
     */
    @JSONField(name = "dwhFiles")
    @Schema(description = "党委会附件")
    private List<AttachmentVO> dwhFiles;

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
//    @JSONField(name = "updateTime")
//    @Schema(description = "修改时间")
//    private LocalDateTime updateTime;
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
//     * 删除时间
//     */
//    @JSONField(name = "delTime")
//    @Schema(description = "删除时间")
//    private LocalDateTime delTime;

    /**
     * 合同编号
     */
    @JSONField(name = "htbh")
    @Schema(description = "合同编号")
    private String htbh;

    /**
     * 采购方案编号
     */
    @JSONField(name = "cgfabh")
    @Schema(description = "采购方案编号")
    private String cgfabh;

    /**
     * 采购方案名称
     */
    @JSONField(name = "cgfamc")
    @Schema(description = "采购方案名称")
    private String cgfamc;

    /**
     * 采购方式
     */
    @JSONField(name = "cglxmc")
    @Schema(description = "采购方式")
    private String cgfs;


    @JSONField(name = "cglxdm")
    @Schema(description = "采购方式代码")
    private String cgfsdm;
    /**
     * 合同金额
     */
    @JSONField(name = "htje")
    @Schema(description = "合同金额")
    private BigDecimal htje;
}
