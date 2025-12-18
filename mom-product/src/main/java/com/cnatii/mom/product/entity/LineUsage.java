package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 线用量
 * </p>
 *
 * @author hucj
 * @since 2025-11-06
 */
@NoArgsConstructor
@AllArgsConstructor


@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class LineUsage extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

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
     * 货号
     */
    private String articleNo;
    
    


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
     * 针梭织-字典表详情-name
     */
    private String knitWovenDictionaryDetailName;
    
    


    /**
     * 针梭织-字典表详情-code
     */
    private String knitWovenDictionaryDetailCode;
    
    


    /**
     * 审核状态：1-待审核 2-已审核
     */
    private Integer auditStatus;
    
    


    /**
     * 审核时间
     */
    private LocalDateTime auditTime;


    /**
     * 审核人主键
     */
    private String auditor;


    /**
     * 审核人姓名
     */
    private String auditorName;

    /**
     * 颜色
     */
    private String colour;
}
