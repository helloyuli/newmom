package com.cnatii.mom.common.enums.account;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 权限到期类型,(1-一个月,2-三个月,3-六个月,4-一年)
 *
 * @author WangY
 * @date 2024/04/01
 */
@Getter
public enum RoleExpireType implements EnumMessage {


    /**
     * 一个月
     */
    ONE_MONTH("一个月", 1),
    /**
     * 三个月
     */
    THREE_MONTH("三个月", 2),
    /**
     * 六个月
     */
    SIX_MONTH("六个月", 3),
    /**
     * 一年
     */
    ONE_YEAR("一年", 4),;

    /**
     * 密码
     */
    private final Integer code;

    /**
     * 密码
     */
    private final String name;

    /**
     * 构造函数
     *
     * @param name 名字
     * @param code 代码
     */
    RoleExpireType(String name, Integer code) {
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
        RoleExpireType[] values = values();

        for (RoleExpireType operateType : values) {
            if (operateType.getCode().equals(code)) {
                return operateType.getName();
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
