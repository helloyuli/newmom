package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cnatii.mom.common.mybatis.typeHandler.BooleanToTinyintHandler;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 入库规则
 * </p>
 *
 * @author lfh
 * @since 2024-03-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
@TableName(autoResultMap = true)
public class WarehsRules extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 入库规则表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 入库规则编号
     */
    private String rulesCode;

    /**
     * 入库规则名称
     */
    private String rulesName;

    /**
     * 国家字段名
     */
    private String rulesCountry;

    /**
     * 国家字段名称
     */
    private String rulesCountryName;

    /**
     * 款式字段名
     */
    private String rulesStyle;

    /**
     * 款式字段名称
     */
    private String rulesStyleName;

    /**
     * 货号字段名
     */
    private String rulesArticle;

    /**
     * 货号字段名称
     */
    private String rulesArticleName;

    /**
     * 尺码字段名
     */
    private String singleFlowMeasures;

    /**
     * 尺码字段名称
     */
    private String singleFlowMeasuresName;

    /**
     * 产线字段名
     */
    private String rulesLineField;

    /**
     * 产线字段名称
     */
    private String rulesLineName;

    /**
     * 组合字段编号
     */
    private String rulesGroup;

    /**
     * 组合字段名称
     */
    private String rulesGroupName;

    /**
     * 规则状态(0:未启用|默认1:已启用)
     */
    @TableField(typeHandler = BooleanToTinyintHandler.class)
    private Boolean rulesStatus;

    /**
     * 规则描述
     */
    private String rulesRemark;
}
