package com.cnatii.mom.common.enums.pdm;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 样衣库存状态
 */
@Getter
public enum StockStatus implements EnumMessage {
    /**
     * 入库
     */
    STOCK("入库", 1),

    /**
     * 出库
     */
    OUTBOUND("出库", 2),

    /**
     * 借出
     */
    LEND("借出", 3),

    /**
     * 归还
     */
    RETURN("归还", 4),

    /**
     * BoxIn stock status.
     */
    BOXIN("装箱", 5),

    /**
     * Scrap stock status.
     */
    SCRAP("报废", 6),

    /**
     * 移库
     */
    MOVING("移库", 7),

    /**
     * 归还中
     */
    RETURNING("归还中", 8);

    private final Integer code;

    /**
     * 状态名称
     */
    private final String name;

    /**
     * 构造方法
     *
     * @param name 名称
     * @param code 代码
     */
    StockStatus(String name, Integer code) {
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
        StockStatus[] values = values();

        for (StockStatus data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
            }
        }
        return null;
    }
    public static StockStatus getByCode(Integer code) {
        for (StockStatus status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }

    /**
     * 获取code
     *
     * @return {@link String}
     */
    @Override
    public String getValue() {
        return String.valueOf(this.code);
    }

    /**
     * 获取code
     *
     * @return {@link String}
     */
    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    /**
     * 获取name
     *
     * @return {@link String}
     */
    @Override
    public String buildName() {
        return this.name;
    }
}
