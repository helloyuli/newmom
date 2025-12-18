package com.cnatii.mom.common.report.client.fallback;

import com.cnatii.mom.common.report.client.DailyAssetVolumeClient;
import com.cnatii.mom.common.report.dto.add.DailyAssetVolumeBatchAddDto;
import org.springframework.stereotype.Component;

/**
 * <p>
 * 日件资产量报表
 * </p>
 *
 * @author WangY
 * @since 2024-09-13
 */
@Component
public class DailyAssetVolumeClientFallback implements DailyAssetVolumeClient {

    /**
     * 批量添加
     *
     * @param addDto 添加dto
     */
    @Override
    public void batchAdd(DailyAssetVolumeBatchAddDto addDto) {
        throw new RuntimeException();
    }
}
