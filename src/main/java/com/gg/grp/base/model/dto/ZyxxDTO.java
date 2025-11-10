package com.gg.grp.base.model.dto;

import lombok.Data;

@Data
public class ZyxxDTO {
    private String condition;
    private String lxdm; // 人员类型代码
    private int pages;
    private int pageNum;
    private String gsdm;
    private String kjnd;
}
