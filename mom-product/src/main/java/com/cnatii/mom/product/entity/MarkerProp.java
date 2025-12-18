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
 * 唛架配比主表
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
public class MarkerProp extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 唛架配比主表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 款式主键
     */
    private String styleId;

    /**
     * 唛架批次
     */
    private String batchId;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 部位代码
     */
    private String partCode;

    /**
     * 部件代码备注
     * */
    private String partCodeMemo;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

    /**
     * 通码状态 0-不是通码  1-是通码
     */
    private Boolean makeCodeStatus;


    /**
     *
     * 唛架更新状态 0-否 1-是
     * */
    private Boolean markerUpdateStatus;

    /**
     * 老的套装货号
     */
    private String oldArticleNo;

    /**
     * 套装标识单个
     */
    private String suit;

    /**
     * 分部件排版
     */
    private Boolean separateStatus;


    /**
     * 裁剪指令单主表id
     */
    private String productInstructCropId;

    /**
     * 裁剪下发明细状态(1-待唛架 2-待下发 4-已下发)
     */
    private Integer cropDetailStatus;

    /**
     * 裁剪损耗
     */
    private BigDecimal cropLoss;

    /**
     * 布种查询字段
     */
    private String selectPartCode;

    /**
     * 物料计量单位
     */
    private String unit;

}
