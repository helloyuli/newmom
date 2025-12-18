package com.cnatii.mom.common.enums.data;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 区域等级
 *
 * @author WangY
 * @date 2023/09/13
 */
@Getter
public enum AuditModel implements EnumMessage {

    /**
     * 工价创建
     */
    PRICE_CREATION("PRICE", 1),

    /**
     * 车缝巡检
     */
    PATROL_CHECK("PATROL", 2),

    /**
     * 车缝质检
     */
    QUALITY_CHECK("QUALITY", 3),

    /**
     * 配套交接
     */
    CROP("CROP", 4);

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
    AuditModel(String name, Integer code) {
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
        AuditModel[] values = values();

        for (AuditModel areaLevel : values) {
            if (areaLevel.getCode().equals(code)) {
                return areaLevel.getName();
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
