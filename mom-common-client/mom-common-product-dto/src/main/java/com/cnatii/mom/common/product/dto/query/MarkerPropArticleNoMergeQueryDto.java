package com.cnatii.mom.common.product.dto.query;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 唛架配比货号合并裁剪主表DTO
 * </p>
 *
 * @author hcy
 * @since 2025-11-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MarkerPropArticleNoMergeQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 唛架配比主表主键
     */
    private String id;

    /**
     * 唛架配比主表主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;


    /**
     * 款式主键
     */
    private String styleId;


    /**
     * 裁剪指令单主表id
     */
    private String productInstructCropId;

    /**
     * 裁剪指令单主表id
     */
    private List<String> productInstructCropIdList;


    /**
     * 货号
     */
    private String articleNo;
    /**
     * 货号
     */
    private List<String> articleNoList;

    /**
     * 货号
     */
    private List<String> neArticleNoList;


    /**
     * 颜色
     */
    private String color;


    /**
     * 颜色组主键
     */
    private String colorGroupId;


    /**
     * 创建人
     */
    private String creator;


    /**
     * 创建人名称
     */
    private String createName;


    /**
     * 修改人
     */
    private String updater;


    /**
     * 修改人名称
     */
    private String updateName;


    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 车间类型(1-户外车间  2-大货车间)
     */
    private Integer workshopType;

}
