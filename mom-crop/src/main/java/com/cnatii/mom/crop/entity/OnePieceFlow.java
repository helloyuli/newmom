package com.cnatii.mom.crop.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

/**
 * <p>
 * 单件流
 * </p>
 *
 * @author fyname
 * @since 2023-10-17
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class OnePieceFlow extends TenantEntity implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 单件流主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 裁剪包次打印主键
     */
    private String instructFormPrintId;

    /**
     * 单件流编号
     */
    private String code;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

}
