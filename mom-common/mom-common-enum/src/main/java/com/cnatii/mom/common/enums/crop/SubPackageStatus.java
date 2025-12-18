package com.cnatii.mom.common.enums.crop;

import lombok.Getter;

/**
 * 分包状态
 *
 * @author fyname
 * @date 2023/09/22
 */
@Getter
public enum SubPackageStatus {
    /**
     * 分包
     */
    OFF("分包", 0),

    /**
     * 未分包
     */
    ON("未分包", 1);

    /**
     * 分包状态
     */
    private final String code;

    /**
     * 分包状态
     */
    private final Integer value;

    /**
     * 构造方法
     *
     * @param code   分包状态
     * @param value  分包状态
     */
    SubPackageStatus(String code, Integer value) {
        this.code = code;
        this.value = value;
    }

    /**
     * 根据code获取name
     *
     * @param value 分包状态
     * @return 分包状态
     */
    public static String getNameByCode(Integer value) {
        SubPackageStatus[] values = values();

        for (SubPackageStatus cropStatus : values) {
            if (cropStatus.getValue().equals(value)) {
                return cropStatus.getCode();
            }
        }
        return null;
    }

    /**
     * 获取代码
     *
     * @return {@link String }
     */
    public String getCode() {
        return code;
    }

    /**
     * 获取值
     *
     * @return {@link Integer }
     */
    public Integer getValue() {
        return value;
    }
}
