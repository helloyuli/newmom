package com.cnatii.mom.common.product.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 裁剪计划裁次表DTO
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
public class ProductCropPlanTimesViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 裁剪计划详情表主键
     */
    private String id;

    /**
     * 裁剪计划主键
     */
    private String cropPlanId;

    /**
     * 拉布主键 ---> 针对非A卷布使用的
     */
    private String spreaderDetailId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 部位代码
     */
    private String partCode;


    /**
     * 部件代码备注
     * */
    private String partCodeMemo;

    /**
     * 工作指令单主键
     * */
    private String instructFormId;

    /**
     * 唛架批次主键
     * */
    private String markerBatchId;

    /**
     * 唛架批次
     * */
    private String markerBatchName;

    /**
     * 裁次
     */
    private Integer cropTimes;

    /**
     * 是否为主身面料(1-是,0-否)
     */
    private Boolean mainFlag;

    /**
     * 马克配比
     * */
    private Integer markerProp;

    /**
     * 马克合计
     * */
    private BigDecimal markerSum;

    /**
     * 总码量
     * */
    private BigDecimal yardSum;

    /**
     * 用码量
     * */
    private BigDecimal useYard;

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
     * 布种规格
     * */
    private String fabricSpecs;

    /**
     * 门幅
     * */
    private String materialWidth;

    /**
     * 克重
     * */
    private String materialWeight;

    /**
     * 裁次详情列表
     */
    private List<ProductCropPlanTimesDetailViewDto> timesDetailList;

    /**
     * 裁次详情展现列表
     * */
    private transient Object showTimesDetailList;

    /**
     * 裁剪单号
     * */
    private String cropCode;

    /**
     * 款式图
     * */
    private String image;

    /**
     * 品名
     * */
    private String styleClassifyName;

    /**
     * 款号
     * */
    private String modelCode;

    /**
     * 季节
     * */
    private String quarter;

    /**
     * 颜色
     * */
    private String color;

    /**
     * 布种规格含部位代码
     */
    private String fabricSpecStr;

    /**
     * 所有尺码
     * */
    private String allMeasure;

    /**
     * 物料编号
     * */
    private String materialNo;

    /**
     * 物料名称
     * */
    private String materialName;

    /**
     * 唛架床次
     * */
    private Integer markerBedNum;

    /**
     * 本次层数
     */
    private Integer currentStorey;

    /**
     * 流水id ---> 按照款式递增
     */
    private Integer flowingId;

    /**
     * 原来唛架长度
     */
    private BigDecimal historyMarkerLength;

    /**
     * 用码量
     * */
    private BigDecimal historyUseYard;


    /**
     * 停止使用状态使用状态  0-否   1-是
     */
    private Boolean  stopUseStatus;
}
