package com.gg.grp.dingTalk.Param;


import com.gg.grp.base.common.exception.GlobalException;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.stream.Stream;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public enum BillTStatus {
    ZS(1,"已终审"),
    TS(2,"已退审"),
    SHZ(3,"审核中"),
    BC(4,"已保存"),
    TJ(5,"已提交"),
    MR(6,"");
    /**
     * 代码
     */
    private Integer code;

    /**
     * 描述
     */
    private String comment;

    /**
     * 查询
     * @param code 代码
     * @return BillnoType模型
     */
    public static BillTStatus findByCode(Integer code){
        return Stream.of( BillTStatus.values())
                .filter(item -> code.equals(item.getCode())).findFirst()
                .orElseThrow(() -> new GlobalException(400, "未找到代码:" + code + "请联系管理员"));
    }
}
