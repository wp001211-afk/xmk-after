package com.gg.grp.expert.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/11/11 10:10
 * @description: 专家——个人基础信息VO类
 * @version: v1.0
 */
@Data
@Schema(description = "专家——个人基础信息返回VO类")
public class ZjGrxxVO {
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
//    private String gsdm;
//
//    /**
//     * 会计年度
//     */
//    @JSONField(name = "kjnd")
//    private String kjnd;

    /**
     * 专家姓名
     */
    @JSONField(name = "zjName")
    @Schema(description = "专家姓名")
    private String zjName;

    /**
     * 专家账号
     */
    @JSONField(name = "zjZh")
    @Schema(description = "专家账号")
    private String zjZh;

    /**
     * 专家类型
     */
    @JSONField(name = "zjlx")
    @Schema(description = "专家类型")
    private String zjlx;

    /**
     * 职称
     */
    @JSONField(name = "zc")
    @Schema(description = "职称")
    private String zc;

    /**
     * 手机号
     */
    @JSONField(name = "tel")
    @Schema(description = "手机号")
    private String tel;

    /**
     * 邮箱
     */
    @JSONField(name = "email")
    @Schema(description = "邮箱")
    private String email;

    /**
     * 职务
     */
    @JSONField(name = "zw")
    @Schema(description = "职务")
    private String zw;

    /**
     * 单位
     */
    @JSONField(name = "unit")
    @Schema(description = "单位")
    private String unit;

    /**
     * 身份证号
     */
    @JSONField(name = "sfzh")
    @Schema(description = "身份证号")
    private String sfzh;

    @JSONField(name = "zjgs")
    private List<String> zjgs;
//    /**
//     * 是否删除
//     */
//    @JSONField(name = "del")
//    private String del;
//
//    /**
//     * 创建人
//     */
//    @JSONField(name = "creatorPersonal")
//    private String creatorPersonal;
//
//    /**
//     * 修改人
//     */
//    @JSONField(name = "updatePersonal")
//    private String updatePersonal;
//
//    /**
//     * 创建时间
//     */
//    @JSONField(name = "creatorTime")
//    private LocalDateTime creatorTime;
//
//    /**
//     * 修改时间
//     */
//    @JSONField(name = "updateTime")
//    private LocalDateTime updateTime;
//
//    /**
//     * 删除人
//     */
//    @JSONField(name = "delPersonal")
//    private String delPersonal;
//
//    /**
//     * 删除时间
//     */
//    @JSONField(name = "delTime")
//    private LocalDateTime delTime;
//
//    /**
//     * 性别
//     */
//    @JSONField(name = "sex")
//    private String sex;
//
//    /**
//     * 部门
//     */
//    @JSONField(name = "dept")
//    private String dept;
//
//    /**
//     * 备注
//     */
//    @JSONField(name = "remark")
//    private String remark;
//
//    /**
//     * 专业
//     */
//    @JSONField(name = "major")
//    private String major;
//
//    /**
//     * 是否校外专家
//     */
//    @JSONField(name = "isOutSchool")
//    private String isOutSchool;
}
