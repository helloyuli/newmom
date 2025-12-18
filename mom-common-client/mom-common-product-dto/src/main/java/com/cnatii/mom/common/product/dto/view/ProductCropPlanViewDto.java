package com.cnatii.mom.common.product.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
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
public class ProductCropPlanViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 裁剪计划主表
     */
    private String id;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式主键，前端使用字段
     * */
    private String styleId;

    /**
     * 裁剪单号
     */
    private String cropCode;

    /**
     * 工作指令单主键
     */
    private String instructFormId;

    /**
     * 工作指令单号
     */
    private String instructFormCode;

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
     * 裁剪类型名称
     * */
    private String cropTypeName;

    /**
     * 补裁状态(0部分补裁|1全部补裁)
     */
    private Boolean restockStatus;

    /**
     * 原计划主键
     */
    private String originPlanId;

    /**
     * 状态名称
     * */
    private String statusName;

    /**
     * 下发数量
     * */
    private Integer distributeQuality;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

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
     * 款号
     */
    private String modelCode;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 季度
     */
    private String quarterDictionaryDetailName;

    /**
     * 阶段
     */
    private String stageDictionaryDetailName;

    /**
     * 动态按钮的状态
     * */
    private Integer btnsStatus;


    /**
     * 款式对象列表
     */
    private List<ModelViewDto> modelList;

    /**
     * 颜色层级列表
     */
    private List<ProductCropPlanColorStoreyViewDto> colorList;

    /**
     * 用量合计
     * */
    private List<ProductCropPlanSumViewDto> sumList;

    /**
     * 用量总计
     * */
    private BigDecimal allSum;

    /**
     * 工作指令单国家
     */
    private String  country;
}
