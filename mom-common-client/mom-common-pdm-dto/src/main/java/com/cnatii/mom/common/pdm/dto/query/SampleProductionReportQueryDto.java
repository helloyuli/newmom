package com.cnatii.mom.common.pdm.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 样衣产量报表表DTO
 * </p>
 *
 * @author hhm
 * @since 2025-07-09
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class SampleProductionReportQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;


    /**
     * 款号
     */
    private String modelCode;


    /**
     * 品名
     */
    private String styleClassifyName;


    /**
     * 品牌
     */
    private String brandName;


    /**
     * 季度
     */
    private String quarterDictionaryDetailName;


    /**
     * 阶段
     */
    private String stageDictionaryDetailName;




    /**
     * 品检报工数
     */
    private Integer inspectionWorkHoursReport;

    /**
     * 报工月份
     */
    private String reportMonth;


    /**
     * 车缝单价
     */
    private BigDecimal sewingUnitPrice;

    /**
     * 样品倍数
     */
    private Integer sampleMultiple;

    /**
     * 样品单价
     */
    private BigDecimal sampleUnitPrice;

    /**
     * 总工价
     */
    private BigDecimal totalCost;

    /**
     * 创建人
     */
    private String creator;


    /**
     * 创建人名称
     */
    private String createName;


    /**
     * 修改人
     */
    private String updater;


    /**
     * 修改人名称
     */
    private String updateName;


    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;
    /**
     * 款号列表（批量）
     */
    private List<String> modelCodeList;

    /**
     * 品名列表（批量）
     */
    private List<String> styleClassifyNameList;

    /**
     * 品牌列表（批量）
     */
    private List<String> brandNameList;

    /**
     * 季度列表（批量）
     */
    private List<String> quarterDictionaryDetailNameList;

    /**
     * 阶段列表（批量）
     */
    private List<String> stageDictionaryDetailNameList;

    /**
     * 报工月份列表（批量）
     */
    private List<String> reportMonthList;
    @QueryWrapperConfig(ignore = true)
    private String brandId;
    @QueryWrapperConfig(ignore = true)
    private List<String> brandIdList;
    @QueryWrapperConfig(ignore = true)
    private String quarterDictionaryDetailCode;
    @QueryWrapperConfig(ignore = true)
    private List<String> quarterDictionaryDetailCodeList;
    @QueryWrapperConfig(ignore = true)
    private String stageDictionaryDetailCode;
    @QueryWrapperConfig(ignore = true)
    private List<String> stageDictionaryDetailCodeList;

}
