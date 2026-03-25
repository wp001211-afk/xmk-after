package com.gg.grp.contract.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.base.model.vo.AttachmentVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/14 14:45
 * @description:
 * @version: v1.0
 */
@Data
public class ContractProjectGlmxVO {
    /**
     * 主键ID
     */
    @JSONField(name = "uid")
    @Schema(description = "主键ID")
    private Integer id;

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
     * 单据编号
     */
    @JSONField(name = "djbh")
    @Schema(description = "单据编号")
    private String djbh;

    /**
     * 关联办事大厅合同流程
     */
    @JSONField(name = "glbsdthtlc")
    @Schema(description = "关联办事大厅合同流程")
    private String glbsdthtlc;

    /**
     * 合同编号
     */
    @JSONField(name = "htbh")
    @Schema(description = "合同编号")
    private String htbh;

    /**
     * 合同金额
     */
    @JSONField(name = "htje")
    @Schema(description = "合同金额")
    private BigDecimal htje;

    /**
     * 合同金额大写
     */
    @JSONField(name = "htjeDx")
    @Schema(description = "合同金额大写")
    private String htjeDx;

    /**
     * 付款方式代码
     */
    @JSONField(name = "fkfsdm")
    @Schema(description = "付款方式代码")
    private String fkfsdm;

    /**
     * 付款方式名称
     */
    @JSONField(name = "fkfsmc")
    @Schema(description = "付款方式名称")
    private String fkfsmc;

    /**
     * 合同预付款
     */
    @JSONField(name = "htyfk")
    @Schema(description = "合同预付款")
    private BigDecimal htyfk;

    /**
     * 合同预付款大写
     */
    @JSONField(name = "htyfkDx")
    @Schema(description = "合同预付款大写")
    private String htyfkDx;

    /**
     * 单位开户银行
     */
    @JSONField(name = "dwkhyh")
    @Schema(description = "单位开户银行")
    private String dwkhyh;

    /**
     * 银行账号
     */
    @JSONField(name = "yhzh")
    @Schema(description = "银行账号")
    private String yhzh;

    /**
     * 签约负责人
     */
    @JSONField(name = "yqfzr")
    @Schema(description = "签约负责人")
    private String yqfzr;

    /**
     * 签约方联系电话
     */
    @JSONField(name = "qyfTel")
    @Schema(description = "签约方联系电话")
    private String qyfTel;

    /**
     * 签约单位
     */
    @JSONField(name = "qydw")
    @Schema(description = "签约单位")
    private String qydw;

    /**
     * 第三方见证方
     */
    @JSONField(name = "dsfjzf")
    @Schema(description = "第三方见证方")
    private String dsfjzf;

    /**
     * 签约时间
     */
    @JSONField(name = "qysj")
    @Schema(description = "签约时间")
    private LocalDateTime qysj;

    /**
     * 合同说明
     */
    @JSONField(name = "htsm")
    @Schema(description = "合同说明")
    private String htsm;

    /**
     * 质保期限
     */
    @JSONField(name = "zbqx")
    @Schema(description = "质保期限")
    private String zbqx;

    /**
     * 质保金额
     */
    @JSONField(name = "zbje")
    @Schema(description = "质保金额")
    private BigDecimal zbje;

    /**
     * 质保金额大写
     */
    @JSONField(name = "zbjeDx")
    @Schema(description = "质保金额大写")
    private String zbjeDx;

    /**
     * 建设状态
     */
    private Boolean jszt;

    /**
     * 附件列表
     */
    private List<AttachmentVO> fileList;

//    /**
//     * 创建人代码
//     */
//    private String createPeopleId;
//
//    /**
//     * 创建人名称
//     */
//    private String createPeopleName;
//
//    /**
//     * 创建时间
//     */
//    private LocalDateTime createTime;
//
//    /**
//     * 修改人代码
//     */
//    private String updatePeopleId;
//
//    /**
//     * 修改人名称
//     */
//    private String updatePeopleName;
//
//    /**
//     * 修改时间
//     */
//    private LocalDateTime updateTime;
//
//    /**
//     * 是否删除（0 未删除；1 已删除）
//     */
//    private Boolean del;
//
//    /**
//     * 删除人代码
//     */
//    private String delPeopleId;
//
//    /**
//     * 删除人名称
//     */
//    private String delPeopleName;
//
//    /**
//     * 删除时间
//     */
//    private LocalDateTime delTime;
}
