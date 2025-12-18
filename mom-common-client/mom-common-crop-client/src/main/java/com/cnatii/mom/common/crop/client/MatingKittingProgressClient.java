package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.crop.client.fallback.MatingKittingProgressClientFallback;
import com.cnatii.mom.common.crop.dto.add.MatingKittingProgressAddDto;
import com.cnatii.mom.common.crop.dto.modify.MatingKittingProgressModifyDto;
import com.cnatii.mom.common.crop.dto.query.MatingKittingProgressQueryDto;
import com.cnatii.mom.common.crop.dto.view.MatingKittingProgressViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 配套齐套进度记录表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-08-14
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.crop.name}", path = "/remote/crop_mating_kitting_progress", contextId = "MatingKittingProgressClient", fallback = MatingKittingProgressClientFallback.class)
public interface MatingKittingProgressClient {

    @PostMapping("/batchAdd")
    Boolean batchAdd(@RequestBody List<MatingKittingProgressAddDto> batchAdd);

    @PostMapping("/batchModifyOrderNum")
    Boolean batchModifyOrderNum(@RequestBody List<MatingKittingProgressModifyDto> batchModify);

    @PostMapping("/batchModifyNum")
    Boolean batchModifyNum(@RequestBody List<MatingKittingProgressModifyDto> batchModify);

    @PostMapping("/queryList")
    List<MatingKittingProgressViewDto> queryList(@RequestBody MatingKittingProgressQueryDto queryDto);
}
