package com.gg.grp.base.model.vo;

import java.util.UUID;

/**
 * 返回给前端的表格类表单的公共接口
 * @author rmx
 */
public interface TableVO {
    /**
     * 前端用唯一id
     * @return 返回一个唯一id
     */
    default String getId(){
        return UUID.randomUUID().toString().replace("-","");
    }
}
