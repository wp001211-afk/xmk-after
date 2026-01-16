package com.gg.grp.base.model.vo;

import lombok.Data;

// 模板文件VO类
@Data
public class TemplateFileVO {
    /**
     * 文件名
     */
    private String fjmc;
    
    /**
     * 文件下载地址
     */
    private String downloadUrl;
    
    /**
     * 文件预览地址
     */
    private String previewUrl;
}