package com.cnatii.mom.common.enums.wms;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 仓库主表状态
 *
 * @author lfh
 * @date 2024/04/11
 */
@Getter
public enum WarehouseStatus implements EnumMessage {

    /**
     * 成品仓
     */
    FINISHED_PRODUCT_WAREHOUSE("成品仓", "1"),
    /**
     *面料仓
     */
    FBRIC_WAREHOUSE("面料仓", "2"),
    /**
     *辅料仓
     */
    ACCESSORIES_WAREHOUSE("辅料仓", "3"),
    /**
     * 暂存仓
     */
    TEMPORARY_WAREHOUSE("暂存仓", "4");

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
    WarehouseStatus(String name, String code) {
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
        WarehouseStatus[] values = values();

        for (WarehouseStatus data : values) {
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
