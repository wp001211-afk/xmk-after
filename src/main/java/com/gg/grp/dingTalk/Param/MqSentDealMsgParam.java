package com.gg.grp.dingTalk.Param;

import lombok.Data;

import java.util.List;

@Data
public class MqSentDealMsgParam {
    private List<SentMsgInnerParam> list;
}
