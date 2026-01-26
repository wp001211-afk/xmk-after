package com.gg.grp.base.common.enums;

import com.gg.grp.base.common.exception.GlobalException;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.stream.Stream;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public enum BillCheckStatusEnum {

    SAVE(1, "已保存"),
    COMMIT(2, "已提交"),
    AUDIT(3, "审核中"),
    REVIEWED(4, "已终审"),
    RETURN(5, "已退回"),
    ACCOUNTED(6, "已收回"),
    TEST(7, "拒绝")
    ;

    /**
     * 状态码
     */
    private Integer status;
    /**
     * 描述
     */
    private String name;
    /**
     * 查询
     * @param status 状态码
     * @return BillnoType模型
     */
    public static String findNameByStatus(Integer status){
        return Stream.of(BillCheckStatusEnum.values())
                .filter(item -> status.equals(item.getStatus())).findFirst()
                .orElseThrow(() -> new GlobalException("未找到代码:" + status + "请联系管理员")).getName();
    }

    /**
     * 查询
     * @param name 描述
     * @return BillnoType模型
     */
    public static String findStatusByName(String name){
        BillCheckStatusEnum result = Stream.of(BillCheckStatusEnum.values())
                .filter(item -> name.equals(item.getName())).findFirst()
                .orElse(SAVE);
        return result.getName();
    }

    /**
     * 查询
     * @param name 描述
     * @return BillCheckStatusEnum 模型
     */
    public static BillCheckStatusEnum findByName(String name){
        return Stream.of(BillCheckStatusEnum.values())
                .filter(item -> name.equals(item.getName())).findFirst()
                .orElseThrow(() -> new RuntimeException("未找到单据:" + name + "对应的状态，请联系管理员！"));
    }
    /**
     * 查询
     * @param status 状态码
     * @return BillCheckStatusEnum 模型
     */
    public static BillCheckStatusEnum findByCode(Integer status){
        return Stream.of(BillCheckStatusEnum.values())
                .filter(item -> status.equals(item.getStatus())).findFirst()
                .orElseThrow(() -> new RuntimeException("未找到单据:" + status + "对应的状态，请联系管理员！"));
    }
}
