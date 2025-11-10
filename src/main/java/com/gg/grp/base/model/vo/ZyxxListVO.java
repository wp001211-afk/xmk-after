package com.gg.grp.base.model.vo;

import lombok.Data;

/**
 * 部门列表VO
 */
@Data
public class ZyxxListVO {
    
    /**
     * 公司代码
     */
    private String gsdm;
    
    /**
     * 会计年度
     */
    private String kjnd;
    
    /**
     * 部门代码
     */
    private String deptCode;
    
    /**
     * 部门名称
     */
    private String deptName;
    
    /**
     * 负责人代码
     */
    private String fzrdm;
    
    /**
     * 负责人姓名
     */
    private String fzrmc;

    private String bmid;

}
