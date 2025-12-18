package com.cnatii.mom.common.enums.result;

import lombok.Data;

/**
 * 枚举模型
 *
 * @author WangY
 * @date 2023 /09/06
 */
@Data
public class EnumModel {
    /**
     * 枚举code
     */
    private String code;

    /**
     * 枚举name
     */
    private String name;

    /**
     * 枚举buildCode
     */
    private String buildCode;

    /**
     * 枚举buildName
     */
    private String buildName;
}
