package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 工价创建同步状态
 *
 * @author WangY
 * @date 2024/10/25
 */
@Getter
public enum AnalysisArticleSyncFlag implements EnumMessage {

    /**
     * 未同步
     */
    NOT_SYNC("未同步", 0),
    /**
     * 已同步
     */
    SYNC("已同步", 1)
    ;

    private final Integer code;
    private final String name;

    AnalysisArticleSyncFlag(String name, Integer code) {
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
        AnalysisArticleSyncFlag[] values = values();

        for (AnalysisArticleSyncFlag syncFlag : values) {
            if (syncFlag.getCode().equals(code)) {
                return syncFlag.getName();
            }
        }
        return null;
    }

    @Override
    public String getValue() {
        return String.valueOf(this.code);
    }

    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    @Override
    public String buildName() {
        return this.name;
    }

}
