package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 班组定位明细 类型(0:品牌 1:款式品类 2:上下装 3:针梭织 4:订单阶段)
 *
 * @author lfh
 * @date 2024/05/27 15:30
 */
@Getter
public enum TeamPositDetailsTypeEnum implements EnumMessage {
    /**
     * 品牌
     */
    BRAND("品牌", 0),
    /**
     * 款式品类
     */
    STYLE_CATEGORY("款式品类", 1),
    /**
     * 上下装
     */
    TEAM_STYLE_CATEGORY_UP_DOWN("上下装", 2),
    /**
     * 针梭织
     */
    NET_STITCHING("针梭织", 3),
    /**
     * 订单阶段
     */
    ORDER_PHASE("订单阶段", 4);

    /**
     * 代码
     */
    private final Integer code;

    /**
     * 名称
     */
    private final String name;

    /**
     * 构造函数
     *
     * @param name 名称
     * @param code 代码
     */
    TeamPositDetailsTypeEnum(String name, Integer code) {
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
        TeamPositDetailsTypeEnum[] values = values();

        for (TeamPositDetailsTypeEnum data : values) {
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
