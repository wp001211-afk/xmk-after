package com.gg.grp.base.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.base.model.pojo.PubZyxx;

/**
 *
 * 职员信息服务层接口
 *
 */
public interface ZyxxService extends IService<PubZyxx> {
    
    /**
     * 根据员工代码获取员工信息
     * @param employeeCode 员工代码
     * @return 员工信息
     */
    PubZyxx getByEmployeeCode(String employeeCode);

    /**
     * 获取用户信息
     * @param employeeCode 员工代码
     * @return 用户信息
     */
    PubZyxx getUserInfo(String employeeCode);
}