package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 款式印绣花表
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ModelPrintEmbroidery extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款式代码
     */
    private String modelCode;


    /**
     * 印绣花类型
     */
    private String printEmbroideryType;


    /**
     * 印绣花编号
     */
    private String printEmbroideryNo;


    /**
     * 印绣花工艺要求
     */
    private String printEmbroiderySpecification;


    /**
     * 印绣花尺寸
     */
    private String printEmbroiderySize;


    /**
     * 适用部位
     */
    private String usePart;


    /**
     * 印绣花跳码要求
     */
    private String printEmbroideryJumpYardSpecification;


    /**
     * 所属色组
     */
    private String belongColorGroup;

    /**
     * 印绣花成本
     */
    private BigDecimal cost;


    /**
     * 印绣花性质
     * */
    private String embroideryProperties;

    /**
     * 单位
     * */
    private String unit;

    /**
     * 个数
     * */
    private Integer number;

    /**
     * 印绣花厂
     * */
    private String customerName;

    /**
     * 温度
     * */
    private BigDecimal temperature;

    /**
     * 部位代码
     * */
    private String partCode;

    /**
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;

    /**
     * 针梭织名称
     */
    private String knitWovenName;

    /**
     * 针梭织代码
     */
    private String knitWovenCode;
}
