package com.cnatii.mom.pdm.entity;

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
 * 样衣产量报表表
 * </p>
 *
 * @author hhm
 * @since 2025-07-09
 */
@NoArgsConstructor
@AllArgsConstructor
    @Data
        @EqualsAndHashCode(callSuper = false)
        @Accessors(chain = true)
    @Builder
                    public class SampleProductionReport extends TenantEntity implements Serializable{

private static final long serialVersionUID=1L;

    /**
     * 主键
     */
                @TableId(value = "id", type = IdType.ASSIGN_ID)
        private String id;
                                                    
    

    
    


    /**
     * 款号
     */
    private String modelCode;
    
    


    /**
     * 品名
     */
    private String styleClassifyName;
    
    


    /**
     * 品牌
     */
    private String brandName;
    
    


    /**
     * 季度
     */
    private String quarterDictionaryDetailName;
    
    


    /**
     * 阶段
     */
    private String stageDictionaryDetailName;
    
    


    /**
     * 品检报工数
     */
    private Integer inspectionWorkHoursReport;
    
    


    /**
     * 报工月份
     */
    private String reportMonth;
    
    


    /**
     * 车缝单价
     */
    private BigDecimal sewingUnitPrice;
    
    


    /**
     * 样品倍数
     */
    private Integer sampleMultiple;
    
    


    /**
     * 样品单价
     */
    private BigDecimal sampleUnitPrice;
    
    


    /**
     * 总工价
     */
    private BigDecimal totalCost;
    
    

    
    

    
    

    
    

    
    

    
    

    
    

    
    


        }
