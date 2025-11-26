package com.gg.grp.base.model.dto;

import lombok.Data;

/**
 * 附件上传参数DTO
 */
@Data
public class AttachmentUploadDTO {
    
    /**
     * 单据类型
     */
    private String djlx;
    
    /**
     * 单据号
     */
    private String djh;

    /**
     * 一级附件类型
     */
    private String levelOneType;

    /**
     * 二级附件类型
     */
    private String levelTwoType;
    
    /**
     * 是否明细 "0"-否，"1"-是
     */
    private Boolean sfmx = false;
} 