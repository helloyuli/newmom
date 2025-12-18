package com.cnatii.mom.common.product.dto.query;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 款式-加工方案-工段时间DTO
 * </p>
 *
 * @author hcy
 * @since 2023-11-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelWorkshopTimeQueryDto extends CommonQueryDto implements Serializable {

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
     * 款式加工方案关联时间主键
     */
    private String id;

    /**
     * 款式加工方案关联时间主键列表
     */
    private List<String> idList;

    /**
     * 款式基础信息主键
     */
    private String modelId;
    /**
     * 精准匹配
     */
    private String eqModelId;

    /**
     * 款式加工方案主键
     */
    private String workSchemeId;
    /**
     * 精准匹配
     */
    private String eqWorkSchemeId;

    /**
     * 选择时间
     */
    private LocalDate selectTime;

    /**
     * 基础数据工段主键
     */
    private String dataWorkshopId;
    private List<String> dataWorkshopIdList;
    /**
     * 精准匹配
     */
    private String eqDataWorkshopId;

    /**
     * 基础数据工段code
     */
    private String dataWorkshopCode;

    /**
     * 基础数据工段code列表
     */
    private List<String> dataWorkshopCodeList;


    /**
     * 基础数据工段名称
     */
    private String dataWorkshopName;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
