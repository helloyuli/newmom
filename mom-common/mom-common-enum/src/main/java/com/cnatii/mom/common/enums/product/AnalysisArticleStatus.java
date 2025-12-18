package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 工价创建货号状态枚举
 *
 * @author WangY
 * @date 2024/06/11
 */
@Getter
public enum AnalysisArticleStatus implements EnumMessage {
    /**
     * 未创建
     */
    NO_CREATED("未创建", 0),

    /**
     * 已创建未上传
     */
    CREATED_NO_UPLOAD("待确认", 1),
    /**
     * Created uploaded analysis article status.
     */
    CREATED_UPLOADED("已确认", 2),
    /**
     * back
     */
    BACK("已驳回", 3)
    ;

    /**
     * 代码
     */
    private final Integer code;

    /**
     * 名字
     */
    private final String name;

    /**
     * 构造函数
     *
     * @param name 名字
     * @param code 代码
     */
    AnalysisArticleStatus(String name, Integer code) {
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
        AnalysisArticleStatus[] values = values();

        for (AnalysisArticleStatus analysisArticleStatus : values) {
            if (analysisArticleStatus.getCode().equals(code)) {
                return analysisArticleStatus.getName();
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
