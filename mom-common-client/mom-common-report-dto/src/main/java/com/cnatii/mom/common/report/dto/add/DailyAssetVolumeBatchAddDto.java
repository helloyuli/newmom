package com.cnatii.mom.common.report.dto.add;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

/**
 * 每日资产量批量添加数据对象
 *
 * @author WangY
 * @date 2024/09/13
 */
@Data
public class DailyAssetVolumeBatchAddDto {


    /**
     * 时间区间列表
     */
    private List<LocalDate> dateSpaceList;

    /**
     * 款式代码
     * */
    private String modelCode;


    /**
     * 批量添加列表
     */
    private List<DailyAssetVolumeAddDto> batchAddList;
}
