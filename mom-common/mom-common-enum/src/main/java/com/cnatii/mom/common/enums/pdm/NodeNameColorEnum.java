package com.cnatii.mom.common.enums.pdm;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

@Getter
public enum NodeNameColorEnum implements EnumMessage {

    /**
     * 烫/膜/激光
     */
    TMJG("烫/膜/激光", "#F5222D"),
    /**
     * 齐套
     */
    QT("齐套", "#FA8C16"),
    /**
     * 缝制
     */
    FZ("缝制", "#FADB14"),
    /**
     * 裁剪
     */
    CJ("裁剪", "#8BBB11"),
    /**
     * 辅料收货
     */
    FLSH("辅料收货", "#52C41A"),
    /**
     * 面料收货
     */
    MLSH("面料收货", "#13A8A8"),
    /**
     * 版师
     */
    BS("版师", "#13A8A8"),
    /**
     * 唛架
     */
    MJ("唛架", "#13A8A8"),

    /**
     * 印绣花
     */
    YXH("印绣花", "#13A8A8"),

    /**
     * 开单
     */
    KD("开单", "#13A8A8");

    /**
     * 状态码
     */
    private final String code;

    /**
     * 状态名称
     */
    private final String name;

    /**
     * 构造方法
     *
     * @param name 名称
     * @param code 代码
     */
    NodeNameColorEnum(String name, String code) {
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
        NodeNameColorEnum[] values = values();

        for (NodeNameColorEnum data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
            }
        }
        return null;
    }

    /**
     * 通过Name返回code
     *
     * @param name name
     * @return {@link String}
     */
    public static String getCodeByName(String name) {
        NodeNameColorEnum[] values = values();

        for (NodeNameColorEnum data : values) {
            if (data.getName().equals(name)) {
                return data.getCode();
            }
        }
        return null;
    }


    /**
     * 获取code
     *
     * @return {@link String}
     */
    @Override
    public String getValue() {
        return String.valueOf(this.code);
    }

    /**
     * 获取code
     *
     * @return {@link String}
     */
    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    /**
     * 获取name
     *
     * @return {@link String}
     */
    @Override
    public String buildName() {
        return this.name;
    }
}
