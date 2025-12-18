package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

import java.util.Objects;

/**
 * 工价创建审核状态(0-待审核,1-审核中,2-已审核,3-已驳回)
 *
 * @author WangY
 * @date 2024/10/25
 */
@Getter
public enum AnalysisArticleAudiStatus implements EnumMessage {

    /**
     * 生产经理审核
     */
    PRODUCT_MANAGER_AUDIT("生产经理审核", 0),
    /**
     * IE经理审核
     */
    IE_MANAGER_AUDIT("IE经理审核", 1),
    /**
     * 已审核
     */
    FINISH_AUDIT("已审核", 2),
    /**
     * 生产总监审核
     */
    PRODUCT_DIRECTOR_AUDIT("生产总监审核", 3)
    ;

    private final Integer code;
    private final String name;

    AnalysisArticleAudiStatus(String name, Integer code) {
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
        AnalysisArticleAudiStatus[] values = values();

        for (AnalysisArticleAudiStatus analysisArticleAudiStatus : values) {
            if (analysisArticleAudiStatus.getCode().equals(code)) {
                return analysisArticleAudiStatus.getName();
            }
        }
        return null;
    }


    /**
     * 获取下一个审核状态代码
     *
     * @param code 代码
     * @return {@link Integer }
     */
    public static Integer getNextAuditStatusCode(Integer code) {
        if (Objects.equals(code, AnalysisArticleAudiStatus.PRODUCT_MANAGER_AUDIT.getCode())) {
            return AnalysisArticleAudiStatus.IE_MANAGER_AUDIT.getCode();
        }else if (Objects.equals(code, AnalysisArticleAudiStatus.IE_MANAGER_AUDIT.getCode())){
            return AnalysisArticleAudiStatus.PRODUCT_DIRECTOR_AUDIT.getCode();
        } else if (Objects.equals(code, AnalysisArticleAudiStatus.PRODUCT_DIRECTOR_AUDIT.getCode())) {
            return AnalysisArticleAudiStatus.FINISH_AUDIT.getCode();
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
