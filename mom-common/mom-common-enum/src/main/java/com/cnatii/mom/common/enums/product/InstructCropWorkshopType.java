package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 裁剪指令单车间(1-户外车间 2-大货车间)
 */
@Getter
public enum InstructCropWorkshopType implements EnumMessage {

    /**
     * 户外车间
     */
    OUTDOORS("户外车间", 1),
    /**
     * 大货车间
     */
    FEDEX("大货车间", 2);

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
    InstructCropWorkshopType(String name, Integer code) {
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

        if (code == null){
            return null;
        }

        InstructCropWorkshopType[] values = values();

        for (InstructCropWorkshopType cropPlanStatus : values) {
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
