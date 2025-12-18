package com.cnatii.mom.common.enums.pdm;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 样衣库借出状态
 *
 */
@Getter
public enum LendStatus implements EnumMessage {

    /**
     * 借入
     */
    BORROW("借入", 0),

    /**
     * 归还
     */
    RETURN("归还", 1),

    /**
     * 借出
     */
    LEND("借出", 2);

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
    LendStatus(String name, Integer code) {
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
        LendStatus[] values = values();

        for (LendStatus data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
            }
        }
        return null;
    }

    /**
     * 获取code
     *
     * @return {@link String}
     */
    @Override
    public String getValue() {
        return String.valueOf(this.code);
    }

    /**
     * 获取name
     *
     * @return {@link String}
     */
    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    /**
     * 获取name
     *
     * @return {@link String}
     */
    @Override
    public String buildName() {
        return this.name;
    }
}
