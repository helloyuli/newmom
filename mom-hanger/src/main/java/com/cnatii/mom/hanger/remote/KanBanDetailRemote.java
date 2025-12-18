package com.cnatii.mom.hanger.remote;

import com.cnatii.mom.common.hanger.dto.add.KanbanMaintainDetailAddDto;
import com.cnatii.mom.common.hanger.dto.query.KanbanMaintainDetailQueryDto;
import com.cnatii.mom.common.hanger.dto.view.KanbanMaintainDetailViewDto;
import com.cnatii.mom.hanger.biz.KanbanMaintainDetailBiz;
import com.cnatii.mom.hanger.entity.KanbanMaintainDetail;
import com.cnatii.mom.hanger.mapper.KanbanMaintainDetailMapper;
import com.cnatii.mom.hanger.service.KanbanMaintainDetailService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


/**
 * 看板内部remote
 *
 * @author WangY
 * @date 2024/11/21
 */
@RestController
@Slf4j
@RequestMapping("/remote/hangerKanbanMaintainDetail")
public class KanBanDetailRemote {

    @Resource
    private KanbanMaintainDetailService service;

    @Resource
    private KanbanMaintainDetailBiz kanbanMaintainDetailBiz;


    @PostMapping("/queryList")
    List<KanbanMaintainDetailViewDto> queryList(@RequestBody KanbanMaintainDetailQueryDto dto) {
        return service.queryList(dto);
    }

    @PostMapping("/save")
    Boolean save(@RequestBody List<KanbanMaintainDetailAddDto> addDtoList) {
        return service.save(addDtoList);
    }


    /**
     * 获取看板每天的目标数
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link KanbanMaintainDetailViewDto }>
     */
    @PostMapping("/queryDayTargetNum")
    List<KanbanMaintainDetailViewDto> queryDayTargetNum(@RequestBody KanbanMaintainDetailQueryDto queryDto){
        List<KanbanMaintainDetail> kanbanMaintainDetails = kanbanMaintainDetailBiz.queryTargetNumByDay(queryDto);
        return KanbanMaintainDetailMapper.INSTANCE.entityList2ViewDtoList(kanbanMaintainDetails);
    }
}
