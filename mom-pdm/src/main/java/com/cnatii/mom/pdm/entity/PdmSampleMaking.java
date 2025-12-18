package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 样衣打样管理
 * </p>
 *
 * @author csy
 * @since 2024-06-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class PdmSampleMaking extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 打样ID
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 样衣名称
     */
    private String sampleName;

    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;
}
