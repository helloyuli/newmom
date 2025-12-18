package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableLogic;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.IdType;

/**
 * <p>
 * 模板管理出借记录表
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ModelTemplateLend extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 款式模板主键
     */
    private String templateId;


    /**
     * 出借日期
     */
    private LocalDateTime lendDate;


    /**
     * 出借人
     */
    private String lendPerson;


    /**
     * 出借/归还人名称
     */
    private String lendPersonName;


    /**
     * 出借类型(0-出借,1-归还)
     */
    private Integer lendType;

    /**
     * 逻辑删除字段
     */
    @TableLogic
    private Boolean delFlag;
}
