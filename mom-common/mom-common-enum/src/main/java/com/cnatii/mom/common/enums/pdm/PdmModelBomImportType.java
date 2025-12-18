package com.cnatii.mom.common.enums.pdm;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 扫描码类型
 *
 * @author csy
 * @date 2023/09/13
 */
@Getter
@AllArgsConstructor
public enum PdmModelBomImportType implements EnumMessage {

    CHANG_TING_ANTA("1", "长汀安踏"),
    TONG_AN_ANTA("2", "通安安踏");


    private final String code;
    private final String name;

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
