package com.gg.grp.base.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.consts.StaticValue;
import com.gg.grp.base.common.redis.RedisSessionManager;
import com.gg.grp.base.common.security.JwtUtils;
import com.gg.grp.base.model.dto.LoginDTO;
import com.gg.grp.base.model.pojo.PubBmxx;
import com.gg.grp.base.model.pojo.PubZyxx;
import com.gg.grp.base.service.BmxxService;
import com.gg.grp.base.service.ZyxxService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 登录Controller
 * @author rmx
 */
@Tag(name = "登录管理")
@RestController
public class LoginController {
    @Autowired
    private ZyxxService zyxxService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private RedisSessionManager redisSessionManager;

    @Autowired
    private BmxxService bmxxService;

    @SuppressWarnings("unchecked")
    @ResponseBody
    @PostMapping("/login")
//    @RateLimit(
//        key = "login",
//        window = 60,
//        maxRequests = 5,
//        maxFailures = 3,
//        blacklistDuration = 30,
//        message = "登录请求过于频繁，请稍后再试"
//    )
    public Object loginPost(@RequestBody LoginDTO loginDTO, HttpServletRequest request) {
        String userName = loginDTO.getUserCode();
        String password = loginDTO.getPassword();

        if (StringUtils.isEmpty(userName) || StringUtils.isEmpty(password)) {
            // 参数错误，抛出异常以便记录失败次数
            throw new BadCredentialsException("用户名或密码不能为空");
        }

        // 将登录信息打包成JSON字符串作为用户名传递
        Map<String, String> loginInfomap = new HashMap<>();
        loginInfomap.put("userCode", userName);
        loginInfomap.put("businessDate", loginDTO.getBusinessDate());
        loginInfomap.put("isCheck", loginDTO.getIsCheck());

        String loginInfoJson = JSON.toJSONString(loginInfomap);

        // 创建认证令牌，businessDate和isCheck信息已包含在loginInfoJson中
        UsernamePasswordAuthenticationToken authToken =
                new UsernamePasswordAuthenticationToken(loginInfoJson, password);

        // 执行认证
        Authentication authentication = authenticationManager.authenticate(authToken);

        // 设置安全上下文
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // 然后生成JWT token，businessDate和isCheck信息已包含在userName(loginInfoJson)中
        UsernamePasswordAuthenticationToken jwtToken = new UsernamePasswordAuthenticationToken(
                loginInfoJson, password, authentication.getAuthorities());
        String jwt = jwtUtils.generateJwtToken(jwtToken);

        // 获取用户信息
        LambdaQueryWrapper<PubZyxx> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(PubZyxx::getEmployeeCode, userName);
        String gsdm = StaticValue.getGsdm();
        String kjnd = loginDTO.getBusinessDate().substring(0, 4);
        queryWrapper.eq(PubZyxx::getGsdm, gsdm);
//        queryWrapper.eq(PubZyxx::getKjnd, kjnd);
        List<PubZyxx> pubZyxxes = zyxxService.list(queryWrapper);
        PubZyxx pubZyxx = pubZyxxes.get(0);

        if (pubZyxx != null) {
            // 获取部门名称
            String deptName = null;
            if (pubZyxx.getBmdm() != null) {
                try {
                    deptName = bmxxService.getDeptNameByCode(pubZyxx.getBmdm(),gsdm,kjnd);
                } catch (Exception e) {
                    System.err.println("获取部门名称失败: " + e.getMessage());
                    deptName = ""; // 设置为空字符串而不是null
                }
            }

            // 使用新的JWT生成方法，包含完整用户信息
            String jwtWithUserInfo = jwtUtils.generateJwtTokenWithUserInfo(
                    pubZyxx.getEmployeeCode(),
                    pubZyxx.getEmployeeName(),
                    pubZyxx.getGsdm(),
                    pubZyxx.getBmdm(),
                    deptName,
                    pubZyxx.getKjnd(),
                    loginDTO.getBusinessDate(),
                    loginDTO.getIsCheck()
            );

            // 设置登录信息到ThreadLocal
            LoginInfo loginInfo = new LoginInfo();
            loginInfo.setEmployeeCode(pubZyxx.getEmployeeCode());
            loginInfo.setEmployeeName(pubZyxx.getEmployeeName());
            loginInfo.setCorpCode(pubZyxx.getGsdm());
            loginInfo.setDeptCode(pubZyxx.getBmdm());
            loginInfo.setDeptName(deptName);
//            loginInfo.setAccountantYear(pubZyxx.getKjnd());
            loginInfo.setAccountantYear(loginDTO.getBusinessDate().substring(0, 4));
            loginInfo.setBusiDate(loginDTO.getBusinessDate());
            loginInfo.setCzyId(pubZyxx.getEmployeeCode());
            LoginInfo.setLoginInfo(loginInfo);

            // 将用户信息存入Redis
            try {
                // 使用管道版本提高性能
                redisSessionManager.saveUserSessionWithPipeline(pubZyxx, loginDTO.getBusinessDate(), loginDTO.getIsCheck(), jwtWithUserInfo);
            } catch (Exception redisException) {
                System.err.println("Redis存储失败: " + redisException.getMessage());
                // Redis失败不影响登录流程，降级使用普通版本
                try {
                    redisSessionManager.saveUserSession(pubZyxx, loginDTO.getBusinessDate(), jwtWithUserInfo);
                } catch (Exception fallbackException) {
                    System.err.println("Redis降级存储也失败: " + fallbackException.getMessage());
                }
            }
            return Result.success("登陆成功!", jwtWithUserInfo);
        }
        return null;
    }

