package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 回传SAP使用的订单品牌code
 *
 * @author lfh
 * @date 2025/05/21
 */
@Getter
public enum KvgrBrandType implements EnumMessage {


    /**
     * ANTA
     */
    ANTA("ANTA", "1"),
    /**
     * ANTA_KIDS
     */
    ANTA_KIDS("ANTA KIDS", "2"),
    /**
     * FLIA
     */
    FLIA("FLIA", "3"),
    /**
     * FILA_KIDS
     */
    FILA_KIDS("FILA KIDS", "4"),
    /**
     * ANTA_PLUS
     */
    ANTA_PLUS("ANTA PLUS", "5"),
    /**
     * SPRANDI
     */
    SPRANDI("Sprandi", "6"),
    /**
     * KINGKOW
     */
    KINGKOW("Kingkow", "7"),
    /**
     * 电商
     */
    KVGRBRAND_DS("电商", "8"),
    /**
     * 赞助
     */
    KVGRBRAND_ZZ("赞助", "9"),
    /**
     * 团购
     */
    KVGRBRAND_TG("团购", "A");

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
    KvgrBrandType(String name, String code) {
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
        KvgrBrandType[] values = values();

        for (KvgrBrandType orderType : values) {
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
        KvgrBrandType[] values = values();

        for (KvgrBrandType orderType : values) {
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
