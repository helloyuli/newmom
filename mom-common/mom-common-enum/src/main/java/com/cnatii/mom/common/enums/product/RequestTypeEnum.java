package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 待采购订单状态枚举  节点状态(0:发起人 1:审批人)
 *
 * @author lfh
 * @date 2024 /05/10 15:30
 */
@Getter
public enum RequestTypeEnum implements EnumMessage {

    /**
     * Normal request type enum.
     */
    NORMAL("普通", 0),
    /**
     * Let go request type enum.
     */
    LET_GO("让步接收", 1);
    private final Integer code;
    private final String name;

    RequestTypeEnum(String name, Integer code) {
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
        RequestTypeEnum[] values = values();

        for (RequestTypeEnum data : values) {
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
