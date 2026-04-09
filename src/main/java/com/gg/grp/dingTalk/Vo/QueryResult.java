package com.gg.grp.dingTalk.Vo;

import lombok.Data;

import java.util.List;

@Data
public class QueryResult {
    private String error_code;
    private String error_msg;
    private List<QueryInnerResult> res;
}
