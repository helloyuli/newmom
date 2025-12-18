package com.cnatii.mom.product.vo.input.poi;

import lombok.Data;

/**
 * 批量导入尺码马克配比对象
 *
 * @author WangY
 * @date 2023/09/26
 */
@Data
public class EasyPoiSizeMarker {

    /**
     * 尺码
     * */
    private String measures;

    /**
     * 尺码马克配比数
     * */
    private Integer markerPropNum;
}
