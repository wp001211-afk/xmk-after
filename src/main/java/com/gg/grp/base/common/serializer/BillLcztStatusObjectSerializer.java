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
            if (value == null) {
                serializer.getWriter().writeNull();
                return;
            }
            
            String code = value.toString();
            String name;
            
            try {
                // 尝试将值转换为整数，如果能转换成功，则查找对应的名称
                Integer status = Integer.valueOf(code);
                name = ProjectLcztEnums.getDescriptionByCode(status);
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
}
