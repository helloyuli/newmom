package com.cnatii.mom.common.product.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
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
public class InstructFormViewDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 工作指令单主键
     */
    private String id;

    /**
     * 启用禁用
     */
    private Integer status;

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
     * 工作指令单号
     */
    private String instructFormCode;

    /**
     * 序号
     */
    private String nextNumber;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 订单数量
     */
    private String orderNumber;

    /**
     * 颜色
     */
    private String colors;

    /**
     * 尺码
     */
    private String size;


    /**
     * 1 被使用,0 未使用
     */

    private Integer used;


    private Integer btnsStatus;

    /**
     * 品牌
     */
    private String brandName;

    /**
     * 国家
     */
    private String countryName;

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
     * 尺码
     */
    private String measures;

    /**
     * 若是是1 则说明未生成裁剪计划
     * 裁剪计划状态(1-待下发,2-已下发,3-已撤回)
     */
    private Integer cropPlantStatus;


    /**
     * 季度名称
     */
    private String quarterName;

    /**
     * 阶段
     */
    private String stageName;
}
