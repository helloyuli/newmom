package com.cnatii.mom.product.vo.input.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * 款式部位批量导入对象，转换后的实体类
 *
 * @author WangY
 * @date 2023/11/09
 */
@Data
public class EasyPoiMarkerPropConver {


    @Excel(name = "排版图名称")
    private String imageName;

    /**
     * 款式代码
     * */
    private String modelCode;

    /**
     * 部件代码
     * */
    private String partCode;


    @Excel(name = "长度")
    private BigDecimal length;

    @Excel(name = "已定位尺码数")
    private String sizeNumber;

    /**
     * 尺码马克配比列表
     * */
    private List<EasyPoiSizeMarker> sizeMarkers;


    @Excel(name = "尺码总数")
    private Integer sizeSum;

    @Excel(name = "订单编号")
    private String articleNoAbbrJoin;

    /**
     * 层
     * */
    private Integer storey;
}
