package com.gg.grp.project.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 项目变更申请单 DTO
 * @author 123
 */
@Data
public class PmsXmbgsqdDTO {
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
     * 单据编号
     */
    private String djbh;
    
    /**
     * 项目编号
     */
    private String xmbh;
    
    /**
     * 项目名称
     */
    private String xmmc;

    /**
     * 专项类型代码
     */
    private String zxlxdm;

    /**
     * 专项类型名称
     */
    private String zxlxmc;

    /**
     * 所属年份
     */
    private String ssnd;
    
    /**
     * 申请人代码
     */
    private String sqrdm;
    
    /**
     * 申请人名称
     */
    private String sqrmc;
    
    /**
     * 申请日期
     */
    private LocalDateTime sqrq;
    
    /**
     * 变更选项-负责人(0否1是)
     */
    private Boolean bgxxFzr;
    
    /**
     * 变更选项-资金预算(0否1是)
     */
    private Boolean bgxxZjys;
    
    /**
     * 变更选项-申报书(0否1是)
     */
    private Boolean bgxxSbs;
    
    /**
     * 变更选项-建设方案(0否1是)
     */
    private Boolean bgxxJsfa;
    
    /**
     * 变更选项-建设小组成员(0否1是)
     */
    private Boolean bgxxJsxzcy;
    
    /**
     * 变更事由
     */
    private String bgsy;
    
    /**
     * 原项目负责人代码
     */
    private String yXmfzrdm;
    
    /**
     * 原项目负责人名称
     */
    private String yXmfzrmc;
    
    /**
     * 现项目负责人代码
     */
    private String xXmfzrdm;
    
    /**
     * 现项目负责人名称
     */
    private String xXmfzrmc;
    
    /**
     * 原项目预算
     */
    private BigDecimal yXmys;
    
    /**
     * 现项目预算
     */
    private BigDecimal xXmys;
    
    /**
     * 备注
     */
    private String remark;
    
    /**
     * 送审人ID
     */
    private String ssrid;
    
    /**
     * 送审人名称
     */
    private String ssrmc;
    
    /**
     * 送审日期
     */
    private LocalDateTime ssrq;
    
    /**
     * 流程代码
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
     * 审核状态（1已保存，2已提交，3审核中，4已终审，5已退回）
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
    
    /**
     * 是否删除 0：未删除；1：已删除
     */
    private Boolean del;

    /**
     * 使用部门代码
     */
    private String sybmdm;

    /**
     * 使用部门名称
     */
    private String sybmmc;

    /**
     * 申报时间
     */
    private LocalDateTime sbsj;

    /**
     * 项目状态
     */
    private String xmzt;
}
