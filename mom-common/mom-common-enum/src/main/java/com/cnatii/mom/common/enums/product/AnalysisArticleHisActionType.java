package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 操作类型(1-通过,2-驳回,3-驳回起点)
 *
 * @author WangY
 * @date 2024/10/25
 */
@Getter
public enum AnalysisArticleHisActionType implements EnumMessage {

    /**
     * 提交确认
     */
    PASS("通过", 1),
    /**
     * 确认
     */
    BACK("驳回", 2),
    /**
     * 审核
     */
    BACK_START("驳回起点", 3),

    /**
     * 冻结
     */
    FREEZE("冻结", 4),

    /**
     * 解冻
     */
    UNFREEZE("解冻", 5);

    private final Integer code;
    private final String name;

    AnalysisArticleHisActionType(String name, Integer code) {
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
        AnalysisArticleHisActionType[] values = values();

        for (AnalysisArticleHisActionType value : values) {
            if (value.getCode().equals(code)) {
                return value.getName();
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
