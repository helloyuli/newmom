package com.cnatii.mom.common.enums.product;

import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 款式工序分析阶段
 *
 * @author WangY
 * @date 2023/12/05
 */
@Getter
public enum AnalysisStage implements EnumMessage {

    /**
     * 工序分析
     */
    PROCESS_ANALYSIS("工序分析", 1),

    /**
     * 工序编排
     */
    PROCESS_ARRANGE("工序编排", 2),

    /**
     * 工价创建
     */
    WAGES_CREATE("工价创建", 3);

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
    AnalysisStage(String name, Integer code) {
        this.code = code;
        this.name = name;
    }

    /**
     * 获取下一阶段代码
     *
     * @param code 密码
     * @return {@link String}
     */
    public static Integer getNextStageCode(Integer code) {
        if (code == null) {
            return null;
        }
        if (code.equals(PROCESS_ANALYSIS.code)) {
            return PROCESS_ARRANGE.getCode();
        } else if (code.equals(PROCESS_ARRANGE.code)) {
            return WAGES_CREATE.getCode();
        } else {
            return null;
        }
    }


    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(Integer code) {
        AnalysisStage[] values = values();

        for (AnalysisStage analysisStage : values) {
            if (analysisStage.getCode().equals(code)) {
                return analysisStage.getName();
            }
        }
        return null;
    }

    /**
     * 获取上一阶段
     *
     * @param name 密码
     * @return {@link String}
     */
    public static String getBeForStageByName(String name) {
        if (StrUtil.isBlank(name)) {
            return null;
        }
        if (name.equals(PROCESS_ARRANGE.name)) {
            return PROCESS_ANALYSIS.name;
        } else if (name.equals(WAGES_CREATE.name)) {
            return PROCESS_ARRANGE.name;
        }
        return null;
    }


    /**
     * 获取上一阶段
     *
     * @param code 密码
     * @return {@link String}
     */
    public static Integer getBeForStageByCode(Integer code) {
        if (code == null) {
            return null;
        }
        if (code.equals(PROCESS_ARRANGE.code)) {
            return PROCESS_ANALYSIS.code;
        } else if (code.equals(WAGES_CREATE.code)) {
            return PROCESS_ARRANGE.code;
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
