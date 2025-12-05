package com.gg.grp.base.common.deserializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.gg.grp.base.common.enums.BillnoType;
import org.apache.commons.lang3.StringUtils;

import java.lang.reflect.Type;

/**
 * @author: WangPeng
 * @createTime: 2025/11/26 14:53
 * @description:
 * @version: v1.0
 */
public class BillnoTypeByModeDeserializer implements ObjectDeserializer {

    @Override
    public BillnoType deserialze(DefaultJSONParser parser, Type type, Object fieldName) {
        String par = parser.getLexer().stringVal();
        if(StringUtils.isNotBlank(par)){
            return BillnoType.findByCode(par);
        }
        return null;
    }

    @Override
    public int getFastMatchToken() {
        return 0;
    }
}
