package com.cnatii.mom.common.product.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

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
public class LineUsageProcessItemModifyDto implements Serializable {

    private static final long serialVersionUID=1L;
    /**
    * 是否跳过自动填充数据（更新人，更新时间等）
    */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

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
