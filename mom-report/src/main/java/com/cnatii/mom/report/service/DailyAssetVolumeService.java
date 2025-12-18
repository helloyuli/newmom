package com.cnatii.mom.report.service;


import com.cnatii.mom.common.report.dto.add.DailyAssetVolumeBatchAddDto;

/**
 * <p>
 * 日件资产量报表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-09-13
 */
public interface DailyAssetVolumeService {


    /**
     * 批量添加
     *
     * @param addDto 添加dto
     */
    void batchAdd(DailyAssetVolumeBatchAddDto addDto);

}
