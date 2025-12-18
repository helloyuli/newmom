package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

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
public class QualityCheckBad extends TenantEntity implements Serializable {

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
     * 疵点ID
     */
    private String defectId;


    /**
     * 疵点
     */
    private String defectName;


    /**
     * 疵点
     */
    private String defectCode;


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
     * 疵点类型
     */
    private Integer defectType;


}
