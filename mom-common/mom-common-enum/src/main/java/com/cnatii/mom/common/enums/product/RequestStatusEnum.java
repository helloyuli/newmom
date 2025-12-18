package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 采购申请审批状态枚举  状态(1:待审批 2:通过 3:已取消 4:驳回)
 *
 * @author lfh
 * @date 2024/05/10 15:30
 */
@Getter
public enum RequestStatusEnum implements EnumMessage {
    /**
     * 待审批
     */
    PENDING_APPROVAL("待审批", 1),

    /**
     * 已通过
     */
    PASS("已通过", 2),

    /**
     * 已取消
     */
    CANCEL("已取消", 3),

    /**
     * 驳回
     */
    REJECT("驳回", 4);

    /**
     * 代码
     */
    private final Integer code;

    /**
     * 名称
     */
    private final String name;

    /**
     * 构造方法
     *
     * @param name 名称
     * @param code 代码
     */
    RequestStatusEnum(String name, Integer code) {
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
        RequestStatusEnum[] values = values();

        for (RequestStatusEnum data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
            }
        }
        return null;
    }

    /**
     * 获取值
     *
     * @return {@link String}
     */
    @Override
    public String getValue() {
        return String.valueOf(this.code);
    }

    /**
     * 构建代码
     *
     * @return {@link String}
     */
    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    /**
     * 构建名称
     *
     * @return {@link String}
     */
    @Override
    public String buildName() {
        return this.name;
    }
}
