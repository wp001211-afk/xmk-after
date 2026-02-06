package com.gg.grp.openDataRest.param;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 开放API指标查询参数
 * 继承自 DetailedIndicatorParam，新增外部系统调用所需的登录信息字段
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OpenApiDetailedIndicatorParam extends DetailedIndicatorParam {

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

    /**
     * 开始时间
     */
//    @JSONField(serialize = false, deserializeUsing = DateUndividedCharacterDeserializer.class)
    private String beginDate;

    /**
     * 结束时间
     */
//    @JSONField(serialize = false, deserializeUsing = DateUndividedCharacterDeserializer.class)
    private String endDate;

    /**
     * 页数
     */
    @JSONField(name = "pages")
    protected Integer page;

    /**
     * 数量
     */
    protected Integer pageNum;
}
