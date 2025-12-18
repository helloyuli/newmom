package com.cnatii.mom.common.enums.hanger;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 产线车间类型枚举
 *
 * @author lfh
 * @date 2024/14/08
 */
@Getter
public enum WorkKanBanType implements EnumMessage {

    /**
     * 车间
     */
    ALL_WORK("车间", 0),

    /**
     * A区
     */
    A_WORK("A区", 1),

    /**
     * B区
     */
    B_WORK("B区", 2),

    /**
     * C区
     */
    C_WORK("C区", 3);

    /**
     * 代码
     */
    private final Integer code;

    /**
     * 名称
     */
    private final String name;

    /**
     * 构造
     *
     * @param name 名称
     * @param code 代码
     */
    WorkKanBanType(String name, Integer code) {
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
        WorkKanBanType[] values = values();

        for (WorkKanBanType data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
            }
        }
        return null;
    }

    /**
     * 获取值
     *
     * @return {@link String}
     */
    @Override
    public String getValue() {
        return String.valueOf(this.code);
    }

    /**
     * 获取名称
     *
     * @return {@link String}
     */
    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    /**
     * 获取名称
     *
     * @return {@link String}
     */
    @Override
    public String buildName() {
        return this.name;
    }
}
