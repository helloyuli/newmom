package com.cnatii.mom.common.product.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 唛架配比床次尺码数量表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MarkerPropBedNumViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 唛架配比床次尺码数量表主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式主键
     */
    private String styleId;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 唛架配比表主键
     */
    private String propId;

    /**
     * 唛架配比床次表主键
     */
    private String propBedId;

    /**
     * 床次
     */
    private Integer bedCode;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 尺码的马克配比
     */
    private Integer sizeMaker;

    /**
     * 下单数量
     */
    private Integer orderNumber;

    /**
     * 排版数量
     */
    private Integer setNumber;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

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
     * 本批次当前尺码待排件数
     * */
    private Long quality;

    /**
     * 部位代码
     * */
    private String partCode;


    /**
     * 老的套装货号
     */
    private String oldArticleNo;

    /**
     * 套装标识单个
     */
    private String suit;

    /**
     * 裁剪指令单主表id
     */
    private String productInstructCropId;
}
