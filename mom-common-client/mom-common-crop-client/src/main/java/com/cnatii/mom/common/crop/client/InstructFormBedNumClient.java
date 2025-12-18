package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.fallback.InstructFormBedNumClientFallback;
import com.cnatii.mom.common.crop.dto.query.InstructFormBedNumQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormBedNumViewDto;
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
@FeignClient(value = "${application.crop.name}",path = "/remote/crop_instruct_form_bed_num", contextId = "InstructFormBedNumClient", fallback = InstructFormBedNumClientFallback.class)
public interface InstructFormBedNumClient {

    @PostMapping("/queryList")
    List<InstructFormBedNumViewDto> queryList(@RequestBody InstructFormBedNumQueryDto formBedNumQueryDto);
}
