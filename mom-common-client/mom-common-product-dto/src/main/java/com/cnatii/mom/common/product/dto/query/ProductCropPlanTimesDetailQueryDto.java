package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 裁剪计划裁次详情表DTO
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
public class ProductCropPlanTimesDetailQueryDto implements Serializable {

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
     * 裁剪计划裁次详情表主键
     */
    private String id;

    /**
     * 裁剪计划裁次详情表主键列表
     */
    private List<String> idList;

    /**
     * 裁剪计划主键
     */
    private String cropPlanId;
    /**
     * 精准匹配
     */
    private String eqCropPlanId;

    /**
     * 裁剪计划裁次表主键
     */
    private String cropPlanTimesId;

    /**
     * 裁剪计划裁次主键列表
     */
    private List<String> cropPlanTimesIdList;

    /**
     * 精准匹配
     */
    private String eqCropPlanTimesId;

    /**
     * 指令单序号
     */
    @QueryWrapperConfig(ignore = true)
    private Integer instructFormDetailId;

    /**
     * 款式主键
     */
    private String modelId;
    /**
     * 精准匹配
     */
    private String eqModelId;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 精准匹配
     */
    private String eqArticleNo;

    /**
     * 部位代码
     */
    private String partCode;
    private String nePartCode;
    /**
     * 精准匹配
     */
    private String eqPartCode;

    /**
     * 尺码
     */
    private String measures;
    private List<String> measuresList;
    /**
     * 精准匹配
     */
    private String eqMeasures;

    /**
     * 接图张数
     */
    private Integer imageNum;

    /**
     * 唛架配比
     */
    private Integer sizeMarker;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 唛架批次主键
     * */
    private String markerBatchId;

    /**
     * 工作指令单裁剪信息设置表主键
     * */
    private String instructFormCropInfoId;

    /**
     * 工作指令单裁剪信息设置表主键
     * */
    private List<String> instructFormCropInfoIdList;

    /**
     * 停止使用状态使用状态  0-否   1-是
     */
    private Boolean  stopUseStatus;

    /**
     * 编号
     */
    private String code;
}
