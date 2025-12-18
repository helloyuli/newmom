package com.cnatii.mom.common.enums.data;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 扫描码类型
 *
 * @author csy
 * @date 2023/09/13
 */
@Getter
public enum ScanCodeType implements EnumMessage {
    /**
     * 物料码
     */
    WL("物料码", "WL"),

    /**
     * 小包码
     */
    FP("小包码", "FP"),

    /**
     * 大包码
     */
    DB("大包码", "DB"),

    /**
     * 卷包码
     */
    JB("卷包码", "JB"),

    /**
     * 裁片车码
     */
    CB("裁片车码", "CB"),

    /**
     * 库位码
     */
    KW("库位码", "KW"),

    /**
     * 库区码
     */
    KQ("库区码", "KQ"),

    /**
     * 仓库码
     */
    CK("仓库码", "CK"),

    /**
     * 款条码
     */
    KT("款条码", "KT"),

    /**
     * 款样衣码
     */
    YY("款样衣码", "YY"),

    /**
     * 地标码
     */
    LM("地标码", "LM"),
    /**
     * 产前任务码
     * */
    CQ("产前任务码", "CQ"),
    /**
     * 车缝派工码
     * */
    AD("车缝派工码", "AD"),
    /**
     * 车缝派工工序码
     * */
    DP("车缝派工工序码", "DP"),

    /**
     * 装箱码
     */
    SC("装箱码", "SC");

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
    ScanCodeType(String name, String code) {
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
        ScanCodeType[] values = values();

        for (ScanCodeType areaLevel : values) {
            if (areaLevel.getCode().equals(code)) {
                return areaLevel.getName();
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
