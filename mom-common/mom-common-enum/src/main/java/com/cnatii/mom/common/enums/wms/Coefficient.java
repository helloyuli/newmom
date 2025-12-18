package com.cnatii.mom.common.enums.wms;

import lombok.Getter;

/**
 * 应用码计算系数
 *
 * @author fyname
 * @date 2023/10/14
 */
@Getter
public enum Coefficient {

    /**
     * coefficient
     */
    COEFFICIENT("coefficient", "0.9144"),
    /**
     * path
     */
    WPATH("path","d:/img/"),
    /**
     * path
     */
    LPATH("path","/data/img/"),
    /**
     * pathzip
     */
    WZIP("pathzip","d:/zip/"),
    /**
     * pathzip
     */
    LZIP("pathzip","/data/zip/"),
    /**
     * Windows
     */
    WINDOWS("Windows","Windows"),
    /**
     * Linux
     */
    LINUX("Linux","Linux"),
    /**
     * 文件名
     */
    FILENAME("pathzip","imgs"),
    /**
     * 剪裁指令
     */
    MP("cropinstructformpost","cropinstructformpost");

    /**
     * 枚举值
     */
    private final String code;

    /**
     * 枚举描述
     */
    private final String value;

    /**
     * 构造方法
     *
     * @param code  枚举值
     * @param value 枚举描述
     */
    Coefficient(String code, String value) {
        this.code = code;
        this.value = value;
    }

}
