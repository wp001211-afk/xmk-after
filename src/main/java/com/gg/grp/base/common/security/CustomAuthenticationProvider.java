package com.gg.grp.base.common.security;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.gg.grp.base.common.consts.StaticValue;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.model.pojo.PubZyxx;
import com.gg.grp.base.service.ZyxxService;
import com.gg.grp.base.utils.PasswordVerifyUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * 自定义认证Provider
 * 支持验证用户名、密码、businessDate和isCheck字段
 */
@Component
public class CustomAuthenticationProvider implements AuthenticationProvider {

    @Autowired
    private ZyxxService zyxxService;

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        UsernamePasswordAuthenticationToken token = (UsernamePasswordAuthenticationToken) authentication;
        String userNameJson = (String) token.getPrincipal();
        String password = (String) token.getCredentials();

        // 解析JSON字符串获取真实的用户信息
        String userCode;
        String realBusinessDate;
        String realIsCheck;

        try {
            JSONObject loginInfo = JSON.parseObject(userNameJson);
            userCode = loginInfo.getString("userCode");
            realBusinessDate = loginInfo.getString("businessDate");
            realIsCheck = loginInfo.getString("isCheck");
            System.out.println("解析JSON成功 - userCode: " + userCode + ", businessDate: " + realBusinessDate + ", isCheck: " + realIsCheck);
        } catch (Exception e) {
            // 如果解析失败，直接使用传入的JSON字符串作为userCode
            userCode = userNameJson;
            realBusinessDate = LocalDate.now().toString();
            realIsCheck = "Y"; // 默认值，需要验证密码
            System.out.println("解析JSON失败，使用默认值 - userCode: " + userCode + ", businessDate: " + realBusinessDate + ", isCheck: " + realIsCheck);
        }

        // 验证用户是否存在
        LambdaQueryWrapper<PubZyxx> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(StringUtils.isNoneEmpty(userCode), PubZyxx::getEmployeeCode, userCode.trim());
        queryWrapper.eq(StringUtils.isNoneEmpty(StaticValue.getGsdm()), PubZyxx::getGsdm, StaticValue.getGsdm());
//        queryWrapper.eq(StringUtils.isNoneEmpty(realBusinessDate), PubZyxx::getKjnd, realBusinessDate.substring(0, 4));

        List<PubZyxx> pubZyxxes = zyxxService.list(queryWrapper);
        if (pubZyxxes == null || pubZyxxes.isEmpty()) {
            System.out.println("用户不存在，抛出异常");
            throw new GlobalException("选中的年中没有此用户!");
        }
        PubZyxx pubZyxx = pubZyxxes.get(0);

        // 验证密码
        if (!"N".equals(realIsCheck)) {
            if (StringUtils.isEmpty(password)) {
                throw new GlobalException("密码不能为空!");
            }
//            if (!pubZyxx.getPassword().equals(password.trim())) {
//                throw new GlobalException("账号或密码错误!");
//            }
            if (!PasswordVerifyUtils.matches(password, pubZyxx.getPassword())) {
                throw new GlobalException("账号或密码错误!");
            }
        }

        // 创建权限列表
        List<GrantedAuthority> authorities = new ArrayList<>();
        authorities.add(new SimpleGrantedAuthority("ROLE_USER"));
        // 返回认证成功的Token
        return new UsernamePasswordAuthenticationToken(
                userNameJson,
                password,
                authorities
        );
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
    }
} 