package com.cnatii.mom.common.data.dto.modify;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 订单系数DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DataOrderLevelModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 订单系数主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 数量起
     */
    private Integer orderNumberBegin;

    /**
     * 数量止
     */
    private Integer orderNumberEnd;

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
     * 工段ID列表
     */
    private List<String> workshopIdList;

    /**
     * 工段名称
     */
    private String workshopName;

    /**
     * 备注
     */
    private String memo;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

}
