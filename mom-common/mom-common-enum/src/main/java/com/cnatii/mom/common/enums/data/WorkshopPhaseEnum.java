package com.cnatii.mom.common.enums.data;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 客商类型(客户-001、供应商-002)
 *
 * @author zhuangwj
 * @date 2023/10/20
 */
@Getter
public enum WorkshopPhaseEnum implements EnumMessage {

    /**
     * 配套
     */
    CUSTOM(/*"配套"*/ "配套", 0),

    /**
     * 车缝生产
     */
    SUPPLIER(/*"车缝生产"*/ "车缝生产", 1),

    /**
     * 产前准备
     */
    SETOUT(/*"产前准备"*/"产前准备", 2);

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
    WorkshopPhaseEnum(String name, Integer code) {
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
        WorkshopPhaseEnum[] values = values();

        for (WorkshopPhaseEnum materialType : values) {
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
