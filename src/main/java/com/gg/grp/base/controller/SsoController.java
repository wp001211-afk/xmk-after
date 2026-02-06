package com.gg.grp.base.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.redis.RedisSessionManager;
import com.gg.grp.base.common.security.JwtUtils;
import com.gg.grp.base.model.pojo.PubZyxx;
import com.gg.grp.base.service.BmxxService;
import com.gg.grp.base.service.ZyxxService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Slf4j
@Tag(name = "SSO单点登录")
@Controller
@RequestMapping("/api/sso")
public class SsoController {

    @Autowired
    private ZyxxService zyxxService;
    @Value("${sso.client-id}")
    private String clientId;
    @Value("${sso.client-secret}")
    private String clientSecret;
    @Value("${sso.redirect-uri}")
    private String redirectUri;
    @Value("${sso.authorization-uri}")
    private String authorizationUri;
    @Value("${sso.access-token-uri}")
    private String accessTokenUri;
    @Value("${sso.user-info-uri}")
    private String userInfoUri;
    @Value("${project.gsdm}")
    private String gsdm;

    @Autowired
    private BmxxService bmxxService;

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private RedisSessionManager redisSessionManager;


    @Operation(summary = "重定向到SSO授权页面")
    @GetMapping("/login")
    public void redirectToSso(HttpServletResponse response) throws IOException {
        String url = UriComponentsBuilder.fromHttpUrl(authorizationUri)
                .queryParam("response_type", "code")
                .queryParam("client_id", clientId)
                .queryParam("redirect_uri", redirectUri)
                .toUriString();
        response.sendRedirect(url);
    }

