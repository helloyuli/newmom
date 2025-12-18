package com.cnatii.mom.common.enums.crop;

import lombok.Getter;

/**
 * 拉布状态
 *
 * @author fyname
 * @date 2023/09/22
 */
@Getter
public enum SpreaderStatus {

    /**
     * 最新需求，裁剪任务支持分配层数之后，裁剪任务只有  待分配(没有分配或者没有分配完成) 待拉布(全部分配) 已拉布(全部拉布)  部分拉布(任务层数部分拉布)
     */
    /**
     * 待分配
     */
    WAITALLOCATION("待分配", 0),

    /**
     * 待拉布
     */
    WAITSPREADER("待拉布", 1),

    /**
     * 已拉布
     */
    ONSPREADER("已拉布", 2),

    /**
     * 部分拉布
     */
    PARTSPREADER("部分拉布", 3),

    /**
     * 终止
     */
    TERMINATE("终止", 4);

    /**
     * 状态码
     */
    private final String code;

    /**
     * 状态值
     */
    private final Integer value;

    /**
     * 构造方法
     *
     * @param code  状态码
     * @param value 状态值
     */
    SpreaderStatus(String code, Integer value) {
        this.code = code;
        this.value = value;
    }

    /**
     * 根据状态值获取状态码
     *
     * @param value 状态值
     * @return 状态码
     */
    public static String getNameByCode(Integer value) {
        SpreaderStatus[] values = values();

        for (SpreaderStatus spreaderStatus : values) {
            if (spreaderStatus.getValue().equals(value)) {
                return spreaderStatus.getCode();
            }
        }
        return null;
    }

    /**
     * 获取代码
     *
     * @return {@link String }
     */
    public String getCode() {
        return code;
    }

    /**
     * 获取值
     *
     * @return {@link Integer }
     */
    public Integer getValue() {
        return value;
    }
}
