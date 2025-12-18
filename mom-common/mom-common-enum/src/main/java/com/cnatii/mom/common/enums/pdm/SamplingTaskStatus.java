package com.cnatii.mom.common.enums.pdm;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 样衣任务状态
 */
@Getter
public enum SamplingTaskStatus implements EnumMessage {


    /**
     * Prepare sampling task status.
     */
    PREPARE("欠纸样", (byte)0),
    /**
     * Wait sampling task status.
     */
    WAIT("待裁剪", (byte)1),
    /**
     * Have sampling task status.
     */
    HAVE("生产中", (byte)2),
    /**
     * Complete sampling task status.
     */
    COMPLETE("已完成", (byte)3),
    /**
     * Wait for the top sampling task status.
     */
    WAITINGFORTHETOP("待上线", (byte)4),

    /**
     * 待排唛架
     */
    WAITINGFORTHESTAGE("待排唛架", (byte)5);


    private final Byte code;
    private final String name;

    SamplingTaskStatus(String name, Byte code) {
        this.code = code;
        this.name = name;
    }

    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(Byte code) {
        SamplingTaskStatus[] values = values();

        for (SamplingTaskStatus data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
            }
        }
        return null;
    }

    @Override
    public String getValue() {
        return String.valueOf(this.code);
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
