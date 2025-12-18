
package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 产前会议记录类别(0:大货参考资料|1:产前版鉴定意见|2:会议记录|3:会后需跟进和落实事项)
 *
 * @author lfh
 * @date 2025/10/25
 */
@Getter
public enum MeetingCategoryEnum implements EnumMessage {

    /**
     * 大货参考资料
     */
    DHCKZL("大货参考资料", 0),

    /**
     * 产前版鉴定意见
     */
    CQBJDYJ("产前版鉴定意见", 1),
    /**
     * 会议记录
     */
    HYJL("会议记录", 2),
    /**
     * 会后需跟进和落实事项
     */
    HHXGJHLSSX("会后需跟进和落实事项", 3);

    private final Integer code;
    private final String name;

    MeetingCategoryEnum(String name, Integer code) {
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
        MeetingCategoryEnum[] values = values();

        for (MeetingCategoryEnum value : values) {
            if (value.getCode().equals(code)) {
                return value.getName();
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
