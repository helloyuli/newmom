package com.cnatii.mom.report.remote;

import com.cnatii.mom.common.report.dto.add.DailyAssetVolumeBatchAddDto;
import com.cnatii.mom.report.service.DailyAssetVolumeService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 日件资产量报表远程调用
 *
 * @author zhuangwj
 * @date 2023/11/24
 */
@RestController
@RequestMapping("/remote/report_daily_asset_volume")
public class DailyAssetVolumeRemote {

    @Resource
    private DailyAssetVolumeService dailyAssetVolumeService;



    /**
     * 批量添加
     *
     * @param addDto 添加dto
     */
    @PostMapping("/batchAdd")
    public void batchAdd(@RequestBody DailyAssetVolumeBatchAddDto addDto){
        dailyAssetVolumeService.batchAdd(addDto);
    }
}

