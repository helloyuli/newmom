package com.cnatii.mom.common.enums.data;

import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 面辅料类型(面料-ZF01、辅料-ZF02)
 *
 * @author WangY
 * @date 2023/09/14
 */
@Getter
public enum MaterialType implements EnumMessage {
    /**
     * 面料
     */
    ZF01("面料", "ZF01"),

    /**
     * 辅料
     */
    ZF02("辅料", "ZF02");

    /**
     * 代码
     */
    private final String code;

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
    MaterialType(String name, String code) {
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
        if (StrUtil.isBlank( code)){
            return null;
        }
        MaterialType[] values = values();

        for (MaterialType materialType : values) {
            if (materialType.getCode().equals(code)) {
                return materialType.getName();
            }
        }
        return null;
    }

    /**
     * 通过name返回Code
     *
     * @param name 名称
     * @return {@link String}
     */
    public static String getCodeByName(String name) {
        if (StrUtil.isBlank( name)){
            return null;
        }
        MaterialType[] values = values();

        for (MaterialType materialType : values) {
            if (materialType.getName().equals(name)) {
                return materialType.getCode();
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
        return this.code;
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
