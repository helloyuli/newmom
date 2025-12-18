package com.cnatii.mom.common.enums.product;


import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 产前会技术 节点 类型枚举
 *  节点(0:制版|1:唛架)
 * @author WangY
 * @date 2024/10/25
 */
@Getter
public enum TaskNodeEnum implements EnumMessage {

    /**
     * 待分配
     */
    ZB("制版", 0),

    /**
     * 已分配
     */
    MJ("唛架", 1);

    private final Integer code;
    private final String name;

    TaskNodeEnum(String name, Integer code) {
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
        TaskNodeEnum[] values = values();

        for (TaskNodeEnum value : values) {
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
