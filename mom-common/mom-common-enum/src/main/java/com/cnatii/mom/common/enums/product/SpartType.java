package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 销售组织类型
 *
 * @author lfh
 * @date 2025/05/21
 */
@Getter
public enum SpartType implements EnumMessage {


    /**
     * 产品组
     */
    SPART_CPZ("产品组", "01"),
    /**
     * 通用
     */
    SPART_TY("通用", "10"),
    /**
     * 服装
     */
    SPART_FZ("服装", "20"),
    /**
     * 服材
     */
    SPART_FC("服材", "70"),
    /**
     * 其他
     */
    SPART_QT("其他", "90");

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
    SpartType(String name, String code) {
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
        SpartType[] values = values();

        for (SpartType orderType : values) {
            if (orderType.getCode().equals(code)) {
                return orderType.getName();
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
