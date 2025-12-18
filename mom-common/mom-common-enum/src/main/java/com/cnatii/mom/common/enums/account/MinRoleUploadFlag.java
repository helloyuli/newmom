package com.cnatii.mom.common.enums.account;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 最小权限功能上线状态(0-未上线,1-已上线)
 *
 * @author WangY
 * @date 2024/03/12
 */
@Getter
public enum MinRoleUploadFlag implements EnumMessage {


    /**
     * 未上线
     */
    NO("未上线", 0),

    /**
     * 已上线
     */
    YES("已上线", 1);

    /**
     * 代码
     */
    private final Integer code;

    /**
     * 名称
     */
    private final String name;

    /**
     * 构造函数
     *
     * @param name 名称
     * @param code 代码
     */
    MinRoleUploadFlag(String name, Integer code) {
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
        MinRoleUploadFlag[] values = values();

        for (MinRoleUploadFlag minRoleUploadFlag : values) {
            if (minRoleUploadFlag.getCode().equals(code)) {
                return minRoleUploadFlag.getName();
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
