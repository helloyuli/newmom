package com.cnatii.mom.common.hanger.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 吊挂检修表DTO
 * </p>
 *
 * @author csy
 * @since 2023-12-04
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class OverhaulViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 吊挂检修主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 单件流ID
     */
    private String singleFlowId;

    /**
     * 单件流编码
     */
    private String singleFlowCode;

    /**
     * 衣架编号
     */
    private String carrierCode;

    /**
     * 检修类型(1:组检|2:返修:3:终检)
     */
    private Integer overhaulType;

    /**
     * 检修类型Name(1:组检|2:返修:3:终检)
     */
    private String overhaulTypeName;

    /**
     * 检修状态(0:瑕疵|默认1:合格)
     */
    private Boolean overhaulStatus;

    /**
     * 产线ID
     */
    private String lineId;

    /**
     * 产线ID
     */
    private String lineName;

    /**
     * 检修站位ID
     */
    private String stationId;

    /**
     * 检修站位编码
     */
    private String stationCode;

    /**
     * 检修站位名称
     */
    private String stationName;

    /**
     * 检修是否完成(0:否|1:是|2:废弃)
     */
    private Integer finishStatus;


    /**
     * 检修是否完成(0:否|1:是|2:废弃)
     */
    private String finishStatusName;

    /**
     * 检修疵点项数量
     */
    private Integer flawNum;

    /**
     * 检修疵点工序数量
     */
    private Integer processNum;

    /**
     * 检修次数(单件流检修次数)
     */
    private Integer overhaulNum;


    /**
     * 货号
     */
    private String articleNo;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 颜色
     */
    private String color;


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
     * 产线类型: 1线内, 2线外
     */
    private Integer lineType;

    /**
     * 产线类型Name: 1线内, 2线外
     */
    private String lineTypeName;


    /**
     * 日期
     */
    private LocalDate dayDate;


    /**
     * 维修次数
     */
    private Integer singleCount;
}
