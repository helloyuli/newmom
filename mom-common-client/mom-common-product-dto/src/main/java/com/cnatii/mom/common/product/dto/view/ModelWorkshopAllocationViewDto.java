package com.cnatii.mom.common.product.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 款式-加工方案-工段分配表DTO
 * </p>
 *
 * @author hcy
 * @since 2023-12-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelWorkshopAllocationViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 款式加工方案裁片流向主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式基础信息主键
     */
    private String modelId;

    /**
     * 款号
     * */
    private String modelCode;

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
    private String statusName;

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
     * 排序
     */
    private Integer sort;


    /**
     * 更改责任人显示状态  1-显示(查看、更改责任人)  0-显示(查看)
     */
    private Integer btnsStatus;

}
