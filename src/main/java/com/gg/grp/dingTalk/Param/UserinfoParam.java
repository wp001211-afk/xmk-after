package com.gg.grp.dingTalk.Param;

import lombok.Data;

@Data
public class UserinfoParam {

    /**
     * 对象大类 all 全部 student 学生 teacher 老师
     */
    private String mxdxdl;

    /**
     *对象类型 0 全校 1部门 2个人 3自定义组 4角色
     */
    private String mxdxlx;

    /**
     * 根据mxdxlx传输的目标对象,（可以多个，用逗号隔开；最大长度1000）
     * 当mxdxlx为 0， mxdxz为0时，发送全校用户
     * 当mxdxlx为 1时，mxdxz为用户的部门代码
     * 当mxdxlx为 2时，mxdxz为用户的工号或学号
     * 当mxdxlx为 3时，mxdxz为自定义组的代码
     * 当mxdxlx为 4时，mxdxz为角色的代码
     * 以上参数拼接成如下格式[{"mxdxdl":"all","mxdxlx":"0","mxdxz":"0"}]
     */
    private String mxdxz;
}
