package com.cnatii.mom.common.enums.account;

import lombok.Getter;

/**
 * 部门类型枚举
 *
 * @author zhuangwj
 * @date 2023/12/11
 */
@Getter
public enum DeptTypeEnum {
    /**
     * 车间
     */
    WORKSHOP("车间", 0),
    /**
     * 部门
     */
    DEPT("部门", 1),
    /**
     * 班组
     */
    WORKTEAM("班组", 2);
    private final Integer code;
    private final String name;

    DeptTypeEnum(String name, Integer code) {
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
        DeptTypeEnum[] values = values();

        for (DeptTypeEnum userStatusEnum : values) {
            if (userStatusEnum.getCode().equals(code)) {
                return userStatusEnum.getName();
            }
        }
        return null;
    }

}
