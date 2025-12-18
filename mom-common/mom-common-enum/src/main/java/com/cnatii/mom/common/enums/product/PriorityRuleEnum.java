package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 优先规则(0:随机 1:班组效率 2:班组空挡时间 3:班组款式品类定位顺序 4:班组顺序)
 *
 * @author lfh
 * @date 2024/05/25 15:30
 */
@Getter
public enum PriorityRuleEnum implements EnumMessage {
    /**
     * 随机
     */
    RANDOM("随机", 0),
    /**
     * 班组效率
     */
    TEAM_EFFICIENCY("班组效率", 1),
    /**
     * 班组空挡时间
     */
    TEAM_IDLE_TIME("班组空挡时间", 2),
    /**
     * 班组款式品类定位顺序
     */
    TEAM_STYLE_CATEGORY_ORDER("班组款式品类定位顺序", 3),
    /**
     * 班组顺序
     */
    TEAM_ORDER("班组顺序", 4);

    /**
     * 代码
     */
    private final Integer code;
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
    PriorityRuleEnum(String name, Integer code) {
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
        PriorityRuleEnum[] values = values();

        for (PriorityRuleEnum data : values) {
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
