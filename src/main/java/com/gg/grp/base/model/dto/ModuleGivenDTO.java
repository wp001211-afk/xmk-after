package com.gg.grp.base.model.dto;

import lombok.Data;

import java.util.List;

@Data
public class ModuleGivenDTO {
    private String condition;

    private int pages;

    private int pageNum;

    private String gsdm;

    private String kjnd;

    private String roleCode;

    private List<String> zydmList;
}
