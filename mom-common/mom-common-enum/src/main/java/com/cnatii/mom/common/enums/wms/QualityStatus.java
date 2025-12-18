package com.cnatii.mom.common.enums.wms;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 质检结果枚举
 *
 * @author lfh
 * @date 2024/04/16 15:30
 */
@Getter
public enum QualityStatus implements EnumMessage {
    /**
     * 已质检
     */
    QUALITY_STATUS_OK("已质检", true),

    /**
     * 未质检
     */
    QUALITY_STATUS_NOT_OK("未质检", false);

    /**
     * code
     */
    private final Boolean code;

    /**
     * name
     */
    private final String name;

    /**
     * 构造函数
     *
     * @param name 名称
     * @param code 代码
     */
    QualityStatus(String name, Boolean code) {
        this.code = code;
        this.name = name;
    }

    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(Boolean code) {
        QualityStatus[] values = values();

        for (QualityStatus data : values) {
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
