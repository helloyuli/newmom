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
public enum AreaLevel implements EnumMessage {

    /**
     * 省
     */
    PROVINCE("省", 1),

    /**
     * 市
     */
    CITY("市", 2),

    /**
     * 区
     */
    AREA("区", 3),

    /**
     * 街道
     */
    STREET("街道", 4);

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
    AreaLevel(String name, Integer code) {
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
        AreaLevel[] values = values();

        for (AreaLevel areaLevel : values) {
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
