package com.cnatii.mom.common.hanger.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 吊挂指定打站记录表DTO
 * </p>
 *
 * @author csy
 * @since 2023-12-06
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class AssignGoalQueryDto extends CommonQueryDto implements Serializable {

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
     * 指定打站表主键
     */
    private String id;

    /**
     * 指定打站表主键列表
     */
    private List<String> idList;

    /**
     * 租户ID
     */
    private String tenantId;
    /**
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 单件流ID
     */
    private String singleFlowId;
    /**
     * 精准匹配
     */
    private String eqSingleFlowId;

    /**
     * 单件流编码
     */
    private String singleFlowCode;
    /**
     * 精准匹配
     */
    private String eqSingleFlowCode;

    /**
     * 款号
     */
    private String modelCode;
    /**
     * 精准匹配
     */
    private String eqModelCode;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 精准匹配
     */
    private String eqArticleNo;

    /**
     * 尺码
     */
    private String measures;
    /**
     * 精准匹配
     */
    private String eqMeasures;

    /**
     * 颜色
     */
    private String color;
    /**
     * 精准匹配
     */
    private String eqColor;

    /**
     * 吊挂衣架表主键
     */
    private String carrierId;
    /**
     * 精准匹配
     */
    private String eqCarrierId;

    /**
     * 衣架编号
     */
    private String carrierCode;
    /**
     * 精准匹配
     */
    private String eqCarrierCode;

    /**
     * 衣架对应产线ID
     */
    private String lineId;
    /**
     * 精准匹配
     */
    private String eqLineId;

    /**
     * 衣架对应产线编码
     */
    private String lineCode;
    /**
     * 精准匹配
     */
    private String eqLineCode;

    /**
     * 衣架对应产线名称
     */
    private String lineName;
    /**
     * 精准匹配
     */
    private String eqLineName;

    /**
     * 衣架对应当前站位ID
     */
    private String currentStationId;
    /**
     * 精准匹配
     */
    private String eqCurrentStationId;

    /**
     * 衣架对应当前站位编码
     */
    private String currentStationCode;
    /**
     * 精准匹配
     */
    private String eqCurrentStationCode;

    /**
     * 衣架对应当前站位名称
     */
    private String currentStationName;
    /**
     * 精准匹配
     */
    private String eqCurrentStationName;

    /**
     * 指定打站目标站位ID
     */
    private String goalStationId;
    /**
     * 精准匹配
     */
    private String eqGoalStationId;

    /**
     * 指定打站目标站位编码
     */
    private String goalStationCode;
    /**
     * 精准匹配
     */
    private String eqGoalStationCode;

    /**
     * 指定打站目标站位名称
     */
    private String goalStationName;
    /**
     * 精准匹配
     */
    private String eqGoalStationName;

    /**
     * 创建人
     */
    private String creator;
    /**
     * 精准匹配
     */
    private String eqCreator;

    /**
     * 完成状态(0未完成,1已完成)
     */
    private Integer finishStatus;
    /**
     * 精准匹配
     */
    private Integer eqFinishStatus;


    /**
     * 创建人名称
     */
    private String createName;
    /**
     * 精准匹配
     */
    private String eqCreateName;

    /**
     * 修改人
     */
    private String updater;
    /**
     * 精准匹配
     */
    private String eqUpdater;

    /**
     * 修改人名称
     */
    private String updateName;
    /**
     * 精准匹配
     */
    private String eqUpdateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 创建时间区间
     */
    private List<String> createTimeList;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;
}
