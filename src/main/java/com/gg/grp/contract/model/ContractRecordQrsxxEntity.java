package com.gg.grp.contract.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;
import org.hibernate.validator.constraints.ru.INN;

/**
 * 合同备案——确认书信息
 * @TableName CONTRACT_RECORD_QRSXX
 */
@TableName(value ="CONTRACT_RECORD_QRSXX")
@Data
public class ContractRecordQrsxxEntity {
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
     * 单据换号
     */
    @TableField(value = "DJBH")
    private String djbh;

    /**
     * 序号
     */
    @TableField(value = "XH")
    private Integer xh;

    /**
     * 确认书编号
     */
    @TableField(value = "QRSBH")
    private String qrsbh;

    /**
     * 确认书金额
     */
    @TableField(value = "QRSJE")
    private BigDecimal qrsje;

    /**
     * 确认书金额大写
     */
    @TableField(value = "QRSJE_JEDX")
    private String qrsjeJedx;

    /**
     * 资金项目名称
     */
    @TableField(value = "ZJXMMC")
    private String zjxmmc;

    /**
     * 备案支付金额
     */
    @TableField(value = "BAZFJE")
    private BigDecimal bazfje;

    /**
     * 备案支付金额大写
     */
    @TableField(value = "BAZFJE_JEDX")
    private String bazfjeJedx;

    /**
     * 创建人ID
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
     * 修改人ID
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
     * 是否删除（0未删除 1已删除）
     */
    @TableField(value = "DEL")
    private String del;

    /**
     * 删除人ID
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
}