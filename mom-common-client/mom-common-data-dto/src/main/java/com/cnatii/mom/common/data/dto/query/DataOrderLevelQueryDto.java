package com.cnatii.mom.common.data.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 订单系数DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DataOrderLevelQueryDto extends CommonQueryDto implements Serializable {

    @Serial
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
     * 订单系数主键
     */
    private String id;

    /**
     * 不属于的系数主键
     */
    private String neId;

    /**
     * 订单系数主键列表
     */
    private List<String> idList;

    /**
     * 订单系数
     */
    private BigDecimal orderLevel;

    /**
     * 品牌Id
     */
    private String brandId;

    /**
     * 品牌名称
     */
    private String brandName;

    /**
     * 工段Id
     */
    private String workshopId;

    /**
     * 数量起
     */
    private Integer orderNumberBegin;
    /**
     * 数量止
     */
    private Integer orderNumberEnd;

    /**
     * 工段Id-模糊
     */
    @QueryWrapperConfig(field = "workshop_id", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeWorkshopId;

    /**
     * 工段名称
     */
    private String workshopName;

}
