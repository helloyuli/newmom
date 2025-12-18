package com.cnatii.mom.common.third.dto.wage;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * @className: WageRoutePriceEntity
 * @description: 工序单价
 * @author: zhuangwj
 * @date: 2022/03/17
 **/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ThirdWageRoutePriceDto {
    /**
     * id
     */
    private Long id;

    /**
     * 部门名称
     */
    private String deptNm;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 部门代码
     */
    private String deptNo;

    /**
     * 工序类别代码
     */
    private String routeType;

    /**
     * 工序类别名称
     */
    private String routeTypeNm;

    /**
     * 工价
     */
    private BigDecimal price;

    /**
     * 工序名称
     */
    private String routeExplain;

    /**
     * 工序说明
     */
    private String routeNm;

    /**
     * 工序代码
     */
    private String routeNo;

    /**
     * key
     */
    private String dataKey;

    private String disabled = "0";
    private Long createDatetime;
    private Long updateDatetime;
}