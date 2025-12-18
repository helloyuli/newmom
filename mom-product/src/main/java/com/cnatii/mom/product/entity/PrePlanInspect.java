package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 封样品检
 * </p>
 *
 * @author lfh
 * @since 2024-10-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class PrePlanInspect extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 产前计划主键
     */
    private String planId;

    /**
     * 产前任务主键
     */
    private String preJobId;


    /**
     * 检验单号
     */
    private String inspectNo;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款号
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
     * 内检结果(0-待检测,1-合格,2-不合格)
     */
    private Byte internalInspecResult;


    /**
     * 内检日期
     */
    private LocalDateTime internalInspecDate;


    /**
     * 内检人
     */
    private String internalInspecPerson;


    /**
     * 内检人名称
     */
    private String internalInspecPersonName;


    /**
     * 内检备注
     */
    private String internalInspecMemo;


    /**
     * 外检结果(0-待检测,1-合格,2-不合格)
     */
    private Byte externalInspecResult;


    /**
     * 外检日期
     */
    private LocalDateTime externalInspecDate;


    /**
     * 外检人
     */
    private String externalInspecPerson;


    /**
     * 外检人名称
     */
    private String externalInspecPersonName;


    /**
     * 外检备注
     */
    private String externalInspecMemo;

    /**
     * 检验任务状态(0-准备中,1-进行中)
     * */
    private Integer inspectJobStatus;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;
}
