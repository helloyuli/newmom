package com.cnatii.mom.common.enums.data;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 针梭织类型(针织-01 梭织-02)
 *
 * @author lfh
 * @date 2024/05/23
 */
@Getter
public enum FabricType implements EnumMessage {


    /**
     * 针织
     */
    ZZ01("针织", "01"),
    /**
     * 梭织
     */
    SZ02("梭织", "02"),
    /**
     * 机绗
     */
    XJ03("机绗", "3"),
    /**
     * 捆条
     */
    XJ04("捆", "4");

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
    FabricType(String name, String code) {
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
        FabricType[] values = values();

        for (FabricType materialType : values) {
            if (materialType.getCode().equals(code)) {
                return materialType.getName();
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
