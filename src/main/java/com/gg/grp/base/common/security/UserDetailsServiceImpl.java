package com.gg.grp.base.common.security;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.gg.grp.base.common.consts.StaticValue;
import com.gg.grp.base.model.pojo.PubZyxx;
import com.gg.grp.base.model.pojo.LoginEmployee;
import com.gg.grp.base.service.ZyxxService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 用户详情服务实现类
 */
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private ZyxxService zyxxService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        String userCode;
        String businessDate = null;
        
        try {
            // 尝试解析JSON字符串
            JSONObject loginInfo = JSON.parseObject(username);
            userCode = loginInfo.getString("userCode");
            businessDate = loginInfo.getString("businessDate");
        } catch (Exception e) {
            // 如果不是JSON字符串，则直接使用原值作为userCode
            userCode = username;
        }
        
        LambdaQueryWrapper<PubZyxx> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(PubZyxx::getEmployeeCode, userCode);
        queryWrapper.eq(PubZyxx::getGsdm, StaticValue.getGsdm());
//        if (businessDate != null && !businessDate.trim().isEmpty()) {
//            queryWrapper.eq(PubZyxx::getKjnd, businessDate.substring(0, 4));
//        }
        
        List<PubZyxx> pubZyxxes = zyxxService.list(queryWrapper);
        
        if (pubZyxxes == null || pubZyxxes.isEmpty()) {
            throw new UsernameNotFoundException("用户不存在: " + userCode);
        }
        
        PubZyxx pubZyxx = pubZyxxes.get(0);

        // 创建LoginEmployee对象，提供空的permissions列表避免null异常
        return new LoginEmployee(pubZyxx, new ArrayList<>());
    }
} 