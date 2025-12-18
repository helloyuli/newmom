package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.io.Serializable;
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
public class ModelWorkSchemeQueryDto extends CommonQueryDto implements Serializable {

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
     * 款式加工方案主键
     */
    private String id;

    /**
     * 款式加工方案主键列表
     */
    private List<String> idList;

    /**
     * 款式基础信息主键
     */
    private String modelId;
    /**
     * 款式id列表
     */
    private List<String> modelIdList;
    /**
     * 精准匹配
     */
    private String eqModelId;

    /**
     * 款号
     */
    private String modelCode;
    /**
     * 精准匹配
     */
    private String eqModelCode;
    /**
     * 模糊匹配
     */
    private String likeModelCode;

    /**
     * 品类主键
     */
    private String styleClassifyId;
    /**
     * 精准匹配
     */
    private String eqStyleClassifyId;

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
     * 状态状态(1-完善中(待完善),2-已完善待审核(待审核) 3-已审核(已审核)
     */
    private Integer status;


    /**
     * 套装标识单个
     */
    private String suit;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
