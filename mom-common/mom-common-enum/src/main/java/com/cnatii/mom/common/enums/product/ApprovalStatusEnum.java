package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 采购销售订单审批状态枚举  0:待提交 1:待审批 2:已通过 3:已取消 4:驳回
 *
 * @author lfh
 * @date 2024/05/10 15:30
 */
@Getter
public enum ApprovalStatusEnum implements EnumMessage {
    /**
     * 待提交
     */
    TO_BE_SUBMITTED("待提交", 0),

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
    REJECT("驳回", 4),

    /**
     * 作废
     */
    DELETE("作废", 5);

    /**
     * 代码
     */
    private final Integer code;
    private final String name;

    /**
     * 构造方法
     *
     * @param name 名称
     * @param code 代码
     */
    ApprovalStatusEnum(String name, Integer code) {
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
        ApprovalStatusEnum[] values = values();

        for (ApprovalStatusEnum data : values) {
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
