package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.crop.client.fallback.BedDetailClientFallback;
import com.cnatii.mom.common.crop.dto.query.CropMatingStatisticQueryDto;
import com.cnatii.mom.common.crop.dto.view.MatingStatisticViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 裁剪指令床次表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-11-04
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.crop.name}", path = "/remote/bedDetail", contextId = "BedDetailClient", fallback = BedDetailClientFallback.class)
public interface BedDetailClient {
    /**
     * 配对统计量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link MatingStatisticViewDto }>
     */
    @PostMapping(value = "/matingStatistic")
    List<MatingStatisticViewDto> matingStatistic(@RequestBody CropMatingStatisticQueryDto queryDto);
}
