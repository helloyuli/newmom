package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 线外质检返工表
 * </p>
 *
 * @author WangY
 * @since 2025-03-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class QualityInspectionRework extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 派工主键
     */
    private String dispatchId;


    /**
     * 部位
     */
    private String partName;


    /**
     * 疵点
     */
    private String defectName;

    /**
     * 返工数量
     */
    private Integer reworkQuantity;


    /**
     * 备注
     */
    private String memo;


    /**
     * 部位代码
     * */
    private String partCode;

    /**
     * 疵点编码
     * */
    private String defectCode;
}
