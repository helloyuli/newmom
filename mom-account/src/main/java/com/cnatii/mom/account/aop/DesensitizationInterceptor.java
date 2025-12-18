package com.cnatii.mom.account.aop;

import cn.hutool.core.util.DesensitizedUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.cnatii.mom.account.annotation.Sensitive;
import com.cnatii.mom.common.core.http.RestResult;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;

/**
 * The type Desensitization interceptor.
 *
 * @className: DesensitizationInterceptor
 * @description: 脱敏拦截器
 * @author: laiweifeng
 * @date: 2024 /9/9
 */
@Aspect
@Component
@Slf4j
public class DesensitizationInterceptor {
    /**
     * Around advice object.
     *
     * @param joinPoint the join point
     * @return the object
     * @throws Throwable the throwable
     */
    @Around("execution(* com.cnatii.mom.account.controller..*(..))")
    public Object aroundAdvice(ProceedingJoinPoint joinPoint) throws Throwable {
        Object result = joinPoint.proceed();
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();

        // 获取返回值类型
        Class<?> returnType = method.getReturnType();

        if (result instanceof RestResult) {
            desensitizeRestResponse((RestResult<?>) result);
        } else if (returnType != null && Collection.class.isAssignableFrom(returnType)) {
            desensitizeCollection((Collection<?>) result);
        } else {
            desensitize(result);
        }
        return result;
    }

    private void desensitizeRestResponse(RestResult<?> response) {
        Object responseBody = response.getBody();
        if (responseBody instanceof IPage) {
            IPage<?> iPage = (IPage<?>) responseBody;
            iPage.getRecords().forEach(this::desensitize);
        } else if (responseBody instanceof Collection) {
            desensitizeCollection((Collection<?>) responseBody);
        } else {
            desensitize(responseBody);
        }
    }

    /**
     * 脱敏处理
     *
     * @param obj
     */
    private void desensitize(Object obj) {
        if (obj == null) {
            return;
        }
        // 使用反射获取字段并进行脱敏处理
        Field[] fields = obj.getClass().getDeclaredFields();
        for (Field field : fields) {
            if (field.isAnnotationPresent(Sensitive.class)) {
                Sensitive sensitive = field.getAnnotation(Sensitive.class);
                field.setAccessible(true);
                try {
                    String value = (String) field.get(obj);
                    if (value != null) {
                        field.set(obj, desensitizeValue(value, sensitive.type()));
                    }
                } catch (IllegalAccessException e) {
                    log.error("脱敏处理失败", e);
                }
            }
        }
    }


    private void desensitizeCollection(Collection<?> collection) {
        if (collection == null) {
            return;
        }
        collection.forEach(this::desensitize);
    }

    private String desensitizeValue(String value, Sensitive.SensitiveType type) {
        switch (type) {
            case MOBILE:
                return DesensitizedUtil.mobilePhone(value);
            case EMAIL:
                return DesensitizedUtil.email(value);
            case ID_CARD:
                return DesensitizedUtil.idCardNum(value, 1, 2);
            case GENERAL:
                return desensitize(value, 4, 3);
            default:
                return value;
        }
    }

    public static String desensitize(String value, int prefixLen, int suffixLen) {
        if (value == null || value.length() <= prefixLen + suffixLen) {
            return value;
        }
        return value.substring(0, prefixLen) +
                "*".repeat(Math.max(0, value.length() - prefixLen - suffixLen)) +
                value.substring(value.length() - suffixLen);
    }
}
