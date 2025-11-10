package com.gg.grp.base.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.mapper.UseRoleMapper;
import com.gg.grp.base.model.pojo.UseRole;
import com.gg.grp.base.service.UseRoleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 用户选中列表Service实现类
 * @author rmx
 */
@Slf4j
@Service
public class UseRoleServiceImpl extends ServiceImpl<UseRoleMapper, UseRole> implements UseRoleService {

    @Override
    public List<UseRole> getSelectedColumnsByType(String type) {
        try {
            LambdaQueryWrapper<UseRole> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(UseRole::getGsdm, LoginInfo.getCurrCorpCode())
                    .eq(UseRole::getUserId, LoginInfo.getCurrEmployeeCode())
                    .eq(UseRole::getType, type);
            
            return this.list(queryWrapper);
        } catch (Exception e) {
            log.error("查询用户选中字段异常：{}", e.getMessage(), e);
            return null;
        }
    }

    @Override
    public boolean saveSelectedColumns(UseRole useRole) {
        try {
            // 设置公司代码和用户ID
            useRole.setGsdm(LoginInfo.getCurrCorpCode());
            useRole.setUserId(LoginInfo.getCurrEmployeeCode());
            
            // 先删除已存在的记录
            LambdaQueryWrapper<UseRole> deleteWrapper = new LambdaQueryWrapper<>();
            deleteWrapper.eq(UseRole::getGsdm, useRole.getGsdm())
                    .eq(UseRole::getUserId, useRole.getUserId())
                    .eq(UseRole::getType, useRole.getType());
            
            this.remove(deleteWrapper);
            
            // 新增记录
            return this.save(useRole);
        } catch (Exception e) {
            log.error("保存用户选中字段异常：{}", e.getMessage(), e);
            return false;
        }
    }
} 