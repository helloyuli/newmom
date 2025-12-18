package com.cnatii.mom.third.entity.zzmes;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cnatii.mom.common.core.constant.CommonConstant;
import lombok.Data;

/**
 * @className: DevBomItemColorEntity
 * @description: dev_bom_accessories[赞助辅料BOM]
 * @author: ZX
 * @date: 2021/10/27
 **/
@Data
@TableName("dev_bom_item_color")
public class DevBomItemColorEntity {

    /**
     * BOM辅料明细ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 外键，主表ID
     */
    @TableField("bom_id")
    private Long bomId;

    /**
     * 外键，明细ID
     */
    @TableField("bom_item_id")
    private Long bomItemId;

    /**
     * 面料编码
     */
    @TableField("material_no")
    private String materialNo;

    /**
     * 成衣色号
     */
    @TableField("color_system_no")
    private String colorSystemNo;

    /**
     * 成衣颜色名称
     */
    @TableField("color_system_nm")
    private String colorSystemNm;

    /**
     * 物料颜色编码
     */
    @TableField("color_no")
    private String colorNo;

    /**
     * 物料颜色名称
     */
    @TableField("color_nm")
    private String colorNm;

    /**
     * 物料颜色展示
     */
    @TableField("color_show")
    private String colorShow;

    /**
     * 辅料同步状态：0.未同步 1.同步成功 2.同步失败
     */
    @TableField("sync_state")
    private String syncState;

    /**
     * 工厂编号
     */
    @TableField("factory_code")
    private String factoryCode;

    /**
     * UUID
     */
    @TableField("bom_color_uuid")
    private String bomColorUuid;

    @TableField(value = "disabled")
    private String disabled = CommonConstant.DISABLED_NORMAL;

}