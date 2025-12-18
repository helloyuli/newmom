package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 回传SAP使用的尺码类型code
 *
 * @author lfh
 * @date 2025/05/21
 */
@Getter
public enum KvgrSizeType implements EnumMessage {
    /**
     * 大货
     */
    SIZE_DH("大货", "01"),
    /**
     * 童装
     */
    SIZE_TZ("童装", "02"),
    /**
     * A+
     */
    SIZE_APLUS("A+", "03"),
    /**
     * 斐乐
     */
    SIZE_FL("斐乐", "04"),
    /**
     * 赞助
     */
    SIZE_ZZ("赞助", "05"),
    /**
     * 小笑牛
     */
    SIZE_XXN("小笑牛", "06");

    /**
     * 代码
     */
    private final String code;
    /**
     * 名称
     */
    private final String name;

    /**
     * 订单类型
     *
     * @param name 名称
     * @param code 代码
     */
    KvgrSizeType(String name, String code) {
        this.code = code;
        this.name = name;
    }

    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(String code) {
        KvgrSizeType[] values = values();

        for (KvgrSizeType orderType : values) {
            if (orderType.getCode().equals(code)) {
                return orderType.getName();
            }
        }
        return null;
    }

    /**
     * 通过name返回Code
     *
     * @param name 代码
     * @return {@link String}
     */
    public static String getCodeByName(String name) {
        KvgrSizeType[] values = values();

        for (KvgrSizeType orderType : values) {
            if (orderType.getName().equals(name)) {
                return orderType.getCode();
            }
        }
        return null;
    }

    /**
     * 获取code
     * @return {@link String}
     */
    @Override
    public String getValue() {
        return this.code;
    }

    /**
     * 目前不用
     * @return {@link String}
     */
    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    /**
     * 目前不用
     * @return {@link String}
     */
    @Override
    public String buildName() {
        return this.name;
    }
}
