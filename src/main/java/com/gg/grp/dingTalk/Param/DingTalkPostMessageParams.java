package com.gg.grp.dingTalk.Param;


import com.gg.grp.dingTalk.template.Template;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class DingTalkPostMessageParams {

    private String xxlx;

    private List<Map<String,Object>> userid;

    private String sender;

    private String msgtype;

    private String title;

    private String templatecode;

    private Map<String,Object> templateparam;

    private Template template;

    private String url;

    private String sfrz;
}
