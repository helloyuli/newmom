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
public enum YieldApproveStatus implements EnumMessage {

    /**
     * 冻结
     */
    FREEZE("冻结", -1),
    /**
     * Init yield approve status.
     */
    INIT("未提交", 0),
    /**
     * Submit yield approve status.
     */
    SUBMIT("待审核", 1),
    /**
     * Approve yield approve status.
     */
    APPROVE("已审核", 2),

    /**
     * Approve yield approve status.
     */
    REJECT("驳回", 3),
    /**
     * End yield approve status.
     */
    END("上传工资系统", 99);
    private final Integer code;
    private final String name;

    YieldApproveStatus(String name, Integer code) {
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
        YieldApproveStatus[] values = values();

        for (YieldApproveStatus data : values) {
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
