package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 跳码配置基础码详情表
 * </p>
 *
 * @author hucj
 * @since 2025-08-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ModelJumpYardSizeDetail extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 跳码主表ID
     */
    private String jumpYardId;


    /**
     * 跳码基础尺码主键
     */
    private String jumpYardSizeId;


    /**
     * 尺码
     */
    private String sizeLabel;


    /**
     * 尺码数据
     */
    private String sizeData;


    /**
     * 尺码类型：1-正常尺码 2-基础尺码
     */
    private Integer sizeType;


    /**
     * 排序号
     */
    private Integer sortNum;


}
