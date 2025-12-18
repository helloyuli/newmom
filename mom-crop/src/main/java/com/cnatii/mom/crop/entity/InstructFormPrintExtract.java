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
 * 裁片抽包记录
 * </p>
 *
 * @author hcy
 * @since 2025-08-13
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class InstructFormPrintExtract extends TenantEntity implements Serializable {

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
     * 款号
     */
    private String modelCode;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 尺码
     */
    private String measures;


    /**
     * 尺码排序
     */
    private String measuresSort;


    /**
     * 颜色
     */
    private String color;


    /**
     * 布种
     */
    private String partCode;


    /**
     * 品名
     */
    private String styleClassifyName;


    /**
     * 床次
     */
    private Integer bedNumber;


    /**
     * 国家主键
     */
    private String countryId;


    /**
     * 国家代码
     */
    private String countryCode;


    /**
     * 国家名称
     */
    private String countryName;


    /**
     * 菲票包码ID
     */
    private String instructFormPrintId;


    /**
     * 0 小包, 1大包,2 卷包
     */
    private Integer printType;


    /**
     * 件数
     */
    private Integer number;


    /**
     * 编码
     */
    private String code;


    /**
     * 包次
     */
    private String pgNumber;


    /**
     * 抽取件数
     */
    private Integer extractNumber;


    /**
     * 抽包编号
     */
    private String extractCode;


    /**
     * 备注
     */
    private String memo;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

}
