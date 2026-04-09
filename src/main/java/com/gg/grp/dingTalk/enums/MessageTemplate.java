package com.gg.grp.dingTalk.enums;

import cn.hutool.core.lang.copier.Copier;
import com.gg.grp.dingTalk.util.DingTalkValue;
import lombok.AllArgsConstructor;


/**
 * 消息模板的各项参数
 * @author zkk
 */
@AllArgsConstructor
public enum MessageTemplate {
    /**
     * 预算执行通知的模板
     */
    mbid3(DingTalkValue::getMbid3);

    /**
     * 模板id获取
     */
    private final Copier<String> templateIdGetter;
}
