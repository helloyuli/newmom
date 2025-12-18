package com.cnatii.mom.common.enums.product;


import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 产前会技术 任务 类型枚举
 *  任务状态(0:待分配|1:已分配|2:已完成)
 * @author WangY
 * @date 2024/10/25
 */
@Getter
public enum TaskStatusEnum implements EnumMessage {

    /**
     * 待分配
     */
    TO_BE_ASSIGNED("待分配", 0),

    /**
     * 已分配
     */
    ASSIGNED("已分配", 1),

    /**
     * 已完成
     */
    COMPLETED("已完成", 2);

    private final Integer code;
    private final String name;

    TaskStatusEnum(String name, Integer code) {
        this.code = code;
        this.name = name;
    }

    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(Integer code) {
        TaskStatusEnum[] values = values();

        for (TaskStatusEnum value : values) {
            if (value.getCode().equals(code)) {
                return value.getName();
            }
        }
        return null;
    }

    @Override
    public String getValue() {
        return String.valueOf(this.code);
    }

    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    @Override
    public String buildName() {
        return this.name;
    }

}
