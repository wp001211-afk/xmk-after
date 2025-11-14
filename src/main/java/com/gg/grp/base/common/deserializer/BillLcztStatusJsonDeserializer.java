package com.gg.grp.base.common.deserializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONToken;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.gg.grp.base.common.enums.ProjectLcztEnums;

import java.lang.reflect.Type;

/**
 * @author: WangPeng
 * @createTime: 2025/11/13 13:37
 * @description:
 * @version: v1.0
 */
public class BillLcztStatusJsonDeserializer implements ObjectDeserializer {

    /**
     * 反序列化方法，将JSON字符串转换为项目状态码
     *
     * @param parser JSON解析器实例，用于解析JSON数据
     * @param type 待解析的数据类型
     * @param fieldName 字段名称
     * @return 返回对应状态描述所映射的状态码字符串
     */
    @Override
    public String deserialze(DefaultJSONParser parser, Type type, Object fieldName) {
        //获取原始字符串
        String value = parser.parseObject(String.class);
        //转为状态码
        return String.valueOf(ProjectLcztEnums.getCodeByDescription(value));
    }
    /**
     * 获取快速匹配的JSON令牌类型
     *
     * @return 返回字符串字面量类型的JSON令牌常量
     */
    @Override
    public int getFastMatchToken() {
        return JSONToken.LITERAL_STRING;
    }
}
