package com.cnatii.mom.common.enums.third;

import lombok.Getter;

/**
 * XXLJobTask
 *
 * @author fyname
 * @date 2025/08/08
 */
@Getter
public enum XXLJobTask {

    /**
     * 长汀上传车缝报工到工资系统
     */
    CHANGTINGWAGEDAILYOUTPUTBYHANGERJOBHANDLER("ChangTingWageDailyOutputByHangerJobHandler", "长汀上传车缝报工到工资系统");

    /**
     * 枚举值
     */
    private final String code;

    /**
     * 枚举描述
     */
    private final String value;

    /**
     * 构造方法
     *
     * @param code  枚举值
     * @param value 枚举描述
     */
    XXLJobTask(String code, String value) {
        this.code = code;
        this.value = value;
    }

}
