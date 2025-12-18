package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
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
 * 订单时效信息DTO
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class OrderEfficiencyQueryDto extends CommonQueryDto implements Serializable {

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
     * 订单时效信息主键
     */
    private String id;

    /**
     * 订单时效信息主键列表
     */
    private List<String> idList;

    /**
     * 班组定位主键
     */
    private String teamPositioningId;
    private List<String> teamPositioningIdList;
    /**
     * 精准匹配
     */
    private String eqTeamPositioningId;

    /**
     * 班组主键
     */
    private String lineId;

    /**
     * 款式品类主键
     */
    private String dataStyleClassifyId;

    /**
     * 订单数量
     */
    private Integer orderQuantity;

    /**
     * lt订单数量
     */
    @QueryWrapperConfig(field = "order_quantity", queryWrapperEnum = QueryWrapperEnum.LT)
    private Integer ltOrderQuantity;

    /**
     * 10小时计划效率
     */
    private BigDecimal tenHoursEfficiency;

    /**
     * 前端参数配置(btnStatus,rowSpan,rowKey)
     */
    private String frontEndParameters;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
