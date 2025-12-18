package com.cnatii.mom.account.aop;

import cn.hutool.core.util.ObjectUtil;
import com.cnatii.mom.account.AccountConstant;
import com.cnatii.mom.account.annotation.EncryptedField;
import com.cnatii.mom.account.annotation.EncryptedTable;
import com.cnatii.mom.account.config.SecretConfig;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.binding.MapperMethod;
import org.apache.ibatis.executor.parameter.ParameterHandler;
import org.apache.ibatis.plugin.Interceptor;
import org.apache.ibatis.plugin.Intercepts;
import org.apache.ibatis.plugin.Invocation;
import org.apache.ibatis.plugin.Signature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.AnnotationUtils;
import org.springframework.stereotype.Component;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.util.HashSet;
import java.util.Objects;

/**
 * The type Encrypt interceptor.
 *
 * @className: EncryptInterceptor
 * @description: 数据库字段加密拦截器
 * @author: laiweifeng
 * @date: 2024 /9/9
 */
@Intercepts({
        @Signature(type = ParameterHandler.class, method = "setParameters", args = PreparedStatement.class)
})
@Slf4j
@Component
public class EncryptInterceptor implements Interceptor {


    @Autowired
    private SecretConfig secretConfig;

    /**
     * 获取参数对象方法名称
     */
    private final static String GET_PARAMETER_OBJECT = "getParameterObject";

    @Override
    public Object intercept(Invocation invocation) throws Throwable {
        //拦截 ParameterHandler 的 setParameters 方法 动态设置参数
        if (invocation.getTarget() instanceof ParameterHandler parameterHandler) {
            // 反射获取 参数方法
            Class<? extends ParameterHandler> aClass = parameterHandler.getClass();
            Method getParameterObject = aClass.getDeclaredMethod(GET_PARAMETER_OBJECT);
            Object parameterObject = getParameterObject.invoke(parameterHandler);

            if (Objects.nonNull(parameterObject)) {
                //mybatis-plus 框架默认多参数
                if (parameterObject instanceof MapperMethod.ParamMap) {
                    MapperMethod.ParamMap paramMap = (MapperMethod.ParamMap) parameterObject;
                    //避免相同的key重复执行，使用set对象记录堆栈地址
                    HashSet<Integer> stackSet = new HashSet<>();
                    for (Object key : paramMap.keySet()) {
                        //需要使用hashcode判断，equals()方法可能被重写。
                        if (stackSet.add(System.identityHashCode(paramMap.get(key)))) {
                            doEncrypt(paramMap.get(key));
                        }
                    }
                } else {

                    doEncrypt(parameterObject);
                }
            }
        }
        return invocation.proceed();

    }


    private void doEncrypt(Object parameterObject) throws Exception {
        if (ObjectUtil.isEmpty(parameterObject)) {
            return;
        }
        // 获取传入对象的类信息
        Class<?> parameterObjectClass = parameterObject.getClass();
        // 尝试查找该类上的@EncryptedTable注解
        EncryptedTable encryptDecryptClass = AnnotationUtils.findAnnotation(parameterObjectClass, EncryptedTable.class);
        if (Objects.nonNull(encryptDecryptClass)) {
            // 获取类中所有声明的字段
            Field[] declaredFields = parameterObjectClass.getDeclaredFields();
            // 对所有字段进行加密处理
            encrypt(declaredFields, parameterObject);
        }
    }

    /**
     * Encrypt t.
     *
     * @param <T>             the type parameter
     * @param declaredFields  the declared fields
     * @param parameterObject the parameter object
     * @throws Exception the exception
     */
    public <T> void encrypt(Field[] declaredFields, T parameterObject) throws Exception {
        for (Field field : declaredFields) {
            EncryptedField annotation = field.getAnnotation(EncryptedField.class);
            if (Objects.isNull(annotation)) {
                continue;
            }
            encrypt(field, parameterObject);
        }
    }

    /**
     * Encrypt t.
     *
     * @param <T>             the type parameter
     * @param field           the field
     * @param parameterObject the parameter object
     * @throws Exception the exception
     */
    public <T> void encrypt(Field field, T parameterObject) throws Exception {
        field.setAccessible(true);
        Object object = field.get(parameterObject);
        if (object instanceof BigDecimal value) {
            long longValue = value.movePointRight(4).subtract(BigDecimal.valueOf(Integer.MAX_VALUE >> 3)).longValue();
            field.set(parameterObject, BigDecimal.valueOf(longValue));
        } else if (object instanceof Integer) {

        } else if (object instanceof Long) {

        } else if (object instanceof String value) {
            //定制String类型的加密算法
            if (!value.startsWith(AccountConstant.AES_ENCRYPTED_PREFIX)) {
                String encrypt = encrypt(com.cnatii.mom.common.core.utils.AesUtil.encryptAes(value, secretConfig.getAesKey()));
                field.set(parameterObject, encrypt);
            }
        }
    }

    private String encrypt(String data) {
        // 加密逻辑
        return AccountConstant.AES_ENCRYPTED_PREFIX + data; // 示例加密方法
    }
}
