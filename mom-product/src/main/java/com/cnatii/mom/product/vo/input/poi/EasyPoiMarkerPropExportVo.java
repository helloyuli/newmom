package com.cnatii.mom.product.vo.input.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import cn.afterturn.easypoi.excel.annotation.ExcelEntity;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * 唛架导入
 */
@Data
public class EasyPoiMarkerPropExportVo {


    /**
     * 床次
     */
    @Excel(name = "序号")
    private Integer bedCode;

//    @Excel(name = "序号")
//    private Integer sortNum;

    /**
     * 布种
     */
    private String partCode;
    /**
     * 部位代码注释
     */
    private String partCodeMemo;
    /**
     * J+P+Q 合并布种
     */
    @Excel(name = "物料名")
    private String mergePartCode;

    /**
     * 唛架长
     */
    @Excel(name = "用量(米)")
    private BigDecimal markerLength;

    /**
     * 床次层数
     */
    private Integer storey;
    /**
     * 唛架总数量
     */
    private Integer sizeSum;

    /**
     * 唛架床次详情
     */
    List<EasyPoiMarkerPropItemExportVo> sizeMarkers;

}
