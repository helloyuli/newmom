package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 默认进程配置
 *
 * @author WangY
 * @date 2025/03/12
 */
@Getter
public enum DefaultProcessConfig implements EnumMessage {
    /**
     * 开发打样
     */
    DEVELOPMENT_SAMPLE("开发打样", "1"),
    /**
     * 内检
     */
    INTERNAL_CHECK("内检", "2")
    ;

    private final String code;
    private final String name;

    DefaultProcessConfig(String name, String code) {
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
        DefaultProcessConfig[] values = values();

        for (DefaultProcessConfig data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
            }
        }
        return null;
    }


    /**
     * 传入的元素是否在枚举中包含
     *
     * @param name 名称
     * @return boolean boolean
     */
    public static boolean contains(String name) {
        DefaultProcessConfig[] values = values();

        for (DefaultProcessConfig data : values) {
            if (data.getName().equals(name)) {
                return true;
            }
        }
        return false;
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
