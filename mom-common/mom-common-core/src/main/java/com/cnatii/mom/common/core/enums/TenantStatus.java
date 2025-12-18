package com.cnatii.mom.common.core.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 用户状态
 *
 * @author LionLi
 */
@Getter
@AllArgsConstructor
public enum TenantStatus {
    /**
     * 正常
     */
    OK((byte) 0, "正常"),
    /**
     * 停用
     */
    DISABLE((byte) 1, "停用"),
    /**
     * 删除
     */
    DELETED((byte) 2, "删除");

    private final Byte code;
    private final String info;

}
