package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 款式工序分析阶段
 *
 * @author WangY
 * @date 2023/12/05
 */
@Getter
public enum SyncStatus implements EnumMessage {

    /**
     * 未同步
     */
    NOT_SYNCHRONIZED("未同步", 0),

    /**
     * 已同步
     */
    SYNCHRONIZED("已同步", 1),

    /**
     * 部分同步
     */
    PARTIAL_SYNCHRONIZATION("部分同步", 2);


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
    SyncStatus(String name, Integer code) {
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
        SyncStatus[] values = values();

        for (SyncStatus analysisStage : values) {
            if (analysisStage.getCode().equals(code)) {
                return analysisStage.getName();
            }
        }
        return null;
    }

    /**
     * 获取枚举值
     *
     * @return {@link String}
     */
    @Override
    public String getValue() {
        return String.valueOf(this.code);
    }

    /**
     * 构建枚举值
     *
     * @return {@link String}
     */
    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    /**
     * 构建枚举名称
     *
     * @return {@link String}
     */
    @Override
    public String buildName() {
        return this.name;
    }
}
