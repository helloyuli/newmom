package com.cnatii.mom.third.entity.zzmes;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cnatii.mom.common.core.constant.CommonConstant;
import lombok.Data;

/**
 * @className: DevBomSamlpleDetailEntity
 * @description: 开发样衣明细
 * @author: ZX
 * @date: 2022/01/19
 **/
@Data
@TableName("dev_bom_samlple_detail")
public class DevBomSampleDetailEntity {

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 主表ID
     */
    @TableField("bom_id")
    private Long bomId;

    /**
     * 货号
     */
    @TableField("article_no")
    private String articleNo;

    /**
     * 尺码组ID
     */
    @TableField("size_group_id")
    private Long sizeGroupId;

    /**
     * 尺码组
     */
    @TableField("size_group")
    private String sizeGroup;

    /**
     * 尺码
     */
    @TableField("size")
    private String size;

    /**
     * 数量
     */
    @TableField("quantity")
    private Integer quantity;
    @TableField(value = "disabled")
    private String disabled = CommonConstant.DISABLED_NORMAL;
}