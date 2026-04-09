package com.gg.grp.dingTalk.Param;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * 向制单人发送提醒消息
 * @author zkk
 */
@Getter
@Setter
@ToString
public class Message2CreatorParams {
    /**
     * 单据编号
     */
    private List<String> billNoList;
    /**
     * 消息内容
     */
    private String msg;
}