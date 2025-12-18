package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 样衣品质分析
 * </p>
 *
 * @author hcy
 * @since 2024-10-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class SampleClothingQuality extends TenantEntity implements Serializable {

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
     * 品牌id
     */
    private String brandId;


    /**
     * 品牌name
     */
    private String brandName;


    /**
     * 品类主键
     */
    private String styleClassifyId;


    /**
     * 品类-name
     */
    private String styleClassifyName;


    /**
     * 季度-name
     */
    private String quarterName;


    /**
     * 季度-code
     */
    private String quarterCode;


    /**
     * 阶段-name
     */
    private String stageName;


    /**
     * 阶段-code
     */
    private String stageCode;


    /**
     * 开发数
     */
    private Integer developQuantity;


    /**
     * 合格数
     */
    private Integer qualifiedQuantity;


    /**
     * 品质反馈
     */
    private String qualityFeedback;


    /**
     * 品质原因代码
     * */
    private String qualityReasonCode;

    /**
     * 品质原因名称
     * */
    private String qualityReasonName;

}
