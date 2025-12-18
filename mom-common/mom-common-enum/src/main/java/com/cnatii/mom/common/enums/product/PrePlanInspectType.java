package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;


/**
 * 类名称：封样品检 结果类型
 * <p>
 * 描述：预计划检查类型
 * 创建人: lifuhao
 * 创建时间: 2024/10/16 10:43:38
 */
@Getter
public enum PrePlanInspectType implements EnumMessage {

    /**
     * 待检查
     */
    TO_BE_CHECKED("待检测", (byte) 0),
    /**
     * 有资格
     */
    QUALIFIED("合格", (byte) 1),
    /**
     * 不合格
     */
    NOT_QUALIFIED("不合格", (byte) 2);
    /**
     * 名称
     */
    private final String name;
    /**
     * 代码
     */
    private final Byte code;

    /**
     * 预计划检查类型
     *
     * @param name 名称
     * @param code 代码
     */
    PrePlanInspectType(String name, Byte code) {
        this.name = name;
        this.code = code;
    }


    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(Byte code) {
        PrePlanInspectType[] values = values();

        for (PrePlanInspectType data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
            }
        }
        return null;
    }


    /**
     * 获取价值
     *
     * @return {@link String }
     */
    @Override
    public String getValue() {
        return String.valueOf(this.code);
    }

    /**
     * 构建代码
     *
     * @return {@link String }
     */
    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    /**
     * 构建名称
     *
     * @return {@link String }
     */
    @Override
    public String buildName() {
        return this.name;
    }


}
