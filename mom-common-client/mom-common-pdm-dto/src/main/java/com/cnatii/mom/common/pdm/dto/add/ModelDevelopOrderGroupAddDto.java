package com.cnatii.mom.common.pdm.dto.add;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 开发订单货号表DTO
 * </p>
 *
 * @author hcy
 * @since 2025-06-05
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelDevelopOrderGroupAddDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 打样任务id
     */
    private String sampleingTaskId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式代码
     */
    private String modelCode;

    /**
     * 颜色组主键
     */
    private String colorGroupId;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 颜色名称
     */
    private String colorName;

    /**
     * 确认状态(0-待确定   1-已确定)
     */
    private Boolean confirmStatus;

    /**
     * 齐套状态(0-待齐套,1-已齐套)
     */
    private Boolean kittingStatus;

    /**
     * 针梭织
     */
    private String knitWovenCode;

    /**
     * 业务板块ID
     */
    private String businessPieceId;

    /**
     * 系列名称
     */
    private String seriesName;

    /**
     * 备注
     */
    private String  memo;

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
     * 产品线
     */
    private String productLine;


}
