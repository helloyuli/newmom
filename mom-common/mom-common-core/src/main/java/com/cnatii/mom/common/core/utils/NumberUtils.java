package com.cnatii.mom.common.core.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * 计算工具类
 * @author Coke
 */
public class NumberUtils {

    public static String calculatorNumber(BigDecimal a, int b) {
        if (Objects.isNull(a)) {
            return null;
        }
        // 乘以整数
        BigDecimal result = a.multiply(BigDecimal.valueOf(b));
        // 保留小数点后两位
        result = result.setScale(2, RoundingMode.HALF_UP);
        return result.toString();
    }

}
