package com.cnatii.mom.common.third.dto.wage;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * @className: WageEmpDailyOutputVO
 * @description: 员工日产量
 * @author: zhuangwj
 * @date: 2022/03/17
 **/
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ThirdWageEmpDailyOutputDto {
    /**
     * id
     */
    private Long id;

    /**
     * 小组名称
     */
    private String groupNm;

    /**
     * 小组代码
     */
    private String groupNo;

    /**
     * 日期
     */
    private Long outputDate;

    /**
     * 工号
     */
    private String jobNo;

    /**
     * 姓名
     */
    private String empNm;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 工序类别代码
     */
    private String routeType;

    /**
     * 工序类别名称
     */
    private String routeTypeNm;

    /**
     * 工序名称
     */
    private String routeExplain;

    /**
     * 工序代码
     */
    private String routeNo;

    /**
     * 数量
     */
    private Integer qty;

    /**
     * key
     */
    private String dataKey;

    private String disabled;

    private Long createDatetime;

    private Long updateDatetime;
}