package com.cnatii.mom.common.product.dto.add;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 工作指令单表DTO
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InstructFormAddDto implements Serializable {

    private static final long serialVersionUID=1L;

    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式主键
     */
    private String styleId;


    /**
     * 布种
     */
    private String clothSeed;

    /**
     * 工作指令单主键
     */
    private String instructFormId;

    /**
     * 工作指令单号
     */
    private String instructFormCode;

    /**
     * 批号
     */
    private String batchId;

    /**
     * 1 启用,0禁用
     */
    private Integer status;

    /**
     * 1 被使用,0 未使用
     */

    private Integer used;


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
     * 若是是1 则说明未生成裁剪计划
     * 裁剪计划状态(1-待下发,2-已下发,3-已撤回)
     */
    private Integer cropPlantStatus;
}
