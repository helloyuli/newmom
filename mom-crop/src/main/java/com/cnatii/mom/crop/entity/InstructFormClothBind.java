package com.cnatii.mom.crop.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 菲票打印卷包绑定表
 * </p>
 *
 * @author hcy
 * @since 2024-03-23
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class InstructFormClothBind extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 裁剪任务id
     */
    private String instructFormId;

    /**
     * 关联拉布详情主键
     */
    private String instructSpreaderDetailId;

    /**
     * 款式id
     */
    private String modelId;

    /**
     * 裁剪计划裁次主键
     */
    private String cropPlanTimesId;

    /**
     * 床次
     */
    private Integer bedNumber;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 颜色
     */
    private String color;

    /**
     * 顺序号
     */
    private Integer nextId;

    /**
     * 件数
     */
    private Integer number;

    /**
     * 包次
     */
    private String piecesCopy;

    /**
     * 件份
     */
    private String pgNumber;

    /**
     *  包次编码 （ 总数量 + "/" + 当前数量）
     */
    private String pgNumberCode;

    /**
     * 菲票编号
     */
    private String code;
//
//    @TableLogic
//    private Boolean delFlag;
}
