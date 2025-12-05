package com.gg.grp.argument.dto;

import com.alibaba.fastjson.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2025/11/28 10:26
 * @description: 论证管理——专家信息DTO
 * @version: v1.0
 */
@Data
public class LzglZjxxDTO {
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
     * 目录ID
     */
    private String mlid;

    /**
     * 单据编号
     */
    private String djbh;

    /**
     * 序号
     */
    private Integer xh;

    /**
     * 专家账号
     */
    private String zjZh;

    /**
     * 专家姓名
     */
    private String zjxm;

    /**
     * 专家部门/单位代码
     */
    private String zjbmdm;

    /**
     * 专家部门/单位名称
     */
    private String zjbmmc;

    /**
     * 专家职务
     */
    private String zjzw;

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
     * 是否删除
     */
    private boolean del;

    /**
     * 删除人ID
     */
    private String delPeopleId;

    /**
     * 删除人名称
     */
    private String delPeopleName;

    /**
     * 删除人时间
     */
    private LocalDateTime delTime;

}
