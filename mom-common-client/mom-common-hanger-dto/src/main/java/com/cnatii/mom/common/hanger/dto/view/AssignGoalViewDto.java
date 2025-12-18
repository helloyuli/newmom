package com.cnatii.mom.common.hanger.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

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
public class AssignGoalViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 指定打站表主键
     */
    private String id;

    /**
     * 租户ID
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
     * 款号
     */
    private String modelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 颜色
     */
    private String color;

    /**
     * 吊挂衣架表主键
     */
    private String carrierId;

    /**
     * 衣架编号
     */
    private String carrierCode;

    /**
     * 衣架对应产线ID
     */
    private String lineId;

    /**
     * 衣架对应产线编码
     */
    private String lineCode;

    /**
     * 衣架对应产线名称
     */
    private String lineName;

    /**
     * 衣架对应当前站位ID
     */
    private String currentStationId;

    /**
     * 衣架对应当前站位编码
     */
    private String currentStationCode;

    /**
     * 衣架对应当前站位名称
     */
    private String currentStationName;

    /**
     * 指定打站目标站位ID
     */
    private String goalStationId;

    /**
     * 指定打站目标站位编码
     */
    private String goalStationCode;

    /**
     * 指定打站目标站位名称
     */
    private String goalStationName;

    /**
     * 完成状态(0未完成,1已完成)
     */
    private Integer finishStatus;

    /**
     * 完成状态Name值(0未完成,1已完成)
     */
    private String finishStatusName;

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

}
