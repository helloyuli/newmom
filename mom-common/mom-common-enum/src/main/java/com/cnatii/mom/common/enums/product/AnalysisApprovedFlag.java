package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 前端请求标识:标识数据具体取审核还是反审核(传1,返回需要审核的数据，传2，返回需要反审核的数据)
 *
 * @author WangY
 * @date 2024/03/25
 */
@Getter
public enum AnalysisApprovedFlag implements EnumMessage {
    /**
     * 审核
     */
    APPROVED("审核", 1),

    /**
     * 反审核
     */
    RESOLVE_APPROVED("反审核", 2)
    ;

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
    AnalysisApprovedFlag(String name, Integer code) {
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
        AnalysisApprovedFlag[] values = values();

        for (AnalysisApprovedFlag analysisStatus : values) {
            if (analysisStatus.getCode().equals(code)) {
                return analysisStatus.getName();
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
     * 构建代码
     *
     * @return {@link String}
     */
    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    /**
     * 构建名称
     *
     * @return {@link String}
     */
    @Override
    public String buildName() {
        return this.name;
    }
}
