package com.cnatii.mom.account.annotation;

import java.lang.annotation.*;

/**
 * The interface Sensitive.
 *
 * @className: Sensitive
 * @description: 脱敏
 * @author: laiweifeng
 * @date: 2024 /9/9
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@Documented
public  @interface Sensitive {
    /**
     * Type sensitive type.
     *
     * @return the sensitive type
     */
    SensitiveType type();

    /**
     * The enum Sensitive type.
     */
    enum SensitiveType {
        /**
         * Mobile sensitive type.
         */
        MOBILE,
        /**
         * Email sensitive type.
         */
        EMAIL,
        /**
         * Id card sensitive type.
         */
        ID_CARD
        ,
        /**
         * 通用脱敏，前3后3显示
         */
        GENERAL
    }
}

