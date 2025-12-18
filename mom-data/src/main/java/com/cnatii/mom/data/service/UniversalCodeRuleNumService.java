package com.cnatii.mom.data.service;

import java.util.List;

/**
 * <p>
 * 单号记录 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-15
 */
public interface UniversalCodeRuleNumService {
    /**
     * 获取一般流水号
     *
     * @param num 流水号位数
     * @return general code
     */
    String getGeneralCode(String code, int num);


    /**
     * 获取指定数量的编号
     *
     * @param code 编码规则的唯一标识符
     * @param num  the num
     * @return b codes
     */
    List<String> getCodeList(String code, int num);

    /**
     * 获取单个编号
     *
     * @param code 编码规则的唯一标识符
     * @return b code
     */
    String getCode(String code);
}
