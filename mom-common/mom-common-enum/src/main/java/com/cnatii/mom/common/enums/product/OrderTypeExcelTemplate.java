package com.cnatii.mom.common.enums.product;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
* @describe 销售订单导入模版订单类型
* @author sxm
* @date 2024/1/18 17:07
**/
@Getter
@AllArgsConstructor
public enum OrderTypeExcelTemplate{
    /**
     * 订单类型
     */
    ANTA_LARGE_CARGO ("01", "安踏大货", 0),
    KIDS("02", "童装", 1),
    A_PLUS("03", "A+", 2),
    FILA_LARGE_CARGO("04", "斐乐大货", 2),
    SPONSOR("05", "赞助", 3),
    XIAO_XIAO_NIU("06", "小笑牛", 1);

    /**
     * code
     */
    private final String code;

    /**
     * name
     */
    private final String name;

    /**
     * 尺码所属下标
     */
    private final Integer index;

    /**
     * 根据code获取index
     * @param code
     * @return
     */
    public static Integer getByCode(String code){
        for (OrderTypeExcelTemplate template : OrderTypeExcelTemplate.values()){
            if (template.code.equals(code)){
                return template.getIndex();
            }
        }
        return null;
    }
}
