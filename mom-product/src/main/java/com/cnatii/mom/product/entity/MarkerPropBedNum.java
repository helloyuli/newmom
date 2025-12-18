package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 唛架配比床次尺码数量表
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class MarkerPropBedNum extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 唛架配比床次尺码数量表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 款式主键
     */
    private String styleId;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 老的套装货号
     */
    private String oldArticleNo;

    /**
     * 套装标识单个
     */
    private String suit;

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
     * 删除标识
     */
    @TableLogic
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
     * 裁剪指令单主表id
     */
    private String productInstructCropId;


    /**
     * 布种查询字段
     */
    private String selectPartCode;

}
