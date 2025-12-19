package com.gg.grp.project.dto;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 项目变更小组 DTO
 */
@Data
public class PmsXmbgxzDTO {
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
     * 序号
     */
    private Long xh;
    
    /**
     * 部门代码
     */
    private String bmdm;
    
    /**
     * 部门名称
     */
    private String bmmc;
    
    /**
     * 小组成员代码
     */
    private String groupMemberId;
    
    /**
     * 小组成员名称
     */
    private String groupMemberName;
    
    /**
     * 分工
     */
    private String fg;
    
    /**
     * 备注
     */
    private String remark;
    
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
     * 是否删除（0未删除 1删除）
     */
    private Integer del;
}
