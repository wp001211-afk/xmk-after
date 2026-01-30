// NEW_FILE: C:\xmk\jsxmk-after\src\main\java\com\gg\grp\acceptance\dto\AcceptanceZjxxDTO.java
package com.gg.grp.argument.dto;

import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2025/11/28 10:26
 * @description: 项目验收论证专家信息DTO
 * @version: v1.0
 */
@Data
public class AcceptanceZjxxDTO {
    /**
     * 主键ID
     */
    private Long id;

    /**
     * 公司代码
     */
    private String gsdm;

    /**
     * 会计年度
     */
    private String kjnd;

    /**
     * 单据目录ID
     */
    private String mlid;

    /**
     * 单据编号
     */
    private String djbh;

    /**
     * 专家编号
     */
    private String zjid;

    /**
     * 专家姓名
     */
    private String zjxm;

    /**
     * 专家电话
     */
    private String zjdh;

    /**
     * 专家身份证号
     */
    private String zjsfzh;

    /**
     * 专家专业
     */
    private String zjzy;

    /**
     * 专家单位
     */
    private String zjdw;

    /**
     * 专家职务
     */
    private String zjzw;

    /**
     * 专家职称
     */
    private String zjzc;

    /**
     * 专家类别
     */
    private String zjlb;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 创建人ID
     */
    private String createPeopleId;

    /**
     * 创建人姓名
     */
    private String createPeopleName;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    /**
     * 更新人ID
     */
    private String updatePeopleId;

    /**
     * 更新人姓名
     */
    private String updatePeopleName;

    /**
     * 是否删除
     */
    private Boolean del;

    /**
     * 删除时间
     */
    private LocalDateTime delTime;

    /**
     * 删除人ID
     */
    private String delPeopleId;

    /**
     * 删除人姓名
     */
    private String delPeopleName;

    /**
     * 专家账号
     */
    private String zjzh;
    /**
     * 专家部门/单位代码
     */
    private String zjbmdm;

    /**
     * 专家部门/单位名称
     */
    private String zjbmmc;


    /**
     * 专家手机号
     */
    private String zjPhone;

    /**
     * 专家类型代码
     */
    private String zjlxdm;

    /**
     * 专家类型
     */
    private String zjlxmc;
}
