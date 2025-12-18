package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 默认工序
 *
 * @author WangY
 * @date 2024/06/12
 */
@Getter
public enum DefaultProcess implements EnumMessage {
    /**
     * 洗衣服
     */
    WASHING("洗衣服", "240"),

    /**
     * 挂片
     */
    HANGING_PIECE("挂片", "G01"),
    /**
     * 组检
     */
    GROUP_CHECK("组检", "J01"),
    /**
     * 中查
     */
    MID_CHECK("中查", "Z01"),
    /**
     * 总检
     */
    FINAL_CHECK("总检", "J02"),
    /**
     * 除尘
     */
    DUST_REMOVAL("除尘", "C01"),
    /**
     * 大烫
     */
    MAJOR_PRESSING("大烫", "T01"),

    /**
     * 配片
     */
    FOOTAGE("配片", "194");

    /**
     * 代码
     */
    private final String code;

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
    DefaultProcess(String name, String code) {
        this.code = code;
        this.name = name;
    }

    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(String code) {
        DefaultProcess[] values = values();

        for (DefaultProcess data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
            }
        }
        return null;
    }


    /**
     * 传入的元素是否在枚举中包含
     *
     * @param name 名称
     * @return boolean
     */
    public static boolean contains(String name) {
        DefaultProcess[] values = values();

        for (DefaultProcess data : values) {
            if (data.getName().equals(name)) {
                return true;
            }
        }
        return false;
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
     * 获取枚举名称
     *
     * @return {@link String}
     */
    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    /**
     * 获取枚举名称
     *
     * @return {@link String}
     */
    @Override
    public String buildName() {
        return this.name;
    }

}
