package com.gg.grp.base.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.base.model.pojo.GpmData;

import java.util.List;

/**
 * GPM_DATA表服务接口
 */
public interface GpmDataService extends IService<GpmData> {
    // 可以在这里添加自定义的服务方法
    
    /**
     * 查询所有数据权限代码和名称
     * @return 数据权限列表
     */
    List<GpmData> listAllDataPermission();
} 