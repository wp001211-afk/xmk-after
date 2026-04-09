package com.gg.grp.dingTalk.Param;

import com.gg.grp.dingTalk.template.TemplateBudgetImpl;
import lombok.Data;

/**
 * @author: WangPeng
 * @createTime: 2026/04/08 16:24
 * @description:
 * @version: v1.0
 */
@Data
public class MessageSendCustom {

    private String receiver;
    private String msg;
    private String title;
    /**
     * 模板id
     */
    private String mbid;
    private TemplateBudgetImpl template;

}
