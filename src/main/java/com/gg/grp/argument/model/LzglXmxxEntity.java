package com.gg.grp.argument.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 论证管理——项目信息Entity
 * @TableName LZGL_XMXX
 */
@TableName(value ="LZGL_XMXX")
@Data
public class LzglXmxxEntity {
    /**
     * 主键ID
     */
    @TableId(value = "ID", type = IdType.AUTO)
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
     * 目录ID
     */
    @TableField(value = "MLID")
    private String mlid;

    /**
     * 单据编号
     */
    @TableField(value = "DJBH")
    private String djbh;

    /**
     * 序号
     */
    @TableField(value = "XH")
    private Integer xh;

    /**
     * 项目编号
     */
    @TableField(value = "XMBH")
    private String xmbh;

    /**
     * 项目名称
     */
    @TableField(value = "XMMC")
    private String xmmc;

    /**
     * 项目负责人代码
     */
    @TableField(value = "XMFZRDM")
    private String xmfzrdm;

    /**
     * 项目负责人名称
     */
    @TableField(value = "XMFZRMC")
    private String xmfzrmc;

    /**
     * 项目预算
     */
    @TableField(value = "XMYS")
    private BigDecimal xmys;

    /**
     * 技术论证
     */
    @TableField(value = "JSLZ")
    private String jslz;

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
     * 是否删除
     */
    @TableField(value = "DEL")
    private boolean del;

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

    /**
     * 是否上传申报书
     */
    @TableField(value = "SFSCSBS")
    private  boolean sfscsbs;

    /**
     * 是否上传建设方案
     */
    @TableField(value = "SFSCJSFA")
    private  boolean sfscjsfa;

    /**
     * 论证结果
     */
    @TableField(value = "LZJG")
    private String lzjg;

    /**
     * 专家意见附件id
     */
    @TableField(value = "ZJYJFJID")
    private String zjyjfjid;

    /**
     * 是否提请院办公会审定通过后实施采购
     */
    @TableField(value = "IS_YBGHSD")
    private boolean isYbghsd;

    /**
     * 是否提请党委会审定通过后实施采购
     */
    @TableField(value = "IS_DWHSD")
    private boolean isdwhsd;

    /**
     * 单据类型
     */
    @TableField(value = "DJLX")
    private Integer djlx;


    /**
     * 论证方式 选择可行性论证或技术论证 同时选择为：综合论证
     */
    private String lzfs;

    /**
     * 是否进行论证 0：进行 1：不进行
     */
    @TableField(value = "IS_JXLZ")
    private String isJxlz;

}