package com.gg.grp.base.model.dto;

import lombok.Data;

@Data
public class LoginDTO {
    private String businessDate;   //业务日期
    private String userCode;    //用户编码
    private String password;    //密码
    private String isCheck;   //是否检查密码
}
