package com.gg.grp.dingTalk.Param;

import lombok.Data;

@Data
public class SentMsgInnerParam {
    private String id;
    private String message;
    private String routingKey;
}
