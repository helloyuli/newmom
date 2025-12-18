package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

/**
 * <p>
 * 裁剪计划裁次表
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class CropPlanTimes extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 裁剪计划详情表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;
    /**
     * 裁剪计划主键
     */
    private String cropPlanId;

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
     * 唛架长度
     * */
    private BigDecimal markerLength;



    /**
     * 本次层数
     */
    private Integer currentStorey;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

    /**
     * 裁剪单号
     * */
    private String cropCode;

    /**
     * 唛架床次
     * */
    private Integer markerBedNum;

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
