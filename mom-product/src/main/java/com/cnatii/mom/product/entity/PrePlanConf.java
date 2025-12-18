package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * <p>
 * 产前计划-计划配置
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class PrePlanConf extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 产前计划主键
     */
    private String planId;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 是否启用(0-否,1-是)
     */
    private Boolean activeFlag;


    /**
     * 流程编码
     */
    private String processCode;


    /**
     * 流程名称
     */
    private String processName;


    /**
     * 责任人
     */
    private String responsiblePerson;


    /**
     * 责任人名称
     */
    private String responsiblePersonName;


    /**
     * 计划完成时间
     */
    private LocalDate planFinishDate;


    /**
     * 确认人
     */
    private String confirmPerson;


    /**
     * 确认人名称
     */
    private String confirmPersonName;


    /**
     * 实际完成时间
     */
    private LocalDate realFinishDate;


    /**
     * 状态(0-未完成,1-已完成)
     */
    private Byte status;


    /**
     * 备注
     */
    private String memo;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

    /**
     * 计划类型(1-产前会前, 2-产前会)
     * */
    private Integer processType;

    /**
     * 排序
     * */
    private Integer sort;
}
