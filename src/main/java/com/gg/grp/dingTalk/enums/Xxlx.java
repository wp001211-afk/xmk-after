package com.gg.grp.dingTalk.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.stream.Collectors;

/**
 * 消息大类（来自湖职院消息平台文档）
 * @author zkk
 */
@Getter
@AllArgsConstructor
public enum Xxlx {
    /**
     * 微信公众号消息
     */
    wxgzh(1, "wxgzh", "微信公众号消息"),
    /**
     * 企业微信消息
     */
    qywx(2, "qywx", "企业微信消息"),
    /**
     * 钉钉消息
     */
    dd(3, "dd", "钉钉消息"),
    /**
     * 短信消息
     */
    sms(4, "sms", "短信消息"),
    /**
     * 邮箱消息
     */
    yx(5, "yx", "邮箱消息"),
    /**
     * 易班消息
     */
    yb(6, "yb", "易班消息"),
    /**
     * 移动APP消息（个推）
     */
    app(7, "app", "移动APP消息（个推）"),
    /**
     * 其它应用消息
     */
    others(8, "others", "其它应用消息"),
    /**
     * 门户消息
     */
    portal(9, "portal", "门户消息"),
    /**
     * 腾讯微校
     */
    txwx(10, "txwx", "腾讯微校"),
    /**
     * 语音消息
     */
    yyxx(11, "yyxx", "语音消息");

    /**
     * 消息大类说明序号
     */
    private final Integer xh;
    /**
     * 消息大类代码
     */
    private final String code;
    /**
     * 消息大类名称
     */
    private final String name;

    /**
     * 获取发送消息时，多个消息大类的文本
     * @param xxlxes 消息要发送的消息大类列表
     * @return 发送给消息平台的消息文本
     */
    public static String getXxlx(Xxlx... xxlxes){
        return Arrays.stream(xxlxes).map(Xxlx::getCode).collect(Collectors.joining(","));
    }
}
