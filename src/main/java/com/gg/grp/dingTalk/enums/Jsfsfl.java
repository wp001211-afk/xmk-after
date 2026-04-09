package com.gg.grp.dingTalk.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 接收消息人员分类
 */
@Getter
@AllArgsConstructor
public enum Jsfsfl {
    bfsxx("7242","消息不推送人员"),
    bjsddxx("7243","不推送钉钉消息人员"),
    bjssmxx("7244","不推送短信消息人员");

    /**
     * 消息接收方式分类
     */
    private final String code;
    /**
     * 消息分类描述
     */
    private final String name;
}
