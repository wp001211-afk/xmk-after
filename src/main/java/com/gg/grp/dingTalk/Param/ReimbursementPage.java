package com.gg.grp.dingTalk.Param;

import com.gg.grp.base.common.exception.GlobalException;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.stream.Stream;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public enum ReimbursementPage {
    SH(1,"网报单据审核"),
    RZ(2,"网报审核日志"),
    MR(3,"");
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
    public static ReimbursementPage findByCode(Integer code){
        return Stream.of( ReimbursementPage.values())
                .filter(item -> code.equals(item.getCode())).findFirst()
                .orElseThrow(() -> new GlobalException(400, "未找到代码:" + code + "请联系管理员"));
    }
}
