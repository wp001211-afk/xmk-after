package com.gg.grp.contract.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 合同项目关联明细
 * @TableName CONTRACT_PROJECT_GLMX
 */
@TableName(value ="CONTRACT_PROJECT_GLMX")
@Data
public class ContractProjectGlmxEntity {
    /**
     * 主键ID
     */
    @TableId(value = "ID",type = IdType.AUTO)
    private Integer id;

    /**
     * 公司代码
     */
    @TableField(value = "GSDM")
    private String gsdm;

    /**
     * 会计年度
     */
    @TableField(value = "KJND")
    private String kjnd;

    /**
     * 单据编号
     */
    @TableField(value = "DJBH")
    private String djbh;

    /**
     * 关联办事大厅合同流程
     */
    @TableField(value = "GLBSDTHTLC")
    private String glbsdthtlc;

    /**
     * 合同编号
     */
    @TableField(value = "HTBH")
    private String htbh;

    /**
     * 合同金额
     */
    @TableField(value = "HTJE")
    private BigDecimal htje;

    /**
     * 合同金额大写
     */
    @TableField(value = "HTJE_DX")
    private String htjeDx;

    /**
     * 付款方式代码
     */
    @TableField(value = "FKFSDM")
    private String fkfsdm;

    /**
     * 付款方式名称
     */
    @TableField(value = "FKFSMC")
    private String fkfsmc;

    /**
     * 合同预付款
     */
    @TableField(value = "HTYFK")
    private BigDecimal htyfk;

    /**
     * 合同预付款大写
     */
    @TableField(value = "HTYFK_DX")
    private String htyfkDx;

    /**
     * 单位开户银行
     */
    @TableField(value = "DWKHYH")
    private String dwkhyh;

    /**
     * 银行账号
     */
    @TableField(value = "YHZH")
    private String yhzh;

    /**
     * 签约负责人
     */
    @TableField(value = "YQFZR")
    private String yqfzr;

    /**
     * 签约方联系电话
     */
    @TableField(value = "QYF_TEL")
    private String qyfTel;

    /**
     * 签约单位
     */
    @TableField(value = "QYDW")
    private String qydw;

    /**
     * 第三方见证方
     */
    @TableField(value = "DSFJZF")
    private String dsfjzf;

    /**
     * 签约时间
     */
    @TableField(value = "QYSJ")
    private LocalDateTime qysj;

    /**
     * 合同说明
     */
    @TableField(value = "HTSM")
    private String htsm;

    /**
     * 质保期限
     */
    @TableField(value = "ZBQX")
    private String zbqx;

    /**
     * 质保金额
     */
    @TableField(value = "ZBJE")
    private BigDecimal zbje;

    /**
     * 质保金额大写
     */
    @TableField(value = "ZBJE_DX")
    private String zbjeDx;

    /**
     * 创建人代码
     */
    @TableField(value = "CREATE_PEOPLE_ID")
    private String createPeopleId;

    /**
     * 创建人名称
     */
    @TableField(value = "CREATE_PEOPLE_NAME")
    private String createPeopleName;

    /**
     * 创建时间
     */
    @TableField(value = "CREATE_TIME")
    private LocalDateTime createTime;

    /**
     * 修改人代码
     */
    @TableField(value = "UPDATE_PEOPLE_ID")
    private String updatePeopleId;

    /**
     * 修改人名称
     */
    @TableField(value = "UPDATE_PEOPLE_NAME")
    private String updatePeopleName;

    /**
     * 修改时间
     */
    @TableField(value = "UPDATE_TIME")
    private LocalDateTime updateTime;

    /**
     * 是否删除（0 未删除；1 已删除）
     */
    @TableField(value = "DEL")
    private Boolean del;

    /**
     * 删除人代码
     */
    @TableField(value = "DEL_PEOPLE_ID")
    private String delPeopleId;

    /**
     * 删除人名称
     */
    @TableField(value = "DEL_PEOPLE_NAME")
    private String delPeopleName;

    /**
     * 删除时间
     */
    @TableField(value = "DEL_TIME")
    private LocalDateTime delTime;

    /**
     * 是否备案
     */
    @TableField(value = "IS_BEIAN")
    private Boolean isBeiAn;

    /**
     * 付款状态
     */
    @TableField(value = "FKZT")
    private String FKZT;

    /**
     * 建设状态
     */
    @TableField(value = "JSZT")
    private Boolean jszt;
}