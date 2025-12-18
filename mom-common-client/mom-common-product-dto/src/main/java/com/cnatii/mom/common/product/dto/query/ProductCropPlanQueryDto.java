package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 裁剪计划主表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ProductCropPlanQueryDto extends CommonQueryDto implements Serializable {

    @Serial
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
     * 裁剪计划主表
     */
    private String id;

    /**
     * 裁剪计划主表列表
     */
    private List<String> idList;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式主键列表
     */
    private List<String> modelIdList;

    /**
     * 精准匹配
     */
    private String eqModelId;

    /**
     * 裁剪单号
     */
    private String cropCode;
    /**
     * 精准匹配
     */
    private String eqCropCode;

    /**
     * 工作指令单主键
     */
    private String instructFormId;
    private List<String> instructFormIdList;
    /**
     * 精准匹配
     */
    private String eqInstructFormId;

    /**
     * 工作指令单号
     */
    private String instructFormCode;
    /**
     * 精准匹配
     */
    private String eqInstructFormCode;

    /**
     * 通用损耗
     */
    private BigDecimal generalLoss;

    /**
     * 状态(0-待处理,1-待下发,2-已下发,3-已撤回)
     */
    private Integer status;

    /**
     * 裁剪类型(0常规裁|1补裁)
     */
    private Boolean cropType;

    /**
     * 补裁状态(0部分补裁|1全部补裁)
     */
    private Boolean restockStatus;

    /**
     * 原计划主键
     */
    private String originPlanId;

    /**
     * 下发数量
     */
    private Integer distributeQuality;
    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 季度
     */
    @QueryWrapperConfig(ignore = true)
    private String quarter;

    /**
     * 阶段
     */
    @QueryWrapperConfig(ignore = true)
    private String stage;

    /**
     * 品类主键
     */
    @QueryWrapperConfig(ignore = true)
    private String styleClassify;

    /**
     * 款号
     */
    @QueryWrapperConfig(ignore = true)
    private String modelCode;

    /**
     * 工作指令单国家
     */
    @QueryWrapperConfig(ignore = true)
    private String country;

    /**
     * 材料编码(基础数据-物料code)
     */
    @QueryWrapperConfig(ignore = true)
    private String materialCode;

    /**
     * 材料名称(基础数据-物料name)
     */
    @QueryWrapperConfig(ignore = true)
    private String materialName;

    /**
     * 颜色
     */
    @QueryWrapperConfig(ignore = true)
    private String color;


    /**
     * 唛架批次编码-->对应的是订单批次
     */
    @QueryWrapperConfig(ignore = true)
    private String batchNo;


    @QueryWrapperConfig(ignore = true)
    private String likeModelCode;
}
