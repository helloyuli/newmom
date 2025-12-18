package com.cnatii.mom.common.enums.wms;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 松布状态   松布状态(0:未松布 1:已松布 2:未完成)
 *
 * @author lfh
 * @date 2024 /04/16 15:30
 */
@Getter
public enum RelaxClothStatus implements EnumMessage {

    /**
     * Not pack cloth status relax cloth status.
     */
    NOT_PACK_CLOTH_STATUS("未松布", 0),
    /**
     * Yes pack cloth status relax cloth status.
     */
    YES_PACK_CLOTH_STATUS("已松布", 1),
    /**
     * Not complete pack cloth status relax cloth status.
     */
    NOT_COMPLETE_PACK_CLOTH_STATUS("未完成", 2);
    private final Integer code;
    private final String name;

    RelaxClothStatus(String name, Integer code) {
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
        RelaxClothStatus[] values = values();

        for (RelaxClothStatus data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
            }
        }
        return null;
    }

    /**
     * 获取枚举值
     *
     * @return {@link String}
     */
    @Override
    public String getValue() {
        return String.valueOf(this.code);
    }

    /**
     * 获取枚举描述
     *
     * @return {@link String}
     */
    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    /**
     * 获取枚举描述
     *
     * @return {@link String}
     */
    @Override
    public String buildName() {
        return this.name;
    }
}
