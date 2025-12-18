package com.cnatii.mom.account.annotation;

import java.lang.annotation.*;

/**
 * @className: EncryptedField
 * @description: 加密字段注解  配合EncryptedTable 组合使用
 * @author: laiweifeng
 * @date: 2024/9/9
 **/
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@Documented
public  @interface EncryptedField {
}
