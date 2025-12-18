package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 默认的工段
 *
 * @author WangY
 * @date 2024/06/01
 */
@Getter
public enum DefaultWorkShop implements EnumMessage {

    /**
     * 吊挂
     */
    DG("吊挂", "DG"),
    /**
     * 充绒
     */
    CR("充绒", "CR"),
    /**
     * 配套线外组
     */
    PTZXW("配套线外组", "PTZXW"),
    /**
     * 烫画
     */
    TH("烫画", "TH"),
    /**
     * 模板
     */
    MB("模板", "MB"),
    WFYXH("外发印花", "WFYXH"),
    CKXWZ("仓库线外组", "CKXWZ")
    ;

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
    DefaultWorkShop(String name, String code) {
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
        DefaultWorkShop[] values = values();

        for (DefaultWorkShop data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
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
