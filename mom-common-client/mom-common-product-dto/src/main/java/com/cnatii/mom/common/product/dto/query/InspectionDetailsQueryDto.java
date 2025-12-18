package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 巡检管理明细表DTO
 * </p>
 *
 * @author lfh
 * @since 2024-09-12
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InspectionDetailsQueryDto extends CommonQueryDto implements Serializable {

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
     * 巡检管理明细表主键
     */
    private String id;

    /**
     * 巡检管理明细表主键列表
     */
    private List<String> idList;


    /**
     * 巡检管理主表id
     */
    private String productInspectionId;

    /**
     * 巡检管理主表id集合
     */
    private List<String> productInspectionIdList;


    /**
     * 部位名称
     */
    private String partName;


    /**
     * 客供尺寸
     */
    private String customerSuppliedSize;


    /**
     * 首件尺寸
     */
    private String firstPieceSize;


    /**
     * 首件公差
     */
    private String firstPieceTolerance;


    /**
     * 品质描述
     */
    private String qualityDescription;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 款式id
     */
    @QueryWrapperConfig(ignore = true)
    private String modelId;

    /**
     * 尺码
     */
    @QueryWrapperConfig(ignore = true)
    private String sizeName;

}
