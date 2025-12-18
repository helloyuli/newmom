package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 会议状态(0-待开始,1-已完成)
 *
 * @author WangY
 * @date 2024/10/17
 */
@Getter
public enum MeetStatus implements EnumMessage {


    /**
     * 待开始
     */
    TODO("待开始", 0),
    /**
     * 已完成
     */
    FINISH("已完成", 1)
    ;

    private final Integer code;
    private final String name;

    MeetStatus(String name, Integer code) {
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
        MeetStatus[] values = values();

        for (MeetStatus meetStatus : values) {
            if (meetStatus.getCode().equals(code)) {
                return meetStatus.getName();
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
