package com.gg.grp.base.common.serializer;

import com.alibaba.fastjson.serializer.JSONSerializer;
import com.alibaba.fastjson.serializer.ObjectSerializer;

import java.io.IOException;
import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * @author: WangPeng
 * @createTime: 2025/11/25 11:49
 * @description:
 * @version: v1.0
 */
public class LocalDateTimeSerializer implements ObjectSerializer {
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public void write(JSONSerializer serializer, Object object, Object fieldName, Type fieldType, int features) throws IOException {
        if (object == null) {
            serializer.out.writeNull();
        } else {
            LocalDateTime localDateTime = (LocalDateTime) object;
            String formattedDateTime = localDateTime.format(formatter);
            serializer.write(formattedDateTime);
        }
    }
}
