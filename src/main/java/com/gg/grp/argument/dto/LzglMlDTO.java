package com.gg.grp.argument.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2025/11/28 10:26
 * @description: 项目论证管理目录表DTO
 * @version: v1.0
 */
@Data
public class LzglMlDTO {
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
     * 单据目录ID
     */
    private String mlid;

    /**
     * 单据编号（会议流水号）
     */
    private String djbh;

    /**
     * 单据名称
     */
    private String djmc;

    /**
     * 会议标题
     */
    private String hybt;

    /**
     * 会议时间
     */
    private LocalDateTime hysj;

    /**
     * 是否短信通知专家
     */
    private String shdxtzzj;

    /**
     * 会议地点
     */
    private String hydd;

    /**
     * 填报人代码
     */
    private String tbrdm;

    /**
     * 填报人名称
     */
    private String tbrmc;

    /**
     * 填报年度
     */
    private String tbnd;

    /**
     * 填报部门代码
     */
    private String tbbmdm;

    /**
     * 填报部门名称
     */
    private String tbbmmc;

    /**
     * 摘要
     */
    private String remark;

    /**
     * 项目预算总金额
     */
    private BigDecimal money;

    /**
     * 金额大写
     */
    private String jedx;

    /**
     * 送审人ID
     */
    private String ssrid;

    /**
     * 送审人名称
     */
    private String ssrmc;

    /**
     * 送审时间
     */
    private LocalDateTime ssrq;

    /**
     * 审核流程代码
     */
    private String flowCode;

    /**
     * 当前审核节点
     */
    private Integer currentShjd;

    /**
     * 下一审核节点
     */
    private Integer nextShjd;

    /**
     * 审核人ID
     */
    private String shrid;

    /**
     * 审核人名称
     */
    private String shrmc;

    /**
     * 审核日期
     */
    private LocalDateTime shrq;

    /**
     * 审核状态（1已保存，2已提交，3审核中，4已终审，5已退回，6已暂存）
     */
    private Integer shzt;

    /**
     * 创建人ID
     */
    private String createPeopleId;

    /**
     * 创建人名称
     */
    private String createPeopleName;

    /**
     * 添加时间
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
    private String delPeopleAnme;

    /**
     * 删除时间
     */
    private LocalDateTime delPeopletime;

    /**
     * 论证方式
     */
    private String lzfs;

    private String nodeName;

    /**
     * 补充会议纪要状态
     */
    private String bchyjyzt;

    /**
     * 单据类型
     */
    private Integer djlx;

}
