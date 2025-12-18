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
 * 线用量工序明细DTO
 * </p>
 *
 * @author hucj
 * @since 2025-11-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class LineUsageProcessItemViewDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 主键ID
     */
    private String id;

    /**
     * 租户主键
     */
    private String tenantId;

    /**
     * 线用量主表ID
     */
    private String lineUsageId;

    /**
     * 线用量item ID
     */
    private String lineUsageProcessId;

    /**
     * 面线材长度
     */
    private BigDecimal faceLength;

    /**
     * 面线材颜色
     */
    private String faceColour;

    /**
     * 面线材质类型
     */
    private String faceMaterialType;

    /**
     * 底线材长度
     */
    private BigDecimal bottomLength;

    /**
     * 底线材颜色
     */
    private String bottomColour;

    /**
     * 底线材质类型
     */
    private String bottomMaterialType;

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

}
