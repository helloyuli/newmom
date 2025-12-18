package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 款式基础信息-关联色域
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ModelColourGroup extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 款式基础信息-关联色域v主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 款式基础信息主键
     */
    private String modelId;


    /**
     * 色域货号
     */
    private String colourArticleNo;

    /**
     * 主身布种代码
     * 非套装默认A,只有A,套装根据BOM的使用部位判断哪些是主身
     */
    private String indexPartCode;

    /**
     * 老的套装货号
     */
    private String oldArticleNo;

    /**
     * 套装标识单个
     */
    private String suit;


    /**
     * 色域信息
     */
    private String colourDetails;

    /**
     * 色域-字典表详情-code
     */
    private String colourDictionaryDetailCode;
    /**
     * 色域-字典表详情-name
     */
    private String colourDictionaryDetailName;

    /**
     * 色域信息排序
     */
    private Integer sort;

    /**
     * 双周计划排序
     */
    private Integer biweeklySort;

    /**
     * 货号别名
     */
    private String articleNoAlias;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

    /**
     * 备注
     */
    private String remark;

    /**
     * fob价格
     */
    private BigDecimal fobPrice;

    /**
     * 预计面料到厂时间
     */
    private LocalDate fabricPlanFinishTime;

    /**
     * 预计辅料到厂时间
     */
    private LocalDate accessoriesPlanFinishTime;
    /**
     * 预计印花回期时间
     */
    private LocalDate expectedPrintingTime;
    /**
     * 面料备注
     */
    private String fabricRemarks;

    /**
     * 辅料备注
     */
    private String auxiliaryMaterialRemarks;

    /**
     * 上线时间
     */
    private LocalDate releaseTime;

}
