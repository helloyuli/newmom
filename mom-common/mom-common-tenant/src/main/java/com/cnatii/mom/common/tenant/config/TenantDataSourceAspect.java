package com.cnatii.mom.common.tenant.config;

import cn.hutool.core.util.StrUtil;
import com.baomidou.dynamic.datasource.toolkit.DynamicDataSourceContextHolder;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.enums.common.TenantDataSource;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.tenant.annotation.DefaultTenant;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.lang.reflect.Method;

/**
 * 租户数据源方面
 *
 * @author WangY
 * @date 2025/05/18
 */
@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class TenantDataSourceAspect {
    // 切入点：所有Controller方法
    @Pointcut("within(@org.springframework.stereotype.Controller *) || " +
            "within(@org.springframework.web.bind.annotation.RestController *)")
    public void controllerPointcut() {
        //租户拦截所有请求做数据源切换
    }

    @Around("controllerPointcut()")
    public Object aroundController(ProceedingJoinPoint joinPoint) throws Throwable {
        // 获取当前请求
        HttpServletRequest request = ((ServletRequestAttributes)
                RequestContextHolder.currentRequestAttributes()).getRequest();
        String tenantId = LoginHelper.getTenantId();
        //如果是feign接口，这里租户号没法从缓存中获取，只能从请求头里面获取
        if (StrUtil.isBlank(tenantId)) {
            tenantId = request.getHeader(GlobalConstants.JOB_TENANT_ID);
        }
        //如果是第三方接口，这里租户号没法从缓存中获取，只能从请求头里面获取
        if (StrUtil.isBlank(tenantId)) {
            tenantId = request.getHeader(GlobalConstants.THIRD_TENANT_ID);
        }
        if (StrUtil.isBlank(tenantId)) {
            tenantId = resolveDefaultTenant(joinPoint);
            request.setAttribute(GlobalConstants.DEFAULT_TENANT_ID, tenantId);
        }

        try {
            // 设置租户上下文
            if (StrUtil.isNotBlank(tenantId)) {
                String dataCode = TenantDataSource.getCodeByTenantId(tenantId);
                // 切换数据源（格式: tenant_ + 租户ID）
                DynamicDataSourceContextHolder.push(dataCode);
            }

            // 执行原方法
            return joinPoint.proceed();

        } finally {
            // 清理上下文
            DynamicDataSourceContextHolder.clear();
        }
    }

    /**
     * 从@DefaultTenant注解中解析租户ID
     * 优先级：方法级注解 > 类级注解
     *
     * @param joinPoint 切点
     * @return 租户ID，如果注解中未指定则返回null
     */
    private String resolveDefaultTenant(ProceedingJoinPoint joinPoint) {
        try {
            // 获取目标类和方法
            Class<?> targetClass = joinPoint.getTarget().getClass();
            Method targetMethod = getDeclaredMethod(targetClass, joinPoint.getSignature().getName());

            // 1. 先检查方法级注解
            if (targetMethod != null) {
                DefaultTenant methodAnnotation = targetMethod.getAnnotation(DefaultTenant.class);
                if (methodAnnotation != null && methodAnnotation.value() != null) {
                    String tenantCode = methodAnnotation.value().getCode();
                    log.debug("使用方法级@DefaultTenant注解 - tenantCode: {}", tenantCode);
                    return tenantCode;
                }
            }

            // 2. 再检查类级注解
            DefaultTenant classAnnotation = targetClass.getAnnotation(DefaultTenant.class);
            if (classAnnotation != null && classAnnotation.value() != null) {
                String tenantCode = classAnnotation.value().getCode();
                log.debug("使用类级@DefaultTenant注解 - tenantCode: {}", tenantCode);
                return tenantCode;
            }

        } catch (Exception e) {
            log.warn("解析@DefaultTenant注解失败", e);
        }

        return null;
    }

    /**
     * 获取类或其父类中声明的指定方法
     *
     * @param clazz      类
     * @param methodName 方法名
     * @return 方法对象，如果未找到返回null
     */
    private Method getDeclaredMethod(Class<?> clazz, String methodName) {
        while (clazz != null && clazz != Object.class) {
            try {
                return clazz.getDeclaredMethod(methodName);
            } catch (NoSuchMethodException e) {
                // 继续在父类中查找
                clazz = clazz.getSuperclass();
            }
        }
        return null;
    }

}