package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 线用量工序明细
 * </p>
 *
 * @author hucj
 * @since 2025-11-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class LineUsageProcessItem extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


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


}
