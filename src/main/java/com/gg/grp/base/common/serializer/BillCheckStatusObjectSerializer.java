package com.gg.grp.base.common.serializer;

import com.alibaba.fastjson.serializer.JSONSerializer;
import com.alibaba.fastjson.serializer.ObjectSerializer;
import com.alibaba.fastjson.serializer.SerializeWriter;
import com.gg.grp.base.common.enums.BillCheckStatusEnum;

import java.io.IOException;
import java.lang.reflect.Type;

/**
 * @author: WangPeng
 * @createTime: 2025/11/13 10:37
 * @description:
 * @version: v1.0
 */
public class BillCheckStatusObjectSerializer implements ObjectSerializer {
    @Override
    public void write(JSONSerializer serializer, Object value, Object fieldName, Type fieldType, int features) throws IOException {
        String code;
        if (value instanceof String ){
            code = value.toString();
        }else {
            //保持与原始代码相同的逻辑，即使不是字符串，也保持与原始代码相同的逻辑
            code = value.toString();
        }
        String name = BillCheckStatusEnum.findNameByStatus(Integer.valueOf(code));
        SerializeWriter out = serializer.getWriter();
        out.writeString(name);
    }
//    @Override
//    public void write(JSONSerializer serializer, Object value, Object fieldName, Type fieldType, int features) throws IOException {
//        if (value == null) {
//            serializer.getWriter().writeNull();
//            return;
//        }
//
//        try {
//            String code = value.toString();
//            String name = BillCheckStatusEnum.findNameByStatus(Integer.valueOf(code));
//            SerializeWriter out = serializer.getWriter();
//            out.writeString(name);
//        } catch (NumberFormatException e) {
//            serializer.getWriter().writeNull(); // 或者写入默认值
//        }
//    }
}
