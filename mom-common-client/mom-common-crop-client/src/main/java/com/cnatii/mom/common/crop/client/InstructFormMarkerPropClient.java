package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.crop.client.fallback.InstructFormMarkerPropClientFallback;
import com.cnatii.mom.common.crop.dto.add.InstructFormMarkerPropAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormMarkerPropModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormMarkerPropQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormMarkerPropViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 裁剪任务主表(布种) 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.crop.name}", path = "/remote/crop_instruct_form_marker_prop", contextId = "InstructFormMarkerPropClient", fallback = InstructFormMarkerPropClientFallback.class)
public interface InstructFormMarkerPropClient {

    /**
     * 查询任务列表
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/queryList")
    List<InstructFormMarkerPropViewDto> queryList(@RequestBody InstructFormMarkerPropQueryDto queryDto);

    /**
     * 删除任务数据
     *
     * @param modifyDto
     * @return
     */
    @PostMapping("/delete")
    Boolean delete(@RequestBody InstructFormMarkerPropModifyDto modifyDto);

    /**
     * 批量添加任务数据(按照款维度来)
     *
     * @param formMarkerPropAddDto
     * @return
     */
    @PostMapping("/batchAddByModel")
    Boolean batchAddByModel(@RequestBody InstructFormMarkerPropAddDto formMarkerPropAddDto);
}
