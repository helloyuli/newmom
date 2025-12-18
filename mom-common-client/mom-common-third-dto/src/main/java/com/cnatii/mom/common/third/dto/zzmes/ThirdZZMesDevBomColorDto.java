package com.cnatii.mom.common.third.dto.zzmes;

import lombok.Data;

/**
 * @className: DevBomItemColorEntity
 * @description: dev_bom_accessories[赞助辅料BOM]
 * @author: ZX
 * @date: 2021/10/27
 **/
@Data
public class ThirdZZMesDevBomColorDto {
    /**
     * 货号
     */
    private String articleNo;

    /**
     * 成衣色号
     */
    private String colorSystemNo;

//    /**
//     * 成衣颜色名称
//     */
//    private String colorSystemNm;

    /**
     * 物料颜色编码
     */
    private String colorNo;

    /**
     * 物料颜色名称
     */
    private String colorNm;

}