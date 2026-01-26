package com.gg.grp.base.common.aop;

import cn.hutool.core.lang.Dict;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BusinessStatus;
import com.gg.grp.base.utils.JsonUtils;
import com.gg.grp.base.utils.ServletUtils;
import com.gg.grp.base.utils.SpringUtils;
import com.gg.grp.base.utils.StringUtils;
import com.gg.grp.event.model.OperLogEvent;
import com.gg.grp.system.annotation.Log;
import com.gg.grp.system.enums.BusinessType;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.validation.BindingResult;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Collection;
import java.util.Map;

/**
 * 操作日志记录处理
 *
 * @author Lion Li
 */
@Slf4j
@Aspect
@Component
public class LogAspect {

    /**
     * 排除敏感属性字段
     */
    public static final String[] EXCLUDE_PROPERTIES = { "password", "oldPassword", "newPassword", "confirmPassword" };

    /**
     * 处理完请求后执行
     *
     * @param joinPoint 切点
     */
    @AfterReturning(pointcut = "@annotation(controllerLog)", returning = "jsonResult")
    public void doAfterReturning(JoinPoint joinPoint, Log controllerLog, Object jsonResult) {
        handleLog(joinPoint, controllerLog, null, jsonResult);
    }

    /**
     * 拦截异常操作
     *
     * @param joinPoint 切点
     * @param e         异常
     */
    @AfterThrowing(value = "@annotation(controllerLog)", throwing = "e")
    public void doAfterThrowing(JoinPoint joinPoint, Log controllerLog, Exception e) {
        handleLog(joinPoint, controllerLog, e, null);
    }

    protected void handleLog(final JoinPoint joinPoint, Log controllerLog, final Exception e, Object jsonResult) {
        try {

            // *========数据库日志=========*//
            OperLogEvent operLog = new OperLogEvent();
            operLog.setStatus(BusinessStatus.SUCCESS.ordinal());
            // 请求的地址
            String ip = ServletUtils.getClientIP();
            operLog.setOperIp(ip);
            operLog.setOperUrl(StringUtils.substring(ServletUtils.getRequest().getRequestURI(), 0, 255));
            operLog.setOperName(LoginInfo.getCurrEmployeeName());

            if (e != null) {
                operLog.setStatus(BusinessStatus.FAIL.ordinal());
                operLog.setErrorMsg(StringUtils.substring(e.getMessage(), 0, 2000));
            }
            // 设置方法名称
            String className = joinPoint.getTarget().getClass().getName();
            String methodName = joinPoint.getSignature().getName();
            operLog.setMethod(className + "." + methodName + "()");
            // 设置请求方式
            operLog.setRequestMethod(ServletUtils.getRequest().getMethod());
            // 处理设置注解上的参数
            getControllerMethodDescription(joinPoint, controllerLog, operLog, jsonResult);
            // 发布事件保存数据库
            SpringUtils.context().publishEvent(operLog);
        } catch (Exception exp) {
            // 记录本地异常日志
            log.error("异常信息:{}", exp.getMessage());
            exp.printStackTrace();
        }
    }

    /**
     * 获取注解中对方法的描述信息 用于Controller层注解
     * <p>
     * 记录规则：
     * - INSERT/DELETE: 只记录请求参数（截断到2000字符），不记录返回参数
     * - UPDATE: 记录请求参数和返回参数（不截断，存储完整数据，用于分析字段变更）
     * - QUERY/OTHER等: 不记录请求和返回参数
     *
     * @param log     日志
     * @param operLog 操作日志
     * @throws Exception
     */
    public void getControllerMethodDescription(JoinPoint joinPoint, Log log, OperLogEvent operLog, Object jsonResult) throws Exception {
        // 设置action动作
        operLog.setBusinessType(log.businessType().ordinal());
        // 设置标题
        operLog.setTitle(log.title());
        // 设置操作人类别
        operLog.setOperatorType(log.operatorType().ordinal());

        BusinessType businessType = log.businessType();

        // 根据业务类型决定记录策略
        // INSERT/DELETE: 只记录请求参数（截断）
        // UPDATE: 记录请求参数和返回参数（不截断，完整存储）
        // QUERY/OTHER等: 不记录
        boolean saveRequest = businessType == BusinessType.INSERT
                || businessType == BusinessType.DELETE
                || businessType == BusinessType.UPDATE;
        boolean saveResponse = businessType == BusinessType.UPDATE;
        // UPDATE操作不截断，存储完整数据用于后续分析字段变更
        boolean needTruncate = businessType != BusinessType.UPDATE;

        // 保存请求参数
        if (saveRequest && log.isSaveRequestData()) {
            setRequestValue(joinPoint, operLog, log.excludeParamNames(), needTruncate);
        }

        // 保存返回参数
        if (saveResponse && log.isSaveResponseData() && ObjectUtil.isNotNull(jsonResult)) {
            String jsonResultStr = JsonUtils.toJsonString(jsonResult);
            // UPDATE操作不截断，保存完整返回数据
            operLog.setJsonResult(jsonResultStr);
        }
    }

