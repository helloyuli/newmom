package com.cnatii.mom.common.product.dto.query;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 待排产订单池订单明细表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-05-24
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class WaitOrderPoolItemQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 待排产订单池主表id
     */
    private String id;

    /**
     * 待排产订单池主表id列表
     */
    private List<String> idList;


    /**
     * 款式主键
     */
    private String modelId;
    private List<String> modelIdList;


    /**
     * 款式code
     */
    private String modelCode;


    /**
     * 品类主键
     */
    private String styleClassifyId;


    /**
     * 品类-name
     */
    private String styleClassifyName;

    /**
     * 基础数据品牌-主键
     */
    private String brandId;


    /**
     * 品牌-name
     */
    private String brandName;

    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;

    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;


    /**
     * 阶段-字典表详情-name
     */
    private String stageDictionaryDetailName;

    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailCode;


    /**
     * SAH
     */
    private BigDecimal sah;

    /**
     * 订单总数
     */
    private Integer totalOrderNum;

    /**
     * 销售订单id
     */
    private String orderId;


    /**
     * 待排产订单池主表合并id
     */
    private String waitOrderPoolId;
    private List<String> waitOrderPoolIdList;


    /**
     * 待排产订单池主表合并id
     */
    private String waitOrderPoolMergeId;
    private List<String> waitOrderPoolMergeIdList;





    /**
     * 合同交期
     */
    private LocalDate contractDeliveryTime;

    /**
     * 订单交期
     */
    private LocalDate orderDeliveryTime;

    /**
     * 面料交期
     */
    private LocalDate fabricDeliveryTime;

    /**
     * 辅料交期
     */
    private LocalDate materialDeliveryTime;

    /**
     * 订单数量
     */
    private Integer orderNum;

    /**
     * 预下单已排(开始)数量
     */
    private Integer startOrderNum;

    /**
     * 预排产数量
     */
    private Integer budgetOrderNum;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
