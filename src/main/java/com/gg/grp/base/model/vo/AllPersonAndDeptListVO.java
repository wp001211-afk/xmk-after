package com.gg.grp.base.model.vo;

import lombok.Data;

@Data
public class AllPersonAndDeptListVO {
    private String zydm;
    private String zyxm;
    private String bmdm;
    private String bmmc;
    private String employeeCode;
    private String employeeName;
    
    /**
     * 身份证号
     */
    private String sfzh;
    
    /**
     * 电话
     */
    private String tel;
    
    /**
     * 邮箱
     */
    private String email;
    
    /**
     * 密码
     */
//    private String password;
}
