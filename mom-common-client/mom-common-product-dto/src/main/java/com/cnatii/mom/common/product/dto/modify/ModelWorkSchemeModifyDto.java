package com.cnatii.mom.common.product.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;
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
public class ModelWorkSchemeModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 款式加工方案主键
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
     * 套装标识单个
     */
    private String suit;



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
     * 裁片流向
     */
    private transient Object workshopCourseAndTimeObject;
}
