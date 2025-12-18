package com.cnatii.mom.common.enums.crop;

import lombok.Getter;

/**
 * 检验类型枚举
 *
 * @author leon
 * @date 2023/02/01
 */
@Getter
public enum InspectTypeEnum {
    /**
     * 裁剪车间验片
     */
    CROP_PIECE("裁剪车间验片", (byte) 1),

    /**
     * 印绣花验片
     */
    CROP_FLOWER("印绣花验片", (byte) 2),

    /**
     * 配套线外
     */
    CROP_LINE_OUT("配套线外", (byte) 3),

    /**
     * 编号报工
     */
    BH("编号报工", (byte) 4),

    /**
     * 分包报工
     */
    FB("分包报工", (byte) 5),

    /**
     * 车缝线外
     */
    HANGER_LINE_OUT("车缝线外", (byte) 6),

    /**
     * 车缝线内
     */
    HANGER_LINE_INNER("车缝线内", (byte) 7);

    /**
     * 代码
     */
    private final Byte code;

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
    InspectTypeEnum(String name, Byte code) {
        this.code = code;
        this.name = name;
    }

    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(Byte code) {
        InspectTypeEnum[] values = values();

        for (InspectTypeEnum userStatusEnum : values) {
            if (userStatusEnum.getCode().equals(code)) {
                return userStatusEnum.getName();
            }
        }
        return null;
    }

}
