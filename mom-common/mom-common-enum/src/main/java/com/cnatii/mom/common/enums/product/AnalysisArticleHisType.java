package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 类型(1-提交确认,2-确认,3-审核)
 *
 * @author WangY
 * @date 2024/10/25
 */
@Getter
public enum AnalysisArticleHisType implements EnumMessage {

    /**
     * 提交确认
     */
    SUBMIT_CONFIRM("提交确认", 1),
    /**
     * 确认
     */
    CONFIRM("确认", 2),
    /**
     * 审核
     */
    AUDIT("审核", 3),
    /**
     * 委托审核
     * */
    DELEGATE_AUDIT("委托审核",4),
    /**
     * 提交审核
     * */
    SUBMIT_AUDIT("提交审核",5),


    COUNTER_AUDIT("反审核",6),

    /**
     * 冻结
     */
    FREEZE("冻结", 7);

    private final Integer code;
    private final String name;

    AnalysisArticleHisType(String name, Integer code) {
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
        AnalysisArticleHisType[] values = values();

        for (AnalysisArticleHisType analysisArticleHisType : values) {
            if (analysisArticleHisType.getCode().equals(code)) {
                return analysisArticleHisType.getName();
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
