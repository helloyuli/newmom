package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.fallback.InstructFormBedClientFallback;
import com.cnatii.mom.common.crop.dto.modify.InstructFormBedModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormBedQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormBedViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 裁剪任务床次唛架 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@FeignClient(value = "${application.crop.name}", path = "/remote/crop_instruct_form_bed", contextId = "InstructFormBedClient", fallback = InstructFormBedClientFallback.class)
public interface InstructFormBedClient {

    @PostMapping("/queryList")
    List<InstructFormBedViewDto> queryList(@RequestBody InstructFormBedQueryDto formBedQueryDto);

    @PostMapping("/saveOrUpdateSync")
    Boolean saveOrUpdateSync(@RequestBody InstructFormBedModifyDto bedModifyDto);
}
