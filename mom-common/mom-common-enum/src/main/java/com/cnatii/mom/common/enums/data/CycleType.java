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
public enum CycleType implements EnumMessage {


    /**
     * 天
     */
    DAY("天", 1),
    /**
     * 小时
     */
    HOURS("小时", 2),
    /**
     * 周
     */
    WEEK("周", 3),
    /**
     * 月
     */
    MONTH("月", 4);
    private final Integer code;
    private final String name;

    CycleType(String name, Integer code) {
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
        CycleType[] values = values();

        for (CycleType processType : values) {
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
        CycleType[] values = values();

        for (CycleType processType : values) {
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
