package com.gg.grp.dingTalk.template;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * @author zkk
 */
@Getter
@Setter
@ToString
public abstract class Template {

    /**
     * 消息模板对应的模板id
     * @return 模板id
     */
    public abstract String staticMbid();
}
