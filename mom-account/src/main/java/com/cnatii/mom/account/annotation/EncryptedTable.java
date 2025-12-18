package com.cnatii.mom.account.annotation;

import java.lang.annotation.*;

/**
 * @className: EncryptedField
 * @description: 加密实体注解 配合EncryptedField 组合使用
 * @author: laiweifeng
 * @date: 2024/9/9
 **/
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@Documented
public  @interface EncryptedTable {
}