    @Operation(summary = "SSO回调接口")
    @GetMapping("/callback")
    public String ssoCallback(@RequestParam(value = "code",required = false) String code, HttpServletRequest request, HttpServletResponse response) throws IOException {
        //未返回code，则重新跳转授权页面
        if (StringUtils.isBlank(code)) {
            String url = UriComponentsBuilder.fromHttpUrl(authorizationUri)
                    .queryParam("response_type", "code")
                    .queryParam("client_id", clientId)
                    .queryParam("redirect_uri", redirectUri)
                    .toUriString();
            return "redirect:" + url;
        }

        // 1. 使用code获取access_token
        String tokenUrl = UriComponentsBuilder.fromHttpUrl(accessTokenUri)
                .queryParam("client_id", clientId)
                .queryParam("client_secret", clientSecret)
                .queryParam("redirect_uri", redirectUri)
                .queryParam("code", code)
                .toUriString();
        //redis存入缓存
        Map<String, Object> tokenResponse = null;
        log.info("请求token URL: {}", tokenUrl);
        // 创建RestTemplate并配置消息转换器
        RestTemplate restTemplate = new RestTemplate();

// 获取现有的MappingJackson2HttpMessageConverter
        MappingJackson2HttpMessageConverter converter = new MappingJackson2HttpMessageConverter();

// 添加对text/json的支持
        converter.setSupportedMediaTypes(Arrays.asList(
                MediaType.APPLICATION_JSON,
                MediaType.valueOf("text/json;charset=UTF-8")  // 添加text/json支持
        ));

// 移除默认的转换器，添加自定义的转换器
        restTemplate.setMessageConverters(Arrays.asList(converter));

// 现在可以正常调用

        try {
            tokenResponse = restTemplate.getForObject(tokenUrl, Map.class);
        }catch (HttpClientErrorException | HttpServerErrorException e){
            log.info("HTTP请求失败 - 状态码: {}, 响应体: {}",
                    e.getStatusCode(),
                    e.getResponseBodyAsString());
            log.info("获取access_token异常: {}", e.getMessage());
            return "redirect:/sso/login?error=token_failed";
        }catch (Exception e) {
            log.info("获取access_token异常: {}", e.getMessage());
            return "redirect:/sso/login?error=token_failed";
        }


        if (tokenResponse == null || tokenResponse.get("access_token") == null) {
            // 处理获取token失败的情况
            log.error("获取access_token失败: {}", tokenResponse);
            return "redirect:/sso/login?error=token_failed";
        }

        String accessToken = (String) tokenResponse.get("access_token");

        // 2. 使用access_token获取用户信息
        String userInfoUrl = UriComponentsBuilder.fromHttpUrl(userInfoUri)
                .queryParam("access_token", accessToken)
                .toUriString();

        log.info("请求用户信息 URL: {}", userInfoUrl);

        Map<String, Object> userInfoResponse = null;
        try {
            userInfoResponse = restTemplate.getForObject(userInfoUrl, Map.class);
        } catch (Exception e) {
            log.error("获取用户信息异常: {}", e.getMessage());
            return "redirect:/sso/login?error=user_info_exception";
        }

        if (userInfoResponse == null || userInfoResponse.get("id") == null) {
            // 处理获取用户信息失败的情况
            log.error("获取用户信息失败: {}", userInfoResponse);
            return "redirect:/sso/login?error=user_info_failed";
        }

        String userId = (String) userInfoResponse.get("id");
        log.info("SSO登录用户ID: {}", userId);

        LambdaQueryWrapper<PubZyxx> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(PubZyxx::getEmployeeCode, userId)
                .eq(PubZyxx::getKjnd, LocalDate.now().getYear());
        List<PubZyxx> pubZyxxList = zyxxService.list(queryWrapper);

        if (pubZyxxList.isEmpty()){
            // 用户不存在，重定向到登录页
            log.warn("用户不存在: {}", userId);
            return "redirect:/sso/login?error=user_not_found";
        }

        PubZyxx pubZyxx = pubZyxxList.get(0);

        if (pubZyxx == null) {
            // 用户不存在，重定向到登录页
            log.warn("用户不存在: {}", userId);
            return "redirect:/sso/login?error=user_not_found";
        }

        String gsdm =pubZyxx.getGsdm();

        // 获取部门名称
        String deptName = null;
        if (pubZyxx.getBmdm() != null) {
            try {
                deptName = bmxxService.getDeptNameByCode(pubZyxx.getBmdm(),gsdm, pubZyxx.getKjnd());
            } catch (Exception e) {
                log.error("获取部门名称失败: {}", e.getMessage());
                deptName = ""; // 设置为空字符串而不是null
            }
        }

        // 使用新的JWT生成方法，包含完整用户信息
        String jwtWithUserInfo = jwtUtils.generateJwtTokenWithUserInfo(
                pubZyxx.getEmployeeCode(),
                pubZyxx.getEmployeeName(),
                gsdm,
                pubZyxx.getBmdm(),
                deptName,
                pubZyxx.getKjnd(),
                LocalDate.now().toString(),
                "Y"
        );

        // 设置登录信息到ThreadLocal
        LoginInfo loginInfo = new LoginInfo();
        loginInfo.setEmployeeCode(pubZyxx.getEmployeeCode());
        loginInfo.setEmployeeName(pubZyxx.getEmployeeName());
        loginInfo.setCorpCode(gsdm);
        loginInfo.setDeptCode(pubZyxx.getBmdm());
        loginInfo.setDeptName(deptName);
        loginInfo.setAccountantYear(pubZyxx.getKjnd());
        loginInfo.setBusiDate(LocalDate.now().toString());
        loginInfo.setCzyId(pubZyxx.getEmployeeCode());
        LoginInfo.setLoginInfo(loginInfo);

        // 将用户信息存入Redis
        try {
            // 使用管道版本提高性能
            redisSessionManager.saveUserSessionWithPipeline(pubZyxx, LocalDate.now().toString(), "Y", jwtWithUserInfo);
        } catch (Exception redisException) {
            log.error("Redis存储失败: {}", redisException.getMessage());
            // Redis失败不影响登录流程，降级使用普通版本
            try {
                redisSessionManager.saveUserSession(pubZyxx, LocalDate.now().toString(), jwtWithUserInfo);
            } catch (Exception fallbackException) {
                log.error("Redis降级存储也失败: {}", fallbackException.getMessage());
            }
        }

        // 使用HttpOnly Cookie安全地存储JWT token
        Cookie jwtCookie = new Cookie("Authorization", jwtWithUserInfo);
        jwtCookie.setHttpOnly(true); // 防止XSS攻击，前端JavaScript无法访问
        jwtCookie.setSecure(false); // 如果是HTTPS环境，设置为true
        jwtCookie.setPath("/"); // Cookie作用域为整个应用
        jwtCookie.setMaxAge(24 * 60 * 60); // 24小时过期
        response.addCookie(jwtCookie);

        // 记录登录成功日志
        log.info("SSO登录成功: 用户={}, 部门={}", pubZyxx.getEmployeeName(), deptName);

        // 安全地重定向到首页
        return "redirect:/#/aspt/index";
    }
} 