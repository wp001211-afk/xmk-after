package com.gg.grp.dingTalk.Param;


import com.gg.grp.dingTalk.template.Template;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class DingTalkPostMessageParams {

    /**
     * 需要发送的消息大类代码，多个消息大类代码间用,分割，该参数为空时发送所有授权消息
     */
    private String xxlx;

    /**
     * 发布对象的JsonArray字符串
     * 传递封装的UserinfoParam对象，在转成Map数组
     */
    private List<Map<String,Object>> userid;

    /**
     * 消息发送人用户名
     */
    private String sender;

    /**
     * 需要发送的消息格式，1：文本，2：图片，3：附件，4：卡片或链接消息，5 OA消息,6 OA消息(显示已办未办)
     */
    private String msgtype;

    /**
     *消息标题（如钉钉链接消息标题，企业微信卡片消息标题，邮箱标题，app通知标题）
     * （字段长度最大300字符）
     */
    private String title;

    /**
     *模板ID传（非文本消息可省略）
     * （字段长度最大300字符）
     */
    private String templatecode;

    /**
     *模板参数值 JSON形式(如{'param1':'参数值','param2':'参数值',' param3':'参数值'}）（非文本消息可省略）
     * OA消息需要在模板参数里加入特殊参数ddformmap，内容为OA列表消息内容，以JSON格式传输，如’ddformmap’:’{”姓名”:”测试”}’
     * （字段长度最大3000字符）
     */
    private Map<String,Object> templateparam;

    /**
     *
     */
    private Template template;

    /**
     *第三方消息url跳转链接（如微信公众号点击跳转地址，钉钉链接消息地址，企业微信卡片消息地址，app通知跳转地址，
     * 微信小程序跳转地址（跳转小程序sfrz需为2））
     * （字段长度最大200字符）
     */
    private String url;

    /**
     *不开启认证：0 (默认)  开启认证：1  微信小程序：2
     * 当消息链接需要认证通过后才能访问的，填入1
     */
    private String sfrz;
}
