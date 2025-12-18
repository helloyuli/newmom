package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 裁剪计划列表动态按钮枚举
 * 分四种情况：
 * 情况1：行内存在编辑按钮、删除按钮
 * 情况2：行内存在编辑按钮、删除按钮、生成裁剪指令单按钮
 * 情况3：行内存在编辑按钮、生成裁剪指令单按钮
 * 情况4：行内存在撤销生成按钮
 *
 * @author WangY
 * @date 2023/10/11
 */
@Getter
public enum CropPlanBtnsStatus implements EnumMessage {

    /**
     * 枚举值
     */
    ONE("编辑按钮、删除按钮", 0),
    TWO("编辑按钮、删除按钮、生成裁剪指令单按钮", 1),
    THREE("编辑按钮、生成裁剪指令单按钮", 2),
    FOUR("撤销生成按钮", 3),
    FIVE("生成补裁任务、查看、删除", 4),
    SIX("撤销生成按钮、查看", 5);

    /**
     * 枚举值
     */
    private final Integer code;

    /**
     * 枚举描述
     */
    private final String name;

    /**
     * 构造方法
     *
     * @param name 枚举描述
     * @param code 枚举值
     */
    CropPlanBtnsStatus(String name, Integer code) {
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
        CropPlanBtnsStatus[] values = values();

        for (CropPlanBtnsStatus cropPlanStatus : values) {
            if (cropPlanStatus.getCode().equals(code)) {
                return cropPlanStatus.getName();
            }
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
     * 获取枚举描述
     *
     * @return {@link String}
     */
    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    /**
     * 获取枚举描述
     *
     * @return {@link String}
     */
    @Override
    public String buildName() {
        return this.name;
    }
}
