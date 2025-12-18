package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 款式-加工方案-工段分配表
 * </p>
 *
 * @author hcy
 * @since 2023-12-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ModelWorkshopAllocation extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 款式加工方案裁片流向主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 款式基础信息主键
     */
    private String modelId;

    /**
     * 款式加工方案主键
     */
    private String workSchemeId;

    /**
     * 责任人id
     */
    private String accountUserId;

    /**
     * 责任人name
     */
    private String accountUserName;

    /**
     * 分配类型(1-工段, 2-包装备注 --> type=2,工段相关的数据为空)
     */
    private Integer type;

    /**
     * 基础数据工段code
     */
    private String dataWorkshopCode;

    /**
     * 基础数据工段主键
     */
    private String dataWorkshopId;

    /**
     * 基础数据工段名称
     */
    private String dataWorkshopName;

    /**
     * 基础数据工段-简称(缩写)
     */
    private String dataWorkshopAbbreviation;

    /**
     * 状态(1-待完善,2-待审核, 3-审核通过(已审核),4-审核不通过(拒绝))
     */
    private Integer status;

    /**
     * statuus=3,拒绝原因
     */
    private String rejectReason;

    /**
     * 完善时间(填写时间)
     */
    private LocalDateTime perfectTime;

    /**
     * 确认时间(审核确认时间)
     */
    private LocalDateTime confirmTime;
    /**
     * 审核人id
     */
    private String confirmUser;
    /**
     * 审核人name
     */
    private String confirmUserName;

    /**
     * 计划完成时间
     */
    private LocalDateTime planCompleteTime;


    /**
     * 排序
     */
    private Integer sort;
}
