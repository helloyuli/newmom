package com.cnatii.mom.common.enums.hanger;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 产量审核状态
 *
 * @author WangY
 * @date 2023 /11/30
 */
@Getter
public enum YieldApproveReportType implements EnumMessage {


    /**
     * In line yield approve report type.
     */
    IN_LINE("线内报工", 1),
    /**
     * Off line yield approve report type.
     */
    OFF_LINE("线外报工", 2),
    /**
     * Off REPCORD_CROP yield approve report type.
     */
   CROP("配套", 3);
    private final Integer code;
    private final String name;

    YieldApproveReportType(String name, Integer code) {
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
        YieldApproveReportType[] values = values();

        for (YieldApproveReportType data : values) {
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
