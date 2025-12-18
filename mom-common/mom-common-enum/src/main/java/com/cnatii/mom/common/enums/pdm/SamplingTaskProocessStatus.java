package com.cnatii.mom.common.enums.pdm;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 样衣任务流程状态
 */
@Getter
public enum SamplingTaskProocessStatus implements EnumMessage {


    /**
     * Wait sampling task proocess status.
     */
    WAIT("待生产", (byte)0,"wait"),
    /**
     * Have sampling task proocess status.
     */
    HAVE("进行中", (byte)1,"process"),
    /**
     * Complete sampling task proocess status.
     */
    COMPLETE("已完成", (byte)2,"finish"),
    /**
     *
     * 裁剪流程状态设置   1-待开始  2-已完成 3-带裁剪  4-裁剪中 (部分裁剪点击才进来)
     * Wait crop sampling task proocess status.
     * 裁剪流程特殊状态
     */
    CROP_WAIT("待裁剪", (byte)3,"crop_wait"),
    /**
     * Crop have sampling task proocess status.
     * 裁剪流程特殊状态
     */
    CROP_HAVE("裁剪中", (byte)4,"crop_have");
    private final Byte code;
    private final String name;
    private final String statusName;

    SamplingTaskProocessStatus(String name, Byte code,String statusName) {
        this.code = code;
        this.name = name;
        this.statusName = statusName;
    }

    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(Byte code) {
        SamplingTaskProocessStatus[] values = values();

        for (SamplingTaskProocessStatus data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
            }
        }
        return null;
    }

    /**
     * Gets status name by code.
     *
     * @param code the code
     * @return the status name by code
     */
    public static String getStatusNameByCode(Byte code) {
        SamplingTaskProocessStatus[] values = values();

        for (SamplingTaskProocessStatus data : values) {
            if (data.getCode().equals(code)) {
                return data.getStatusName();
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
