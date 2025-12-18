package com.cnatii.mom.common.data.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 跳码配置基础码详情表DTO
 * </p>
 *
 * @author hucj
 * @since 2025-08-05
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DataJumpYardSizeDetailViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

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
     * 尺码类型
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
