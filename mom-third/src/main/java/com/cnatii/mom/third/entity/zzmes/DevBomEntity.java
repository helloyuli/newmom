package com.cnatii.mom.third.entity.zzmes;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

/**
 * @className: DevBomEntity
 * @description: dev_bom[赞助BOM主表]
 * @author: ZX
 * @date: 2021/10/27
 **/
@Data
@TableName("dev_bom")
public class DevBomEntity {

    /**
     * 物料单ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 系列号
     */
    @TableField("series_no")
    private String seriesNo;

    /**
     * 系列名称
     */
    @TableField("series_nm")
    private String seriesNm;

    /**
     * 阶段
     */
    @TableField("stage_no")
    private String stageNo;

    /**
     * 款号
     */
    @TableField("style_no")
    private String styleNo;

    /**
     * 产品名称
     */
    @TableField("style_nm")
    private String styleNm;

    /**
     * 版师
     */
    @TableField("publisher")
    private String publisher;

    /**
     * 审核员
     */
    @TableField("auditor")
    private String auditor;

    /**
     * BOM同步SAP状态
     */
    @TableField("bom_sync_status")
    private String bomSyncStatus;

    /**
     * BOM同步SAP用户
     */
    @TableField(value = "bom_sync_user_id")
    private Long bomSyncUserId;

    /**
     * BOM同步SAP用户
     */
    @TableField(value = "bom_sync_user_name")
    private String bomSyncUserName;

    /**
     * BOM同步SAP时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "bom_sync_datetime")
    private Long bomSyncDatetime;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 结案状态：0：未结案1：已结案
     */
    @TableField("case_status")
    private String caseStatus;

    /**
     * 工厂编号
     */
    @TableField("factory_code")
    private String factoryCode;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_datetime")
    private Long createDatetime;
    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "update_datetime")
    private Long updateDatetime;

}