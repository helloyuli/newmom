package com.cnatii.mom.product.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * <p>
 * 主计划-月度计划明细DTO
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MasterPlanMonthlyItemListViewDto implements Serializable {


    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 月度计划ID
     */
    private String masterPlanMonthlyId;

    /**
     * 班组名称
     */
    private String teamName;

    /**
     * 班组名称-cell配置
     */
    private transient Object teamName_cellConfig;

    /**
     * 款式code
     */
    private String modelCode;

    /**
     * 款式code-cell配置
     */
    private transient Object modelCode_cellConfig;

    /**
     * 品类名称
     */
    private String styleClassifyName;

    /**
     * 品类名称-cell配置
     */
    private transient Object styleClassifyName_cellConfig;


    /**
     * 计划数量
     */
    private Integer planTotalOutput;

    /**
     * 计划数量-cell配置
     */
    private transient Object planTotalOutput_cellConfig;

    /**
     * 货号(款号+色组)
     */
    private String articleNo;

    /**
     * 国家代码
     */
    private String countryCode;

    /**
     * 国家名称
     */
    private String countryName;

    /**
     * 交货时间
     */
    private LocalDate deliveryTime;

    /**
     * 尺码详情
     */
    private String measuresDetail;

    /**
     * 尺码数量
     */
    private Integer measuresQuantity;

    /**
     * 合计数量
     */
    private Integer totalQuantity;

    /**
     * 合计数量-cell配置
     */
    private transient Object totalQuantity_cellConfig;

    /**
     * 计划上线日期
     */
    private LocalDate planLaunchDate;

    /**
     * 计划（理论）下线日期
     */
    private LocalDate planOfflineDate;

}
