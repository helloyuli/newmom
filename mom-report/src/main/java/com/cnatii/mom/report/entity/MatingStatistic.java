package com.cnatii.mom.report.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 报工记录表
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-24
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class MatingStatistic extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;
    /**
     * 工作指令单号
     */
    private String instructFormCode;
    /**
     * 工作指令单主键
     */
    private String instructFormId;
    /**
     * 订单数量
     */
    private Integer orderNumber;
    /**
     * 已配套数量
     */
    private Integer number;

    /**
     * 总工段数量
     */
    private Integer workshopNumber;
    /**
     * 总顺序号
     */
    private Integer nextNumber;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 状态
     */
    private int status;

}
