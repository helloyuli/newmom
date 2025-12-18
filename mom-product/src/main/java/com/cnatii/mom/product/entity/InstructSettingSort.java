package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableLogic;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import com.cnatii.mom.common.tenant.core.TenantEntity;

/**
 * <p>
 * 工作指令单裁款式设置
 * </p>
 *
 * @author fyname
 * @since 2023-11-02
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class InstructSettingSort extends TenantEntity implements Serializable {

    private static final long serialVersionUID=1L;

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
     * 工作指令单主键
     */
    private String instructFormId;

    /**
     * 国家编码
     */
    private String countryId;
    /**
     * 国家合并规则品牌主键
     */
    private String mergingRuleBrandId;
    /**
     * 国家合并规则城市关联主键拼接(1,2,3)
     */
    private String countryIdJoint;

    /**
     * 国家合并规则城市关联名称拼接(中国,美国,其他)
     */
    private String countryNameJoint;

    /**
     * 品牌名称
     */
    private String brandName;

    /**
     * 手工维护,最大顺序号
     */
    private Integer maxNumber;

    /**
     * 唛架配比批次表主键
     */
    private String markerPropBatchId;

    /**
     * 唛架批次
     */
    private String batchNo;


    /**
     * 布种
     */
    private String partCode;

    /**
     * 最大件数
     */
    private Integer maxNum;

    /**
     * 最小件数
     */
    private Integer minNum;


    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

}
