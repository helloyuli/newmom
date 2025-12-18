package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 *
 * </p>
 *
 * @author WangY
 * @since 2025-03-24
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class PrePlanMeetingWorkshop extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 会议ID
     */
    private String meetingId;


    /**
     * 车间负责人ID
     */
    private String userId;


    /**
     * 车间负责人名称
     */
    private String userName;


    /**
     * 车间ID
     */
    private String workshopId;


    /**
     * 车间编码
     */
    private String workshopCode;


    /**
     * 车间名称
     */
    private String workshopName;


}
