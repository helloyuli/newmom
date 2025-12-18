package com.cnatii.mom.common.pdm.dto.query;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 款式详情充绒明细表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-07-03
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelPlushFillingDetailQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;


    /**
     * 款式详情充绒主键
     */
    private String plushFillingId;

    /**
     * 款式详情充绒主键集合
     */
    private List<String> plushFillingIdList;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款式代码
     */
    private String modelCode;


    /**
     * 尺码
     */
    private String measure;


    /**
     * 尺码数据
     */
    private String measureData;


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
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 尺码总面积
     */
    private BigDecimal sizeTotalArea;

    /**
     * 尺码充绒量
     */
    private BigDecimal sizeFillingAmount;

    /**
     * 尺码充绒用量
     */
    private BigDecimal sizeFillingAmountUsage;
}
