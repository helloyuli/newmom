package com.cnatii.mom.product.entity;

        import com.baomidou.mybatisplus.annotation.TableField;
        import com.baomidou.mybatisplus.annotation.TableId;
                import java.io.Serializable;
        import java.math.BigDecimal;
        import java.time.LocalDateTime;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
    import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 线用量核算
 * </p>
 *
 * @author hucj
 * @since 2025-11-05
 */
@NoArgsConstructor
@AllArgsConstructor
    @Data
        @EqualsAndHashCode(callSuper = false)
        @Accessors(chain = true)
    @Builder
                    public class LineUsageSummary extends TenantEntity implements Serializable{

private static final long serialVersionUID=1L;

    /**
     * 主键ID
     */
                @TableId(value = "id", type = IdType.ASSIGN_ID)
        private String id;
                                                    
    

    
    


    /**
     * 款式主键
     */
    private String modelId;
    
    


    /**
     * 款式编码
     */
    private String modelCode;
    
    


    /**
     * 品类主键
     */
    private String styleClassifyId;
    
    


    /**
     * 品类-name
     */
    private String styleClassifyName;
    
    


    /**
     * 基础数据品牌-主键
     */
    private String brandId;
    
    


    /**
     * 品牌-name
     */
    private String brandName;
    
    


    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;
    
    


    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;
    
    


    /**
     * 阶段-字典表详情-name
     */
    private String stageDictionaryDetailName;
    
    


    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailCode;
    
    


    /**
     * 货号
     */
    private String articleNo;
    
    


    /**
     * 颜色
     */
    private String colour;
    
    


    /**
     * 线名称
     */
    private String lineName;
    
    


    /**
     * 线颜色
     */
    private String lineColour;


    /**
     * 线用量主表ID
     */
    private String lineUsageId;
    


    /**
     * 线现用量
     */
    private BigDecimal currentDosage;
    
    


    /**
     * 线原用量
     */
    private BigDecimal originalDosage;
    
    


    /**
     * 减少比例（小数形式，如0.25表示25%）
     */
    private BigDecimal reduceProportion;
    
    


    /**
     * 增加量
     */
    private BigDecimal increasingAmount;
    
    


    /**
     * 报采购量
     */
    private BigDecimal purchaseQuantity;
    
    


    /**
     * 审核状态：1-待审核 2-审核通过 3-审核驳回
     */
    private Integer auditStatus;
    
    


    /**
     * 审核时间
     */
    private LocalDateTime auditTime;
    
    

    
    

    
    

    
    

    
    


        }
