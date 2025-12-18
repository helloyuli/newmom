package com.cnatii.mom.common.enums.common;

import com.cnatii.mom.common.enums.crop.MeteStatusEnum;
import lombok.Getter;

/**
 *  排序状态
 *
 * @author WangY
 * @date 2023/10/25
 */
@Getter
public enum SortFlag {

    /**
     * asc
     */
    ASC("正序排列", "+"),
    /**
     * desc
     */
    DESC("倒序排列", "-");


    /**
     * asc标志
     */
    private final String ascFlag;
    /**
     * 名称
     */
    private final String name;

    /**
     * 构造方法
     *
     * @param name    名称
     * @param ascFlag asc标志
     */
    SortFlag(String name, String ascFlag) {
        this.ascFlag = ascFlag;
        this.name = name;
    }

    /**
     * 通过code返回Name
     *
     * @param ascFlag 正序状态
     * @return {@link String}
     */
    public static String getNameByCode(String ascFlag) {
        SortFlag[] values = values();

        for (SortFlag sortFlag : values) {
            if (sortFlag.getAscFlag().equals(ascFlag)) {
                return sortFlag.getName();
            }
        }
        return null;
    }

}
