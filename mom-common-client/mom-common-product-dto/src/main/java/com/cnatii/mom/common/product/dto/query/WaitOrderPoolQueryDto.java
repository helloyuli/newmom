package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 待排产订单池主表DTO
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
public class WaitOrderPoolQueryDto extends CommonQueryDto implements Serializable {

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
     * 最早订单交期
     */
    private LocalDate firstOrderDeliveryTime;
    /**
     * 待排产订单池主表id
     */
    private String id;
    private String neId;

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
     * 精准匹配
     */
    private String eqStyleClassifyName;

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
     * 精准匹配
     */
    private String eqQuarterDictionaryDetailCode;

    /**
     * 阶段-字典表详情-name
     */
    private String stageDictionaryDetailName;

    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailCode;


    /**
     * 上下装-字典表详情-code
     */
    private String udClothingDictionaryDetailCode;

    /**
     * 上下装-字典表详情-name
     */
    private String udClothingDictionaryDetailName;

    /**
     * 针梭织-字典表详情-code
     */
    private String knitWovenDictionaryDetailCode;

    /**
     * 针梭织-字典表详情-name
     */
    private String knitWovenDictionaryDetailName;

    /**
     * SAH
     */
    private BigDecimal sah;

    /**
     * 订单总数
     */
    private Integer totalOrderNum;

    /**
     * 生产排查状态
     */
    private Integer produceStatus;
    private List<Integer> produceStatusList;

    /**
     * 绑定状态 1-未绑定  2-已绑定  3-绑定其他
     */
    private Integer bindStatus;
    private List<Integer> bindStatusList;

    /**
     * 绑定其他待排订单主id(1,2,3)
     */
    private String waitOrderPoolIdJoint;

    /**
     * 阶段汇总(大货/预下单/补单)
     */
    private String stageDictionaryDetailNameJoint;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 待排产订单池主表合并id
     */
    @QueryWrapperConfig(ignore = true)
    private String waitOrderPoolId;

}
