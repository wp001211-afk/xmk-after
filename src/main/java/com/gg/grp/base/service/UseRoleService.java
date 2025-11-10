package com.gg.grp.base.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.base.model.pojo.UseRole;

import java.util.List;

/**
 * 用户选中列表Service接口
 * @author rmx
 */
public interface UseRoleService extends IService<UseRole> {

    /**
     * 根据类型查询当前登录用户选中的字段
     * @param type 类型
     * @return 用户选中的字段
     */
    List<UseRole> getSelectedColumnsByType(String type);

    /**
     * 保存用户选中的字段（如果存在则删除后新增）
     * @param useRole 用户选中信息
     * @return 是否保存成功
     */
    boolean saveSelectedColumns(UseRole useRole);
} 