    /**
     * 截断字符串，如果超过最大长度则添加省略后缀
     *
     * @param str       原始字符串
     * @param maxLength 最大长度
     * @return 截断后的字符串
     */
    private String truncateWithSuffix(String str, int maxLength) {
        if (StringUtils.isEmpty(str) || str.length() <= maxLength) {
            return str;
        }
        String suffix = "...[已截断，原长度:" + str.length() + "]";
        int truncateLength = maxLength - suffix.length();
        if (truncateLength <= 0) {
            return StringUtils.substring(str, 0, maxLength);
        }
        return StringUtils.substring(str, 0, truncateLength) + suffix;
    }

    /**
     * 获取请求的参数，放到log中
     *
     * @param operLog      操作日志
     * @param needTruncate 是否需要截断（UPDATE操作不截断）
     * @throws Exception 异常
     */
    private void setRequestValue(JoinPoint joinPoint, OperLogEvent operLog, String[] excludeParamNames, boolean needTruncate) throws Exception {
        Map<String, String> paramsMap = ServletUtils.getParamMap(ServletUtils.getRequest());
        String requestMethod = operLog.getRequestMethod();
        String params;
        if (MapUtil.isEmpty(paramsMap)
            && HttpMethod.PUT.name().equals(requestMethod) || HttpMethod.POST.name().equals(requestMethod)) {
            params = argsArrayToString(joinPoint.getArgs(), excludeParamNames);
        } else {
            MapUtil.removeAny(paramsMap, EXCLUDE_PROPERTIES);
            MapUtil.removeAny(paramsMap, excludeParamNames);
            params = JsonUtils.toJsonString(paramsMap);
        }
        // 根据业务类型决定是否截断
        if (needTruncate) {
            operLog.setOperParam(truncateWithSuffix(params, 2000));
        } else {
            // UPDATE操作不截断，保存完整请求参数
            operLog.setOperParam(params);
        }
    }

    /**
     * 参数拼装
     */
    private String argsArrayToString(Object[] paramsArray, String[] excludeParamNames) {
        StringBuilder params = new StringBuilder();
        if (paramsArray != null && paramsArray.length > 0) {
            for (Object o : paramsArray) {
                if (ObjectUtil.isNotNull(o) && !isFilterObject(o)) {
                    try {
                        String str = JsonUtils.toJsonString(o);
                        Dict dict = JsonUtils.parseMap(str);
                        if (MapUtil.isNotEmpty(dict)) {
                            MapUtil.removeAny(dict, EXCLUDE_PROPERTIES);
                            MapUtil.removeAny(dict, excludeParamNames);
                            str = JsonUtils.toJsonString(dict);
                        }
                        params.append(str).append(" ");
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        return params.toString().trim();
    }

    /**
     * 判断是否需要过滤的对象。
     *
     * @param o 对象信息。
     * @return 如果是需要过滤的对象，则返回true；否则返回false。
     */
    @SuppressWarnings("rawtypes")
    public boolean isFilterObject(final Object o) {
        Class<?> clazz = o.getClass();
        if (clazz.isArray()) {
            return clazz.getComponentType().isAssignableFrom(MultipartFile.class);
        } else if (Collection.class.isAssignableFrom(clazz)) {
            Collection collection = (Collection) o;
            for (Object value : collection) {
                return value instanceof MultipartFile;
            }
        } else if (Map.class.isAssignableFrom(clazz)) {
            Map map = (Map) o;
            for (Object value : map.entrySet()) {
                Map.Entry entry = (Map.Entry) value;
                return entry.getValue() instanceof MultipartFile;
            }
        }
        return o instanceof MultipartFile || o instanceof HttpServletRequest || o instanceof HttpServletResponse
            || o instanceof BindingResult;
    }
}
