package com.cnatii.mom.common.crop.client.fallback;

import com.cnatii.mom.common.crop.client.BedDetailClient;
import com.cnatii.mom.common.crop.dto.query.CropMatingStatisticQueryDto;
import com.cnatii.mom.common.crop.dto.view.MatingStatisticViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 裁剪指令床次表
 * </p>
 *
 * @author WangY
 * @since 2023-11-04
 */
@Component
public class BedDetailClientFallback implements BedDetailClient {

    @Override
    public List<MatingStatisticViewDto> matingStatistic(CropMatingStatisticQueryDto queryDto) {
        return null;
    }
}
