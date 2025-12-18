package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.data.AreaLevel;
import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 裁剪计划状态(0-待处理,1-待下发,2-已下发,3-已撤回)
 *
 * @author WangY
 * @date 2023/10/10
 */
@Getter
public enum CropPlanStatus implements EnumMessage {

    /**
     * 待处理
     */
    WAIT("待处理", 0),
    /**
     * 待下发
     */
    WAIT_DISTRIBUTE("待下发", 1),
    /**
     * 已下发
     */
    DISTRIBUTE("已下发", 2),
    /**
     * 已撤回
     */
    BACK("已撤回", 3);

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
    CropPlanStatus(String name, Integer code) {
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
        CropPlanStatus[] values = values();

        for (CropPlanStatus cropPlanStatus : values) {
            if (cropPlanStatus.getCode().equals(code)) {
                return cropPlanStatus.getName();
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
     * 获取名称
     *
     * @return {@link String}
     */
    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    /**
     * 获取名称
     *
     * @return {@link String}
     */
    @Override
    public String buildName() {
        return this.name;
    }
}
