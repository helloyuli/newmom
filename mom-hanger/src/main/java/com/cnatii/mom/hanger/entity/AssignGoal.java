package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 吊挂指定打站记录表
 * </p>
 *
 * @author csy
 * @since 2023-12-06
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class AssignGoal extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 指定打站表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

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

}
