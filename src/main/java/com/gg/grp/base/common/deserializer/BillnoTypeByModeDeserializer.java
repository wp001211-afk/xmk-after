package com.gg.grp.base.common.deserializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.enums.CheckBillType;
import org.apache.commons.lang3.StringUtils;

import java.lang.reflect.Type;

/**
 * @author: WangPeng
 * @createTime: 2025/11/26 14:53
 * @description:
 * @version: v1.0
 */
public class BillnoTypeByModeDeserializer implements ObjectDeserializer {

//    @Override
//    public BillnoType deserialze(DefaultJSONParser parser, Type type, Object fieldName) {
//        String par = parser.getLexer().stringVal();
//        if(StringUtils.isNotBlank(par)){
//            return BillnoType.findByCode(par);
//        }
//        return null;
//    }

    @Override
    public CheckBillType deserialze(DefaultJSONParser parser, Type type, Object fieldName) {
        // 使用更安全的方法解析输入
        Object value = parser.parse();

        if (value == null) {
            return null;
        }

        String par;
        if (value instanceof String) {
            par = (String) value;
        } else if (value instanceof Number) {
            // 如果是数字类型，转换为字符串
            par = String.valueOf(((Number) value).intValue());
        } else {
            // 其他类型转换为字符串
            par = String.valueOf(value);
        }

        if (StringUtils.isNotBlank(par)) {
            try {
                CheckBillType checkBillType = CheckBillType.findByCode(par);
                return checkBillType;
            } catch (Exception e) {
                // 记录错误但不抛出异常，返回null
                System.out.println("Failed to find BillnoType for code: " + par + ", error: " + e.getMessage());
                return null;
            }
        }
        return null;
    }

    @Override
    public int getFastMatchToken() {
        return 0;
    }
}
