package com.cnatii.mom.common.third.dto.wage;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

/**
 * @className: WageRouteInfo
 * @description: 工序档案
 * @author: zhuangwj
 * @date: 2022/03/17
 **/
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ThirdWageRouteInfoDto {
    /**
     * id
     */
    private String guid;

    /**
     * 车缝标识,0表示不是车缝；1表示是车缝
     */
    private String CmFlag;

    /**
     * 工序组
     */
    private String SeqGroup;

    /**
     * 标准生产用时
     */
    private String sAM;

    /**
     * 价格
     */
    private BigDecimal price;

    /**
     * 工序代码
     */
    private String seqCode;

    /**
     * 工序名称
     */
    private String seqName;

    /**
     * 工序名称
     */
    private String seqShortName;

    /**
     * 工序类别名称
     */
    private String seqTypeName;

    /**
     * 工序类别代码
     */
    private String seqTypeCode;

    /**
     *
     */
    private String seqTypeGuid;
    /**
     * 工序级别名称
     */
    private String seqLevelName;
    /**
     * 工序级别代号
     */
    private String seqLevelCode;
    /**
     * 工序级别名称
     */
    private String seqLevelGuid;
    /**
     * 缝纫技术代码
     */
    private String sewTechCode;
    /**
     * 缝纫技术名称
     */
    private String sewTechName;
    /**
     * 匹配类别名称
     */
    private String machTypeName;
    /**
     * 匹配类别代码
     */
    private String machTypeCode;
}