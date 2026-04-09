package com.gg.grp.dingTalk.template;

import lombok.Data;

/**
 * [财务内控网报系统提示】您好，您部门的指标${zbid}经费已执行${syie}元，指标余额${kyie}元，经费执行率${zxbl}%，请把控资金支付情况，确保执行到位!
 * @author zkk
 */
@Data
public class TemplateBudgetImpl extends Template{
    /**
     * 指标id
     */
    private String zbmc;
    /**
     * 使用金额
     */
    private String syje;
    /**
     * 可用余额
     */
    private String zbye;
    /**
     * 执行比率
     */
    private String zxbl;
    /**
     * 预期执行比率
     */
    private String yqbl;

    @Override
    public String staticMbid() {
        return "CWNK-004(CB)";
    }
}
