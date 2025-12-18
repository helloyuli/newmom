package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 款式工序分析审核表审核状态(0-否,1-是,2-锁定任务)
 *
 * @author WangY
 * @date 2025/04/16
 */
@Getter
public enum AnalysisOperateAuditStatus implements EnumMessage {

    /**
     * 未同步
     */
    NO("未审核通过", 0),
    /**
     * 已同步
     */
    YES("审核通过", 1),
    ;

    private final Integer code;
    private final String name;

    AnalysisOperateAuditStatus(String name, Integer code) {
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
        AnalysisOperateAuditStatus[] values = values();

        for (AnalysisOperateAuditStatus data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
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
