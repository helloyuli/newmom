package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 产前会配置状态
 *
 * @author WangY
 * @date 2025/03/11
 */
@Getter
public enum PrePlanConfigStatus implements EnumMessage {

    /**
     * 待检查
     */
    UNFINISHED("未完成", 0),
    FINISHED("已完成", 1),
    READY("准备中", 2),;
    /**
     * 名称
     */
    private final String name;
    /**
     * 代码
     */
    private final Integer code;

    /**
     * 预计划检查类型
     *
     * @param name 名称
     * @param code 代码
     */
    PrePlanConfigStatus(String name, Integer code) {
        this.name = name;
        this.code = code;
    }


    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(Integer code) {
        PrePlanConfigStatus[] values = values();

        for (PrePlanConfigStatus data : values) {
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

    public Byte getByteCode(){
        return this.code.byteValue();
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
