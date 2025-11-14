package com.gg.grp.base.common.deserializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONToken;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.gg.grp.base.common.enums.BillCheckStatusEnum;

import java.lang.reflect.Type;

/**
 * @author: WangPeng
 * @createTime: 2025/11/13 10:48
 * @description:
 * @version: v1.0
 */
public class BillCheckStatusJsonDeserializer implements ObjectDeserializer {
    @Override
    public String deserialze(DefaultJSONParser parser, Type type, Object fieldName) {
        //获取原始字符串
        String value = parser.parseObject(String.class);
        //转为状态码
        return BillCheckStatusEnum.findStatusByName(value);
    }
    @Override
    public int getFastMatchToken() {
        return JSONToken.LITERAL_STRING;
    }
}
