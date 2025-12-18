package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.KanbanMaintainClientFallback;
import com.cnatii.mom.common.hanger.dto.add.KanbanMaintainAddDto;
import com.cnatii.mom.common.hanger.dto.query.KanbanMaintainQueryDto;
import com.cnatii.mom.common.hanger.dto.view.KanbanMaintainViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 看板数据维护 服务类
 * </p>
 *
 * @author sxm
 * @since 2023-12-29
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hangerKanbanMaintain", contextId = "KanbanMaintainClient", fallback = KanbanMaintainClientFallback.class)
public interface KanbanMaintainClient {

    /**
     * 查询列表
     *
     * @param dto 到
     * @return {@link List }<{@link KanbanMaintainViewDto }>
     */
    @PostMapping("/queryList")
    List<KanbanMaintainViewDto> queryList(@RequestBody KanbanMaintainQueryDto dto);

    /**
     * 新增
     *
     * @param addDtoList 将dto添加到列表
     * @return {@link Boolean }
     */
    @PostMapping("/save")
    Boolean save(@RequestBody List<KanbanMaintainAddDto> addDtoList);
}
