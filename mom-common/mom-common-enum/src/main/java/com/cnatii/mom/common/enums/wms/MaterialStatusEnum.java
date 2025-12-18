package com.cnatii.mom.common.enums.wms;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 质检结果枚举
 *
 * @author lfh
 * @date 2024/04/16 15:30
 */
@Getter
public enum MaterialStatusEnum implements EnumMessage {

    /**
     * 不入库
     */
    NOT_IN_STOCK("不入库", false),

    /**
     * 入库
     */
    TO_BE_IN_STOCK("入库", true);


    /**
     * code
     */
    private final Boolean code;

    /**
     * name
     */
    private final String name;

    /**
     * 构造函数
     *
     * @param name 名称
     * @param code 代码
     */
    MaterialStatusEnum(String name, Boolean code) {
        this.code = code;
        this.name = name;
    }

    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(Boolean code) {
        MaterialStatusEnum[] values = values();

        for (MaterialStatusEnum data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
            }
        }
        return null;
    }


    /**
     * 通过name返回code
     *
     * @param name 名称
     * @return {@link String}
     */
    public static Boolean getCodeByName(String name) {
        Boolean result = null;
        MaterialStatusEnum[] values = values();

        for (MaterialStatusEnum data : values) {
            if (data.getName().equals(name)) {
                result =  data.getCode();
                break;
            }
        }
        return result;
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
