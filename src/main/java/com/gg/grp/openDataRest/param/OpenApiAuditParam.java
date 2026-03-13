package com.gg.grp.openDataRest.param;

import com.gg.grp.check.param.AuditParam;
import com.gg.grp.check.param.QueryCheckParam;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * @author: WangPeng
 * @createTime: 2026/03/04 11:27
 * @description:
 * @version: v1.0
 */

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OpenApiAuditParam extends QueryCheckParam {

    /**
     * 公司代码（必填）
     */
    private String corpCode;

    /**
     * 会计年度（必填）
     */
    private String accountantYear;

    /**
     * 职员编码（个人指标查询必填）
     */
    private String employeeCode;

    /**
     * 部门代码（部门指标查询必填）
     */
    private String deptCode;

    /**
     * 职员姓名（可选）
     */
    private String employeeName;

    /**
     * 部门名称（可选）
     */
    private String deptName;
}
