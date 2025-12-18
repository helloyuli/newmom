package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 *
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-17
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class QualityCheckSize extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 主表ID
     */
    private String checkId;


    /**
     * 部位编码
     */
    private String partCode;


    /**
     * 部位
     */
    private String partName;


    /**
     * 数量
     */
    private Integer quantity;

    /**
     * 标准长度
     */
    private BigDecimal standardLength;

    /**
     * 实际长度
     */
    private BigDecimal actualLength;

    /**
     * 尺码
     */
    private String sizeName;

    /**
     * 排序
     */
    private Integer sort;
}
