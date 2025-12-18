package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;

import com.baomidou.mybatisplus.annotation.TableLogic;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;


import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.IdType;

/**
 * <p>
 * 缝制报工用户汇总表
 * </p>
 *
 * @author hcy
 * @since 2025-07-02
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class SeamingReportUserSummary extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 款式id
     */
    private String modelId;


    /**
     * 款式编码
     */
    private String modelCode;


    /**
     * 打样任务id
     */
    private String sampleingTaskId;


    /**
     * 班组主键
     */
    private String workTeamId;


    /**
     * 班组名称
     */
    private String workTeamName;


    /**
     * 报工人id
     */
    private String reportPersonId;


    /**
     * 工号
     */
    private String reportPersonWorkNo;


    /**
     * 报工人名称
     */
    private String reportPersonName;


    /**
     * 报工数量
     */
    private Integer reportNum;



    /**
     * 品类主键名称
     */
    private String styleClassifyName;

    /**
     * 基础数据品牌-主键
     */
    private String brandId;

    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;

    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailCode;

    /**
     * 业务板块-字典表详情-code
     */
    private String businessPieceId;

    /**
     * 针梭织-字典表详情-code
     */
    private String knitWovenCode;

    /**
     * 套装标识单个
     */
    private String suit;

    /**
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;
}
