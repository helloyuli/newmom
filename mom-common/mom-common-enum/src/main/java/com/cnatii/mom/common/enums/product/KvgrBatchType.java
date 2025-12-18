package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 回传SAP使用的订单批次code
 *
 * @author lfh
 * @date 2025/05/21
 */
@Getter
public enum KvgrBatchType implements EnumMessage {


    /**
     * 预订单
     */
    KVGR_BATCH_YDD("预订单", "10"),
    /**
     * 初订单
     */
    KVGR_BATCH_CDD("初订单", "20"),
    /**
     * 正式单
     */
    KVGR_BATCH_ZZD("正式单", "30");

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
    KvgrBatchType(String name, String code) {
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
        KvgrBatchType[] values = values();

        for (KvgrBatchType orderType : values) {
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
        KvgrBatchType[] values = values();

        for (KvgrBatchType orderType : values) {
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
