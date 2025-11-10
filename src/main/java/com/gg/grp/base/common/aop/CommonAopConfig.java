package com.gg.grp.base.common.aop;

import com.alibaba.fastjson.JSONArray;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.StringTool;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.stereotype.Component;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.DefaultTransactionDefinition;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Arrays;
import java.util.Collections;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Aspect
@Component
public class CommonAopConfig {

    @Autowired
    private DataSourceTransactionManager transactionManager;

    @Pointcut(value = "execution(* com.gg.grp.*.controller.*.*(..))")
    public void transactionalCut(){};

    @Around("transactionalCut()")
    public Object commitAround(ProceedingJoinPoint joinPoint){
        String requestURI = logInfo(joinPoint);
        DefaultTransactionDefinition transactionDefinition  = new DefaultTransactionDefinition();
        //开启事务(隔离级别为新建事务)
        transactionDefinition.setPropagationBehavior(DefaultTransactionDefinition.PROPAGATION_REQUIRED);
        TransactionStatus transactionStatus = transactionManager.getTransaction(transactionDefinition);
        Object result;
        try{
            result = joinPoint.proceed(joinPoint.getArgs());
            transactionManager.commit(transactionStatus);
        } catch (Throwable e){
            //异常回滚
            transactionManager.rollback(transactionStatus);
            log.error("请求：request:"+requestURI+" 失败。。failed..",  e);
            throw new GlobalException(500, e.getMessage());
        }
        log.info("请求：request:{} 完成。。completed..", requestURI);
        return result;
    }

    /**
     * 日志信息整理
     * @param joinPoint 请求参数
     * @return 请求的uri
     */
    private String logInfo(ProceedingJoinPoint joinPoint) {
        try {
            ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            HttpServletRequest request = attributes.getRequest();
            String remoteAddr = request.getRemoteAddr();
            String remoteHost = request.getRemoteHost();
            String requestURI = request.getRequestURI();
            UUID uuid = UUID.randomUUID();
            String uuidString = uuid.toString().replace("-", "");
            Thread.currentThread().setName(uuidString);
            Object[] args = joinPoint.getArgs();
            if (null != LoginInfo.getLoginInfo()) {
                String gsdm = LoginInfo.getCurrCorpCode();
                String kjnd = LoginInfo.getCurrBusiDate();
                String zy = StringTool.getMergeString(LoginInfo.getCurrEmployeeCode(),
                        LoginInfo.getCurrEmployeeName());
                String loginInfo = gsdm + " " + kjnd + zy;
                JSONArray argsJson = new JSONArray(Collections
                        .singletonList(Arrays.stream(args)
                                .filter(arg -> (!(arg instanceof HttpServletResponse
                                        || arg instanceof HttpServletRequest)))
                                .collect(Collectors.toList())));
                log.info("{}的{}用户：user:[{}] 使用事务：use transaction:[{}] 请求：request:{} 接到参数：{}",
                        remoteAddr, remoteHost, loginInfo, uuidString, requestURI, argsJson);
            }
            return requestURI;
        }catch (Exception e){
            log.warn("请求信息获取异常", e);
            return "";
        }
    }
}
