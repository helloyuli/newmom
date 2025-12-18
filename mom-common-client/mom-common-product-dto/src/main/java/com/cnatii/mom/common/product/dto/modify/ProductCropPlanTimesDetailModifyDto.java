package com.cnatii.mom.common.product.dto.modify;

import lombok.Data;
import lombok.Builder;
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
public class ProductCropPlanTimesDetailModifyDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 裁剪计划裁次详情表主键
     */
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
     * 指令单序号
     */
    private Integer instructFormDetailId;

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
     * 顺序号列表
     * */
    private List<Integer> sortList;

    /**
     * 工作指令单关联顺序号
     * */
    private String sortNumber;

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
     * 编号
     */
    private String code;
}
