package com.cnatii.mom.data.entity;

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
 * @since 2025-08-05
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class JumpYardSizeDetail extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 跳码配置主表主键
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
     * 尺码类型：1-正常尺码 2-基础尺码
     */
    private int sizeType;


    /**
     * 尺码数据
     */
    private String sizeData;


    /**
     * 排序号
     */
    private Integer sortNum;


}
