package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.crop.client.fallback.DispatchClientFallback;
import com.cnatii.mom.common.crop.dto.query.CropDispatchQueryDto;
import com.cnatii.mom.common.crop.dto.query.CropMatingStatisticQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropDispatchViewDto;
import com.cnatii.mom.common.crop.dto.view.MatingStatisticViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 裁片收发 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-23
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.crop.name}", path = "/remote/dispatch", contextId = "DispatchClient", fallback = DispatchClientFallback.class)
public interface DispatchClient {
    /**
     * 统计
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link MatingStatisticViewDto}>
     */
    @PostMapping(value = "/matingStatistic")
    List<MatingStatisticViewDto> matingStatistic(@RequestBody CropMatingStatisticQueryDto queryDto);

    /**
     * 裁片外发列表查询
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link CropDispatchViewDto}>
     */
    @PostMapping("/queryList")
    List<CropDispatchViewDto> queryList(@RequestBody CropDispatchQueryDto queryDto);
}
