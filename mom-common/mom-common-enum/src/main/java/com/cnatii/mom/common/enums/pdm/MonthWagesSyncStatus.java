package com.cnatii.mom.common.enums.pdm;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 同步状态(0:待审核|1:已审核|99:已同步)
 *
 */
@Getter
public enum MonthWagesSyncStatus implements EnumMessage {

    /**
     * 待审核
     */
    PENDING_REVIEW("待审核", 0),

    /**
     * 已审核
     */
    REVIEWED("已审核", 1),

//    /**
//     * 未同步
//     */
//    NOT_SYNCED("未同步", 0),
//
//    /**
//     * 修改待同步
//     */
//    MODIFY_TO_BE_SYNCED("修改待同步", 1),

    /**
     * 已同步
     */
    YES_SYNCED("已同步", 99);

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
    MonthWagesSyncStatus(String name, Integer code) {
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
        MonthWagesSyncStatus[] values = values();

        for (MonthWagesSyncStatus data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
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
     * 获取name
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
