package com.gg.grp.dingTalk.service;

import com.gg.grp.dingTalk.Param.DingTalkPostMessageParams;

public interface IDingTalkStaffInfoService {


    /**
     * 发送消息
     * @param dingTalkPostMessageParams
     * @return
     */
    Object pushinform(DingTalkPostMessageParams dingTalkPostMessageParams) throws Exception;

    /**
     * 发送消息
     * @return
     */
    Object pushInObjectForm(DingTalkPostMessageParams dingTalkPostMessageParams) throws Exception;
}
