package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 星期枚举
 *
 * @author hcy
 */
@Getter
public enum StandardCodeEnum implements EnumMessage {
    /**
     * 裁剪
     */
    CROP("C1", "裁剪","ZP01"),

    /**
     * 印花
     */
    PRINT("C2", "印花","ZP02"),

    /**
     * 绣花
     */
    EMBROIDERY("C3", "绣花","ZP01/ZP02"),

    /**
     * 无缝
     */
    STITCH("C4", "无缝","ZP02/ZP04"),

    /**
     * 充绒
     */
    FILL("C5", "充绒","ZP04"),

    /**
     * 烫画
     */
    TANG("C6", "烫画","ZP04/ZP02"),

    /**
     * 线外
     */
    OUTLINE("C7", "线外","ZP04"),

    /**
     * 模板
     */
    TEMPLATE("C8", "模板","ZP04"),

    /**
     * 配套
     */
    MATCH("C9", "配套","ZP01"),

    /**
     * 车缝
     */
    SEWING("F1", "车缝","ZP01"),

    /**
     * 尾检
     */
    INSPECTION("F2", "尾检","ZP01"),

    /**
     * 水洗
     */
    WASH("B0", "水洗","ZP02"),

    /**
     * 大烫
     */
    PERM("B1", "大烫","ZP01"),

    /**
     * 包装
     */
    PACKAGING("B2", "包装","ZP01"),

    /**
     * 验箱
     */
    INSPECT_BOX("B3", "验箱","ZP01");



    /**
     * 代码
     */
    private final String code;

    /**
     * 名称
     */
    private final String name;

    /**
     * 代码名称
     */
    private final String codeName;

    /**
     * 构造方法
     *
     * @param name 名称
     * @param code 代码
     */
    StandardCodeEnum(String code, String name, String codeName) {
        this.code = code;
        this.codeName = codeName;
        this.name = name;
    }


    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(String code) {
        StandardCodeEnum[] values = values();

        for (StandardCodeEnum analysisStage : values) {
            if (analysisStage.getCode().equals(code)) {
                return analysisStage.getName();
            }
        }
        return null;
    }

    public static String getCodeNameByCode(String code) {
        StandardCodeEnum[] values = values();

        for (StandardCodeEnum analysisStage : values) {
            if (analysisStage.getCode().equals(code)) {
                return analysisStage.getCodeName();
            }
        }
        return null;
    }


    /**
     *  通过code返回枚举
     *
     * @param code 代码
     * @return {@link StandardCodeEnum }
     */
    public static StandardCodeEnum getStandardCodeE(String code) {
        for (StandardCodeEnum value : values()) {
            if (value.getCode().equals(code)) {
                return value;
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
