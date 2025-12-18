package com.cnatii.mom.common.enums.account;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 操作类型(1-角色员工调整,2-角色权限调整)
 *
 * @author WangY
 * @date 2024/03/11
 */
@Getter
public enum OperateType  implements EnumMessage {
    /**
     * 角色员工调整
     */
    PERSON("角色员工调整", 1),

    /**
     * 角色权限调整
     */
    ROLE("角色权限调整", 2);

    /**
     * 代码
     */
    private final Integer code;

    /**
     * 名称
     */
    private final String name;

    /**
     * 操作类型
     *
     * @param name 名称
     * @param code 密码
     */
    OperateType(String name, Integer code) {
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
        OperateType[] values = values();

        for (OperateType operateType : values) {
            if (operateType.getCode().equals(code)) {
                return operateType.getName();
            }
        }
        return null;
    }

    /**
     * 获取值
     *
     * @return {@link String }
     */
    @Override
    public String getValue() {
        return String.valueOf(this.code);
    }

    /**
     * 生成代码
     *
     * @return {@link String }
     */
    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    /**
     * 生成名称
     *
     * @return {@link String }
     */
    @Override
    public String buildName() {
        return this.name;
    }
}
