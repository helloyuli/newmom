package com.cnatii.mom.common.enums.lower;

/**
 * 模块归属
 *
 * @author WangY
 * @date 2023/09/12
 */
public enum ModelForm {

    /**
     * 用户
     */
    ACCOUNT("用户", "account"),

    /**
     * 基础数据
     */
    DATA("基础数据", "data"),

    /**
     * 生产数据
     */
    PRODUCT("生产数据", "product");

    /**
     * 代码
     */
    private final String code;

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
    ModelForm(String name, String code) {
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
        ModelForm[] values = values();

        for (ModelForm modelForm : values) {
            if (modelForm.getCode().equals(code)) {
                return modelForm.getName();
            }
        }
        return null;
    }

    /**
     * 获取代码
     *
     * @return {@link String}
     */
    public String getCode() {
        return code;
    }

    /**
     * 获取名称
     *
     * @return {@link String}
     */
    public String getName() {
        return name;
    }
}
