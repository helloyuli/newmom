package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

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
 * 裁剪计划裁次详情表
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
public class CropPlanTimesDetail extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 裁剪计划裁次详情表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 裁剪计划主键
     */
    private String cropPlanId;

    /**
     * 裁剪计划裁次表主键
     */
    private String cropPlanTimesId;

    /**
     * 裁次
     * */
    private Integer cropTimes;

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
     * 尺码
     */
    private String measures;

    /**
     * 接图张数
     */
    private Integer imageNum;

    /**
     * 唛架配比
     */
    private Integer sizeMarker;


    /**
     * 唛架长度
     * */
    private BigDecimal markerLength;

    /**
     * 本次层数
     */
    private Integer currentStorey;

    /**
     * 码长
     * */
    private BigDecimal yardLength;

    /**
     * 马克长(损耗)
     * */
    private BigDecimal markerPropLength;

    /**
     * 用码量
     * */
    private BigDecimal useMarker;



    /**
     * 工作指令单关联顺序号
     * */
    private String sortNumber;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

    /**
     * 工作指令单裁剪信息设置表主键
     * */
    private String instructFormCropInfoId;

    /**
     * A布顺序号以及对应件数
     * */
    private String sortQuality;

    /**
     * yd码
     * */
    private BigDecimal ydYard;


    /**
     * 历史码长
     */
    private BigDecimal historyYardLength;

    /**
     * 历史用码量
     * */
    private BigDecimal historyUseMarker;


    /**
     * 历史马克长(损耗)
     */
    private BigDecimal historyMarkerPropLength;

    /**
     * 历史唛架长度
     * */
    private BigDecimal historyMarkerLength;

    /**
     * 历史 yd码
     * */
    private BigDecimal historyYdYard;

    /**
     * 停止使用状态使用状态  0-否   1-是
     */
    private Boolean  stopUseStatus;

    /**
     * 编号
     */
    private String code;
}
