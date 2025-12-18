package com.cnatii.mom.common.report.dto.view;

import lombok.Data;

import java.util.List;

/**
 * 在产订单报表前端回显对象
 *
 * @author WangY
 * @date 2024/04/25
 */
@Data
public class AppProductOrderViewDto {

    /**
     * 款式主键
     * */
    private String modelId;

    /**
     * 款号
     * */
    private String modelCode;

    /**
     * 品名
     * */
    private String styleClassifyName;

    /**
     * 品牌名称
     * */
    private String brandName;

    /**
     * 订单数
     * */
    private Integer orderNum = 0;

    /**
     * 配套完成数量
     * */
    private Integer matchingFinishNum = 0;

    /**
     * 裁剪配套数量
     * */
    private Integer cropNum = 0;

    /**
     * 编号配套数量
     * */
    private Integer codeNum = 0;

    /**
     * 印绣花发出数量
     * */
    private Integer printOutNum = 0;

    /**
     * 印绣花回收数量
     * */
    private Integer printInNum = 0;

    /**
     * 配套线外数量
     * */
    private Integer matchingOutLineNum = 0;

    /**
     * 模板数量
     * */
    private Integer templateNum = 0;

    /**
     * 充绒数量
     * */
    private Integer fillDownNum = 0;

    /**
     * 发车间的数量
     * */
    private Integer sendWorkShopNum = 0;

    /**
     * 款式图列表
     * */
    private List<String> imageList;

}
