package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 唛架床次表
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
public class MarkerPropBed extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 唛架配比床次表主键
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
     * 床次
     */
    private Integer bedCode;

    /**
     * 层数
     */
    private Integer storey;

    /**
     * 件份(马克配比)
     */
    private Integer marker;

    /**
     * 唛架长
     */
    private BigDecimal markerLength;

    /**
     * 用布量
     */
    private BigDecimal clothUsage;

    /**
     * 唛架长
     */
    private BigDecimal historyMarkerLength;

    /**
     * 用布量
     */
    private BigDecimal historyClothUsage;


    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

    /**
     * 部位代码
     * */
    private String partCode;

    /**
     * 裁剪指令单主表id
     */
    private String productInstructCropId;

    /**
     * 马克长
     */
    private BigDecimal markerPropLength;

    /**
     * 实际幅宽
     */
    private BigDecimal actualWidth;


    /**
     * 裁剪下发明细状态(0-待下发 1-已下发)
     */
    private Boolean cropPushStatus;


    /**
     * 布种查询字段
     */
    private String selectPartCode;

    /**
     * 拆分源床次id
     */
    private String spiltSourceBedId;
}
