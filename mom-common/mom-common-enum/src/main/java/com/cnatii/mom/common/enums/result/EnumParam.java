package com.cnatii.mom.common.enums.result;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 枚举工具类中方法的参数
 *
 * @author WangY
 * @date 2023 /09/06
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EnumParam {
    /**
     * 枚举类
     */
    private String model;

    /**
     * 枚举类中字段名称
     */
    private String shortName;

    private List<String> codeList;

    public EnumParam(String model, String shortName) {
        this.model = model;
        this.shortName = shortName;
    }
}
