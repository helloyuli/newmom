package com.cnatii.mom.hanger.annotation;

import com.cnatii.mom.common.enums.hanger.ChangeType;
import com.cnatii.mom.common.enums.hanger.OperationType;

import java.lang.annotation.*;

/**
 * @author sxm
 * @describe 工序流操作日志
 * @date 2023/12/25 14:32
 **/
@Target({ElementType.PARAMETER, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface FlowLog {
    /**
     * 变更类型
     */
    ChangeType changetype() default ChangeType.SYS_UPDATE;

    /**
     * 工序流操作类型
     */
    OperationType operationType() default OperationType.LINE;
}
