package com.cnatii.mom.account.aop;

import com.cnatii.mom.account.AccountConstant;
import com.cnatii.mom.account.annotation.EncryptedField;
import com.cnatii.mom.account.annotation.EncryptedTable;
import com.cnatii.mom.account.config.SecretConfig;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.executor.resultset.ResultSetHandler;
import org.apache.ibatis.plugin.Interceptor;
import org.apache.ibatis.plugin.Intercepts;
import org.apache.ibatis.plugin.Invocation;
import org.apache.ibatis.plugin.Signature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.AnnotationUtils;
import org.springframework.stereotype.Component;

import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Objects;

/**
 * The type Decrypt interceptor.
 *
 * @className: DecryptInterceptor
 * @description: 解密拦截器
 * @author: laiweifeng
 * @date: 2024 /9/9
 */
@Intercepts({
        @Signature(type = ResultSetHandler.class, method = "handleResultSets", args = {Statement.class})
})
@Slf4j
@Component
public class DecryptInterceptor implements Interceptor {


    @Autowired
    private SecretConfig secretConfig;


    @Override
    public Object intercept(Invocation invocation) throws Throwable {
        Object resultObject = invocation.proceed();
        if (Objects.isNull(resultObject)) {
            return null;
        }
        // 未开启脱敏直接返回结果
        if (resultObject instanceof ArrayList) {
            //基于selectList
            ArrayList resultList = (ArrayList) resultObject;
            if (!resultList.isEmpty() && needToDecrypt(resultList.get(0))) {
                for (Object result : resultList) {
                    //逐一解密
                    decrypt(result);
                }
            }
        } else if (needToDecrypt(resultObject)) {
            //基于selectOne

            decrypt(resultObject);
        }
        return resultObject;

    }

    /**
     * Decrypt t.
     *
     * @param <T>    the type parameter
     * @param result the result
     * @throws IllegalAccessException the illegal access exception
     */
    public <T> void decrypt(T result) throws IllegalAccessException {
        Class<?> parameterObjectClass = result.getClass();
        Field[] declaredFields = parameterObjectClass.getDeclaredFields();
        decrypt(declaredFields, result);
    }

    /**
     * Decrypt.
     *
     * @param declaredFields the declared fields
     * @param result         the result
     * @throws IllegalAccessException the illegal access exception
     */
    public void decrypt(Field[] declaredFields, Object result) throws IllegalAccessException {
        for (Field field : declaredFields) {
            EncryptedField annotation = field.getAnnotation(EncryptedField.class);
            if (Objects.isNull(annotation)) {
                continue;
            }
            decrypt(field, result);
        }
    }

    /**
     * 单个field解密方法
     *
     * @param field  the field
     * @param result the result
     * @throws IllegalAccessException the illegal access exception
     */
    public void decrypt(Field field, Object result) throws IllegalAccessException {
        field.setAccessible(true);
        Object object = field.get(result);
        if (object instanceof BigDecimal value) {
            double doubleValue = value.add(BigDecimal.valueOf(Integer.MAX_VALUE >> 3)).movePointLeft(4).doubleValue();
            field.set(result, BigDecimal.valueOf(doubleValue));
        } else if (object instanceof Integer) {

        } else if (object instanceof Long) {

        } else if (object instanceof String value) {
            //定制String类型的解密算法
            //对注解的字段进行逐一解密
            String decryptStr = value;


            try {
                if (value.startsWith(AccountConstant.AES_ENCRYPTED_PREFIX)) {
                    value = value.substring(AccountConstant.AES_ENCRYPTED_PREFIX.length());
                }
                decryptStr = com.cnatii.mom.common.core.utils.AesUtil.decryptAes(value, secretConfig.getAesKey());

            } catch (Exception e) {
                decryptStr = value;
                log.warn("解密失败，返回原始数据");
            }
            field.set(result, decryptStr);
        }
    }


    private boolean needToDecrypt(Object object) {
        if (object == null) {
            return false;
        }
        Class<?> objectClass = object.getClass();
        EncryptedTable sensitiveData = AnnotationUtils.findAnnotation(objectClass, EncryptedTable.class);
        return Objects.nonNull(sensitiveData);
    }


}
