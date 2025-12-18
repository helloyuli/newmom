package com.cnatii.mom.product.vo.input.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.List;

/**
 * 唛架批量导入实体类
 *
 * @author WangY
 * @date 2023/09/26
 */
@Data
@ToString
public class EasyPoiMarkerProp {

    @Excel(name = "\"排版图名称\"")
    private String imageName;

    /**
     * 款式代码
     * */
    private String modelCode;

    /**
     * 部件代码
     * */
    private String partCode;

    /**
     * 部位代码注释
     * */
    private String partCodeMemo;



    @Excel(name = "\"长度\"")
    private BigDecimal length;

    @Excel(name = "\"已定位尺码数\"")
    private String sizeNumber;

    /**
     * 尺码马克配比列表
     * */
    private List<EasyPoiSizeMarker> sizeMarkers;



    @Excel(name = "\"尺码总数\"")
    private Integer sizeSum;

    @Excel(name = "\"订单编号\"")
    private String articleNoAbbrJoin;

    /**
     * 货号列表
     * */
    private List<String> articleNoList;

    /**
     * 层
     * */
    private Integer storey;


    /**
     * 唛架配比key值  单个布种 : A  、      多个布种: ABC  DC  CG
     */
    private String partCodeKey;

    /**
     * 唛架配比床次尺码更新key值  混排（M-L） 或  单排 L
     */
    private String measuresKey;
}
