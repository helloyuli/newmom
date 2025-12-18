package com.cnatii.mom.common.enums.account;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 端
 *
 * @author WangY
 * @date 2024/09/25
 */
@Getter
public enum Client implements EnumMessage {

    /**
     * PC
     */
    PC("PC", "e5cd7e4891bf95d1d19206ce24a7b32e"),
    /**
     * PDA
     */
    PDA("PDA", "dd7a20e0c0ad09d1955cd3447480a29e"),
    /**
     * 移动端
     * */
    MOBILE("MOBILE", "6847bdf1f60413c633c3b40325b3ed70"),
    /**
     * 平板
     */
    PAD("PAD", "b77b31b6a38c22afc5a15cfdfd9216e7");

    private final String code;
    private final String name;

    Client(String name, String code) {
        this.code = code;
        this.name = name;
    }

    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(String code) {
        Client[] values = values();

        for (Client client : values) {
            if (client.getCode().equals(code)) {
                return client.getName();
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
        return this.code;
    }

    @Override
    public String buildName() {
        return this.name;
    }

}
