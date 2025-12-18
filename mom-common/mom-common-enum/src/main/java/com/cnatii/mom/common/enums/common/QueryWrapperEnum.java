package com.cnatii.mom.common.enums.common;

/**
 * The enum Query wrapper enum.
 *
 * @Author: zhuangwj
 * @Date: 2025-06-18
 */
public enum QueryWrapperEnum {

    /**
     * Like query wrapper enum.
     */
    LIKE(1),
    /**
     * Eq query wrapper enum.
     */
    EQ(2),
    /**
     * Ge query wrapper enum.
     */
    GE(3),
    /**
     * Le query wrapper enum.
     */
    LE(4),
    /**
     * In query wrapper enum.
     */
    IN(5),
    /**
     * NOTIN query wrapper enum.
     */
    NOTIN(6),
    /**
     * ISNULL query wrapper enum.
     */
    ISNULL(7),
    /**
     * isNotNull query wrapper enum.
     */
    ISNOTNULL(8),
    /**
     * NE query wrapper enum.
     */
    NE(9),
    /**
     * GT query wrapper enum.
     */
    GT(10),
    /**
     * LT query wrapper enum.
     */
    LT(11);

    private final int value;

    QueryWrapperEnum(int value) {
        this.value = value;
    }

    /**
     * Value int.
     *
     * @return the int
     */
    public int value() {
        return this.value;
    }

}
