package com.cnatii.mom.common.product.dto.add;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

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
public class ProductCropPlanTimesAddDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 裁剪计划主键
     */
    private String cropPlanId;

    /**
     * 裁剪计划裁次主键
     * */
    private String cropPlanTimesId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式主键, 前端需要字段
     * */
    private String styleId;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 部位代码
     */
    private String partCode;

    /**
     * 部位代码备注
     * */
    private String partCodeMemo;

    /**
     * 工作指令单主键
     * */
    private String instructFormId;

    /**
     * 工作指令单床次
     * */
    private Integer instructFormBedNum;

    /**
     * 唛架批次主键
     * */
    private String markerBatchId;

    /**
     * 唛架批次
     * */
    private String markerBatchName;

    /**
     * 唛架床次
     */
    private Integer markerBedNum;

    /**
     * 裁次
     */
    private Integer cropTimes;

    /**
     * 是否为主身面料(1-是,0-否)
     */
    private Boolean mainFlag;

    /**
     * 裁剪指令单号
     */
    private String cropInstructFormCode;

    /**
     * 裁剪指令单顺序号
     */
    private String cropInstructFormSort;



    /**
     * 唛架长度
     * */
    private BigDecimal markerLength;

    /**
     * 本次层数
     */
    private Integer currentStorey;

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
     * 动态表格
     * */
    private transient Object tableConfig;

    /**
     * 数据类型(1-工作指令单,2-唛架配比)
     * */
    private Integer dataType;

    /**
     * 裁剪单号
     * */
    private String cropCode;

    /**
     * 租户编号
     */
    private String tenantId;

    /**
     * 流水id ---> 按照款式递增
     */
    private Integer flowingId;

    /**
     * 原来唛架长度
     */
    private BigDecimal historyMarkerLength;

    /**
     * 停止使用状态使用状态  0-否   1-是
     */
    private Boolean  stopUseStatus;
}
