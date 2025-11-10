package com.gg.grp.base.model.dto;

import cn.idev.excel.annotation.ExcelProperty;
import cn.idev.excel.annotation.format.DateTimeFormat;
import lombok.Data;

/**
 * 职员信息Excel导入DTO
 * @author rmx
 */
@Data
public class ZyxxExcelImportDTO {
    
    @ExcelProperty("职员代码")
    private String employeeCode;
    
    @ExcelProperty("职员姓名")
    private String employeeName;
    
    @ExcelProperty("助记码")
    private String zjm;
    
    @ExcelProperty("性别")
    private String xb;
    
    @ExcelProperty("部门代码")
    private String bmdm;
    
    @ExcelProperty("身份证号")
    private String sfzh;
    
    @ExcelProperty("电话")
    private String tel;
    
    @ExcelProperty("邮箱")
    private String email;
    
    @ExcelProperty("家庭住址")
    private String jtzz;
    
    @ExcelProperty("出生年月")
    @DateTimeFormat("yyyy-MM-dd")
    private String csny;
} 