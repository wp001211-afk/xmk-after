package com.gg.grp.dingTalk.Vo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class QueryInnerResult {
    private String id;
    private String sendid;
    private String xxbt;
    private String xxyh;
    private String cjsj;
    private String xxpzmc;
    private String xxzt;
    private String xxrzxq;
}
