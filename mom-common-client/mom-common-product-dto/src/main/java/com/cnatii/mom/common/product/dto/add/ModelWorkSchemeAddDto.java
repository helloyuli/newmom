package com.cnatii.mom.common.product.dto.add;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 款式-加工方案DTO
 * </p>
 *
 * @author hcy
 * @since 2023-10-19
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelWorkSchemeAddDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式基础信息主键
     */
    private String modelId;

    /**
     * 款式基础信息主键(前端只能转成这个字段)
     */
    private String styleId;


    /**
     * 款号
     */
    private String modelCode;

    /**
     * 品类主键
     */
    private String styleClassifyId;

    /**
     * 品类name
     */
    private String styleClassifyName;

    /**
     * 订单数量(件)
     */
    private Integer orderNum;

    /**
     * 上线时间
     */
    private LocalDate releaseTime;

    /**
     * 裁剪注意事项
     */
    private String corpNote;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 状态(1-完善中,2-已完善待审核 3-已审核)
     */
    private Integer status;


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
     * 套装标识单个
     */
    private String suit;


    /**
     * 加工方案保存
     */
    private transient Object workshopCourseAndTimeObject;



    /**
     * 0.3.4 加工方案流向任务分配责任人
     */
    private transient Object workshopCourseAllocationObject;

}
