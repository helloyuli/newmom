package com.cnatii.mom.common.report.client;

import com.cnatii.mom.common.report.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.report.client.fallback.DailyAssetVolumeClientFallback;
import com.cnatii.mom.common.report.dto.add.DailyAssetVolumeBatchAddDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * <p>
 * 日件资产量报表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-09-13
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.report.name}", path = "/remote/report_daily_asset_volume", contextId = "DailyAssetVolumeClient", fallback = DailyAssetVolumeClientFallback.class)
public interface DailyAssetVolumeClient {

    /**
     * 批量添加
     *
     * @param addDto 添加dto
     */
    @PostMapping("/batchAdd")
    void batchAdd(@RequestBody DailyAssetVolumeBatchAddDto addDto);

}
