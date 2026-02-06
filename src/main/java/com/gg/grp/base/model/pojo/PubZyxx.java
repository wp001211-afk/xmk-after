package com.gg.grp.base.model.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.Value;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

/**
 * 职员信息Model
 *
 * @author rmx
 *
 */
@TableName("PUBZYXX")
@Data
public class PubZyxx {

    /**
     * 职员代码
     */
    @TableField(value = "ZYDM")
    @JsonProperty("zydm")
    @NotBlank(message = "职员代码不能为空")
    private String employeeCode;
    /**
     * 职员姓名
     */
    @TableField(value = "ZYXM")
    @JsonProperty("zyxm")
    private String employeeName;
    /**
     *
     */
    @TableField(value = "GSDM")
    private String gsdm;
    /**
     *
     */
    @TableField(value = "KJND")
    private String kjnd;
    /**
     *
     */
    @TableField(value = "ZJM")
    private String zjm;
    /**
     *
     */
    @TableField(value = "XB")
    private String xb;
    /**
     *
     */
    @TableField(value = "BMDM")
    @NotBlank(message = "部门不能为空")
    private String bmdm;
    /**
     *
     */
    @TableField(value = "ZYLB")
    private String zylb;
    /**
     *
     */
    @TableField(value = "SFZH")
    private String sfzh;
    /**
     *
     */
    @TableField(value = "ZW")
    private String zw;
    /**
     *
     */
    @TableField(value = "TEL")
    @Pattern(regexp = "^$|^1[3-9]\\d{9}$", message = "电话号码格式不正确")
    private String tel;
    /**
     *
     */
    @TableField(value = "EMAIL")
    private String email;
    /**
     *
     */
    @TableField(value = "JTZZ")
    private String jtzz;
    /**
     *
     */
    @TableField(value = "CSNY")
    private String csny;
    /**
     *
     */
    @TableField(value = "WHCD")
    private String whcd;
    /**
     *
     */
    @TableField(value = "DZRQ")
    private String dzrq;
    /**
     *
     */
    @TableField(value = "LZRQ")
    private String lzrq;
    /**
     *
     */
    @TableField(value = "SYZT")
    private String syzt;
    /**
     *
     */
    @TableField(value = "GLZT")
    private String GLzt;
    /**
     * 职员照片 - BLOB字段，查询时排除
     */
    @TableField(value = "ZYZP", select = false)
    private String zyzp;
    /**
     *
     */
    @TableField(value = "SCGZZN")
    private int scgzzn;
    /**
     *
     */
    @TableField(value = "JLR_ID")
    private int JLR_ID;
    /**
     *
     */
    @TableField(value = "JL_RQ")
    private String JL_RQ;
    /**
     *
     */
    @TableField(value = "XGR_ID")
    private int XGR_ID;
    /**
     *
     */
    @TableField(value = "XG_RQ")
    private String XG_RQ;
    /**
     *
     */
    @TableField(value = "SJLY")
    private String Sjly;
    /**
     *
     */
    @TableField(value = "BZ")
    private String bz;
    /**
     *
     */
    @JSONField(serialize = false, deserialize = false)
    @TableField(value = "PASSWORD")
    @NotBlank(message = "密码不能为空")
    @Size(min = 8, message = "密码长度不能少于8位")
    private String password;
    /**
     *
     */
    @TableField(value = "DFYH")
    private String DFYH;
    /**
     *
     */
    @TableField(value = "GRZH")
    private String GRZH;
    /**
     *
     */
    @TableField(value = "GWKYH")
    private String GWKYH;
    /**
     *
     */
    @TableField(value = "GWKZH")
    private String GWKZH;
    /**
     *
     */
    @TableField(value = "WBDM")
    private String WBDM;
    /**
     * 职员照片1 - BLOB字段，查询时排除
     */
    @TableField(value = "ZYZP1", select = false)
    private String zyzp1;
    /**
     *
     */
    @TableField(value = "APPSW")
    private String appsw;
    /**
     *是否有填写权限
     */
    @TableField(value = "ZJ")
    private String zj;

    /**
     * 部门负责人代码
     */
    @TableField(exist = false)
    private String bmfzrdm;

    /**
     * 部门负责人姓名
     */
    @TableField(exist = false)
    private String bmfzrmc;

    /**
     * 部门负责人电话
     */
    @TableField(exist = false)
    private String bmfzrTel;
    /**
     * 部门名称
     */
    @TableField(exist = false)
    private String bmmc;

    /**
     * 职员工号
     */
    @TableField(value = "ZYGH")
    private String zygh;

    /**
     * 职员在岗状态码
     */
    @TableField(value = "ZGZTM")
    private String zgztm;

    /**
     * 职员信息
     */
    private String zyxx;
}
