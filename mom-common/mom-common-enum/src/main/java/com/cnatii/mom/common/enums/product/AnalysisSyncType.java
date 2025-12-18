package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 同步类型(1-新增, 2-更新)
 *
 * @author WangY
 * @date 2024/04/18
 */
@Getter
public enum AnalysisSyncType implements EnumMessage {
    /**
     * 新增
     */
    INSERT("新增", 1),

    /**
     * 更新
     */
    MODIFY("更新", 2)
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
     * 构造方法
     *
     * @param name 名称
     * @param code 代码
     */
    AnalysisSyncType(String name, Integer code) {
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
        AnalysisSyncType[] values = values();

        for (AnalysisSyncType analysisSyncType : values) {
            if (analysisSyncType.getCode().equals(code)) {
                return analysisSyncType.getName();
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
