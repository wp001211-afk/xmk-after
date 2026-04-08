package com.gg.grp.dingTalk.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 *
 * @author zkk
 */
@Component
public class DingTalkValue {

    /**
     * 第二种消息模板id ：发送给制单人通知
     */
    private final String mbid2;
    /**
     * 第三种消息模板id ：预算执行通知的模板
     */
    private final String mbid3;
    /**
     * 第三种消息模板id ：预算执行通知的模板
     */
    private final String mbid4;

    private static DingTalkValue instance = null;

    @Autowired
    public DingTalkValue(@Value(value = "${dingTalk.mbid2}") String mbid2,
                         @Value(value = "${dingTalk.mbid3}") String mbid3,
                         @Value(value = "${dingTalk.mbid4}") String mbid4){
        this.mbid2 = mbid2;
        this.mbid3 = mbid3;
        this.mbid4 = mbid4;
        instance = this;
    }

    public static String getMbid2(){
        return instance.mbid2;
    }

    public static String getMbid3(){
        return instance.mbid3;
    }

    public static String getMbid4(){
        return instance.mbid4;
    }
}
