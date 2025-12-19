package com.gg.grp.contract.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 合同备案——确认书信息
 * @TableName CONTRACT_RECORD_QRSXX
 */
@Data
public class ContractRecordQrsxxDTO {
    /**
     * 主键ID
     */
    private Integer id;

    /**
     * 公司代码
     */
    private String gsdm;

    /**
     * 会计年度
     */
    private String kjnd;

    /**
     * 单据换号
     */
    private String djbh;

    /**
     * 序号
     */
    private Integer xh;

    /**
     * 确认书编号
     */
    private String qrsbh;

    /**
     * 确认书金额
     */
    private BigDecimal qrsje;

    /**
     * 确认书金额大写
     */
    private String qrsjeJedx;

    /**
     * 资金项目名称
     */
    private String zjxmmc;

    /**
     * 备案支付金额
     */
    private BigDecimal bazfje;

    /**
     * 备案支付金额大写
     */
    private String bazfjeJedx;

    /**
     * 创建人ID
     */
    private String createPeopleId;

    /**
     * 创建人名称
     */
    private String createPeopleName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人ID
     */
    private String updatePeopleId;

    /**
     * 修改人名称
     */
    private String updatePeopleName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 是否删除（0未删除 1已删除）
     */
    private String del;

    /**
     * 删除人ID
     */
    private String delPeopleId;

    /**
     * 删除人名称
     */
    private String delPeopleName;

    /**
     * 删除时间
     */
    private LocalDateTime delTime;
}