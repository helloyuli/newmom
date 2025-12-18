package com.cnatii.mom.common.enums.data;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 流程类型
 *
 * @author WangY
 * @date 2025/03/08
 */
@Getter
public enum ProcessType implements EnumMessage {


    /**
     * 省市县街道
     */
    SAMPLE_MAKING_PROCESS("打样流程", 1),
    /**
     * 市
     */
    PRE_PLAN_BEFORE("产前会前置", 2),
    /**
     * 区
     */
    PRE_PLAN_AFTER("产前会后置", 3);
    private final Integer code;
    private final String name;

    ProcessType(String name, Integer code) {
        this.code = code;
        this.name = name;
    }

    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(Integer code) {
        ProcessType[] values = values();

        for (ProcessType processType : values) {
            if (processType.getCode().equals(code)) {
                return processType.getName();
            }
        }
        return null;
    }

    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByByteCode(Byte code) {
        ProcessType[] values = values();

        for (ProcessType processType : values) {
            if (processType.getCode().equals(code.intValue())) {
                return processType.getName();
            }
        }
        return null;
    }


    @Override
    public String getValue() {
        return String.valueOf(this.code);
    }

    public Byte getByteCode(){
        return this.code.byteValue();
    }

    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    @Override
    public String buildName() {
        return this.name;
    }
}
