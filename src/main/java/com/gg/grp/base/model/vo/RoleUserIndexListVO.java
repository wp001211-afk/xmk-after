package com.gg.grp.base.model.vo;

import lombok.Data;

@Data
public class RoleUserIndexListVO {
    private String XMMC;       // 项目名称：外聘教师课酬
    private Integer ZBID;      // 指标ID
    private String SQREN;     // 申请人
    private String SYQX;      // 使用权限
    private String ROLECODE;  // 角色代码
    private String BMDM;      // 部门代码
    private Integer totalCount; // 总数量
    private String JZRQ;      // 截止日期
    private String GSDM;      // 公司代码
    private String KJND;      // 会计年度
    private Integer rownumber; // 行号
    private String JFLXMC;    // 经费类型名称
    private String BMMC;      // 部门名称
    private String ZY;        // 摘要
}
