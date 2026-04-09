package com.gg.grp.dingTalk.controller;

import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.dingTalk.Param.DingTalkPostMessageParams;
import com.gg.grp.dingTalk.service.IDingTalkStaffInfoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApplyController {

    @Autowired
    private IDingTalkStaffInfoService dingTalkStaffInfoService;

    private Logger log = LoggerFactory.getLogger(this.getClass());


    @PostMapping(value = "dingdingSentMessage")
    public Object wxPostMessage(@RequestBody DingTalkPostMessageParams dingTalkPostMessageParams) {
        try {
//            DingTalkPostMessageParams dingTalkPostMessageParams = new DingTalkPostMessageParams();
            Object message = dingTalkStaffInfoService.pushinform(dingTalkPostMessageParams);
            return message;
        }
        catch (Exception e) {
            throw new GlobalException(500,"推送消息失败:" + e.getMessage());
        }
    }


}
