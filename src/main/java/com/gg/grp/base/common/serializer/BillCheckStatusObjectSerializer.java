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
        if (value == null) {
            serializer.getWriter().writeNull();
            return;
        }
        
        String code = value.toString();
        String name;
        
        try {
            // 尝试将值转换为整数，如果能转换成功，则查找对应的名称
            Integer status = Integer.valueOf(code);
            name = BillCheckStatusEnum.findNameByStatus(status);
        } catch (NumberFormatException e) {
            // 如果无法转换为整数，说明值已经是名称，直接使用
            name = code;
        } catch (Exception e) {
            // 如果查找状态名称失败（例如状态码不存在），直接使用原始值
            name = code;
        }
        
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