    /**
     * 获取客户端IP地址
     */
    private String getClientIp(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("HTTP_CLIENT_IP");
        }
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("HTTP_X_FORWARDED_FOR");
        }
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        return ip;
    }

    /**
     * 用户登出
     */
    @GetMapping(value = "loginOut")
    public Object loginOut(HttpServletRequest req, HttpServletResponse resp) {
        try {
            // 获取当前用户信息
            LoginInfo currentLoginInfo = LoginInfo.getLoginInfo();
            String employeeCode = null;
            if (currentLoginInfo != null) {
                employeeCode = currentLoginInfo.getEmployeeCode();
            }

            // 清除安全上下文
            SecurityContextHolder.clearContext();

            // 清除登录信息
            LoginInfo.loginOut();

            // 清除session信息
            HttpSession session = req.getSession(false);
            if (session != null) {
                session.invalidate();
            }

            // 清除Redis中的用户信息
            if (employeeCode != null) {
                try {
                    redisSessionManager.clearUserSession(employeeCode);
                } catch (Exception redisException) {
                    System.err.println("清理Redis失败: " + redisException.getMessage());
                }
            }

            Cookie[] cookies = req.getCookies();
            if (cookies != null) {
                for (Cookie cookie : cookies) {
                    cookie.setValue("");
                    cookie.setPath("/");
                    cookie.setMaxAge(0); // 立即过期
                    resp.addCookie(cookie);
                }
            }

            return Result.success("登出成功");
        } catch (Exception e) {
            return Result.error("登出失败");
        }
    }

    @PostMapping("/main")
    public Result getSession() {
        // 获取当前用户信息
        JSONObject loginInfo = (JSONObject) JSONObject.toJSON(LoginInfo.getLoginInfo());
        if (loginInfo != null) {
            PubZyxx userInfo = zyxxService.getUserInfo(LoginInfo.getCurrEmployeeCode());
            loginInfo.put("tel", StringUtils.isNotBlank(userInfo.getTel()) ? userInfo.getTel() : "");
            loginInfo.put("deptName", StringUtils.isNotBlank(userInfo.getBmmc()) ? userInfo.getBmmc() : "");
            loginInfo.put("email", StringUtils.isNotBlank(userInfo.getEmail()) ? userInfo.getEmail() : "");
            loginInfo.put("bmfzrdm", StringUtils.isNotBlank(userInfo.getBmfzrdm()) ? userInfo.getBmfzrdm() : "");
            loginInfo.put("bmfzrmc", StringUtils.isNotBlank(userInfo.getBmfzrmc()) ? userInfo.getBmfzrmc() : "");
            loginInfo.put("bmfzrTel", StringUtils.isNotBlank(userInfo.getBmfzrTel()) ? userInfo.getBmfzrTel(): "");
            loginInfo.put("xb", StringUtils.isNotBlank(userInfo.getXb()) ? userInfo.getXb(): "");
            loginInfo.put("systemCode", "0");
        }
        return Result.success("查询成功!", loginInfo);
    }

    /**
     * 切换会计年度
     * @param businessDate 新的业务日期，格式yyyy-MM-dd
     * @return 切换结果
     */
    @Operation(summary = "切换会计年度")
    @GetMapping("/changeKjnd/{businessDate}")
    public Result changeTime(@PathVariable String businessDate) {
        String newKjnd = businessDate.substring(0, 4);
        LambdaQueryWrapper<PubZyxx> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(PubZyxx::getEmployeeCode, LoginInfo.getCurrEmployeeCode());
        queryWrapper.eq(PubZyxx::getGsdm, LoginInfo.getCurrCorpCode());
//        queryWrapper.eq(PubZyxx::getKjnd, newKjnd);
        List<PubZyxx> pubZyxxes = zyxxService.list(queryWrapper);
        if (pubZyxxes.isEmpty()) {
            return Result.error("该用户在" + newKjnd + "年度不存在，请检查!");
        }

        PubZyxx pubZyxx = pubZyxxes.get(0);

        if (pubZyxx != null) {
            // 获取部门名称
            String deptName = null;
            if (pubZyxx.getBmdm() != null) {
                try {
                    deptName = bmxxService.getDeptNameByCode(pubZyxx.getBmdm(),LoginInfo.getCurrCorpCode(), newKjnd);
                } catch (Exception e) {
                    System.err.println("获取部门名称失败: " + e.getMessage());
                    deptName = ""; // 设置为空字符串而不是null
                }
            }

            // 使用新的JWT生成方法，包含完整用户信息
            String jwtWithUserInfo = jwtUtils.generateJwtTokenWithUserInfo(
                    pubZyxx.getEmployeeCode(),
                    pubZyxx.getEmployeeName(),
                    pubZyxx.getGsdm(),
                    pubZyxx.getBmdm(),
                    deptName,
                    newKjnd,
                    businessDate,
                    "Y"
            );

            // 设置登录信息到ThreadLocal
            LoginInfo loginInfo = new LoginInfo();
            loginInfo.setEmployeeCode(pubZyxx.getEmployeeCode());
            loginInfo.setEmployeeName(pubZyxx.getEmployeeName());
            loginInfo.setCorpCode(pubZyxx.getGsdm());
            loginInfo.setDeptCode(pubZyxx.getBmdm());
            loginInfo.setDeptName(deptName);
            loginInfo.setAccountantYear(newKjnd);
            loginInfo.setBusiDate(businessDate);
            loginInfo.setCzyId(pubZyxx.getEmployeeCode());
            LoginInfo.setLoginInfo(loginInfo);

            // 将用户信息存入Redis
            try {
                // 使用管道版本提高性能
                redisSessionManager.saveUserSessionWithPipeline(pubZyxx, businessDate, "Y", jwtWithUserInfo);
            } catch (Exception redisException) {
                System.err.println("Redis存储失败: " + redisException.getMessage());
                // Redis失败不影响登录流程，降级使用普通版本
                try {
                    redisSessionManager.saveUserSession(pubZyxx, businessDate, jwtWithUserInfo);
                } catch (Exception fallbackException) {
                    System.err.println("Redis降级存储也失败: " + fallbackException.getMessage());
                }
            }
            return Result.success("切换成功!", jwtWithUserInfo);
        }
        return Result.success("发生异常!");
    }
}
