package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 订单材料明细的订单状态  状态(0:待采购 1；已通过)
 *
 * @author lfh
 * @date 2024 /05/10 15:30
 */
@Getter
public enum DetailStatusEnum implements EnumMessage {

    /**
     * To be purchased detail status enum.
     */
    TO_BE_PURCHASED("待采购", (byte) 0),
    /**
     * Order pass detail status enum.
     */
    ORDER_PASS("已采购", (byte) 1);

    /**
     * 代码
     */
    private final Byte code;

    /**
     * 名称
     */
    private final String name;

    /**
     * 构造方法
     *
     * @param name 名称
     * @param code 代码
     */
    DetailStatusEnum(String name, Byte code) {
        this.code = code;
        this.name = name;
    }

    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(Byte code) {
        DetailStatusEnum[] values = values();

        for (DetailStatusEnum data : values) {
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
     * 构建代码
     *
     * @return {@link String}
     */
    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    /**
     * 构建名称
     *
     * @return {@link String}
     */
    @Override
    public String buildName() {
        return this.name;
    }
}
