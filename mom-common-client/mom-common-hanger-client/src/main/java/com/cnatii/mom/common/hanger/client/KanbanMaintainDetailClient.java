package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.KanbanMaintainDetailClientFallback;
import com.cnatii.mom.common.hanger.dto.add.KanbanMaintainDetailAddDto;
import com.cnatii.mom.common.hanger.dto.query.KanbanMaintainDetailQueryDto;
import com.cnatii.mom.common.hanger.dto.view.KanbanMaintainDetailViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 看板数据维护明细 服务类
 * </p>
 *
 * @author sxm
 * @since 2023-12-29
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hangerKanbanMaintainDetail", contextId = "KanbanMaintainDetailClient", fallback = KanbanMaintainDetailClientFallback.class)
public interface KanbanMaintainDetailClient {

    /**
     * 查询列表
     *
     * @param dto 到
     * @return {@link List }<{@link KanbanMaintainDetailViewDto }>
     */
    @PostMapping("/queryList")
    List<KanbanMaintainDetailViewDto> queryList(@RequestBody KanbanMaintainDetailQueryDto dto);

    /**
     * 拯救
     *
     * @param detailAddDtoList 详细信息添加到列表
     */
    @PostMapping("/save")
    void save(@RequestBody List<KanbanMaintainDetailAddDto> detailAddDtoList);

    /**
     * 获取看板每天的目标数
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link KanbanMaintainDetailViewDto }>
     */
    @PostMapping("/queryDayTargetNum")
    List<KanbanMaintainDetailViewDto> queryDayTargetNum(@RequestBody KanbanMaintainDetailQueryDto queryDto);
}
