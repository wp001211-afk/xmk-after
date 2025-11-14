package com.gg.grp.base.common.serializer;

import com.alibaba.fastjson.serializer.JSONSerializer;
import com.alibaba.fastjson.serializer.ObjectSerializer;
import com.alibaba.fastjson.serializer.SerializeWriter;
import com.gg.grp.base.common.enums.ProjectLcztEnums;

import java.io.IOException;
import java.lang.reflect.Type;

/**
 * @author: WangPeng
 * @createTime: 2025/11/13 11:55
 * @description:
 * @version: v1.0
 */
public class BillLcztStatusObjectSerializer implements ObjectSerializer {

        /**
         * 将对象序列化为JSON格式的数据
         *
         * @param serializer JSON序列化器实例，用于处理序列化过程
         * @param value 待序列化的对象值
         * @param fieldName 字段名称
         * @param fieldType 字段类型
         * @param features 序列化特性标识
         * @throws IOException 当序列化过程中发生IO异常时抛出
         */
        @Override
        public void write(JSONSerializer serializer, Object value, Object fieldName, Type fieldType, int features) throws IOException {
            String code;
            if (value instanceof String ){
                code = value.toString();
            }else {
                //保持与原始代码相同的逻辑，即使不是字符串，也保持与原始代码相同的逻辑
                code = value.toString();
            }
            String name = ProjectLcztEnums.getDescriptionByCode(Integer.valueOf(code));
            SerializeWriter out = serializer.getWriter();
            out.writeString(name);
        }
}
