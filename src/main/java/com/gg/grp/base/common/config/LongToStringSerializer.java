package com.gg.grp.base.common.config;

import com.alibaba.fastjson.serializer.JSONSerializer;
import com.alibaba.fastjson.serializer.ObjectSerializer;
import com.alibaba.fastjson.serializer.SerializeConfig;
import com.alibaba.fastjson.serializer.SerializeWriter;

import java.io.IOException;
import java.lang.reflect.Type;

public class LongToStringSerializer implements ObjectSerializer {
    @Override
    public void write(JSONSerializer serializer, Object object, Object fieldName, Type fieldType, int features) throws IOException {
        SerializeWriter out = serializer.out;
        if (object == null) {
            serializer.writeNull();
            return;
        }

        // 获取字段名，需要处理可能为空的情况
        String fieldNameStr = fieldName == null ? null : fieldName.toString();

        // 如果字段名为 total，则输出为数字（非字符串）
        if ("total".equals(fieldNameStr)) {
            Long longValue = (Long) object;
            out.writeLong(longValue);
            return;
        }

        // 其他字段将 Long 转换为字符串输出
        String str = object.toString();
        out.writeString(str);
    }
}