package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 款式工序分析状态
 *
 * @author WangY
 * @date 2023/12/05
 */
@Getter
public enum AnalysisStatus implements EnumMessage {


    /**
     * 维护中
     */
    MAINTENANCE("维护中", 0),

    /**
     * 待审核
     */
    WAIT_EXAMINE("待审核", 1),

    /**
     * 审核通过
     */
    APPROVED("审核通过", 2),

    /**
     * 审核失败
     */
    FAILED("审核失败", 3),

    /**
     * 部分审核
     */
    PART_APPROVED("部分审核", 4),
    /**
     * 创建中
     * */
    CREATED("创建中", 5)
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
    AnalysisStatus(String name, Integer code) {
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
        AnalysisStatus[] values = values();

        for (AnalysisStatus analysisStatus : values) {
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
