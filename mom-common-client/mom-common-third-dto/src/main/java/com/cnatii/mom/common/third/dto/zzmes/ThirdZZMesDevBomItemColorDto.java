package com.cnatii.mom.common.third.dto.zzmes;

import lombok.Data;

/**
 * @className: DevBomItemColorEntity
 * @description: dev_bom_accessories[赞助辅料BOM]
 * @author: ZX
 * @date: 2021/10/27
 **/
@Data
public class ThirdZZMesDevBomItemColorDto {

    /**
     * BOM辅料明细ID
     */
    private Long id;

    /**
     * 外键，主表ID
     */
    private Long bomId;

    /**
     * 外键，明细ID
     */
    private Long bomItemId;

    /**
     * 面料编码
     */
    private String materialNo;

    /**
     * 成衣色号
     */
    private String colorSystemNo;

    /**
     * 成衣颜色名称
     */
    private String colorSystemNm;

    /**
     * 物料颜色编码
     */
    private String colorNo;

    /**
     * 物料颜色名称
     */
    private String colorNm;

    /**
     * 物料颜色展示
     */
    private String colorShow;

}