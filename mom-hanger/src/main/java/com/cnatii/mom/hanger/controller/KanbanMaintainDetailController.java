package com.cnatii.mom.hanger.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.query.KanbanMaintainDetailQueryDto;
import com.cnatii.mom.common.hanger.dto.query.KanbanMaintainQueryDto;
import com.cnatii.mom.common.hanger.dto.view.KanbanMaintainDetailViewDto;
import com.cnatii.mom.common.hanger.dto.view.KanbanMaintainViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.hanger.mapper.KanbanMaintainDetailMapper;
import com.cnatii.mom.hanger.mapper.KanbanMaintainMapper;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.service.KanbanMaintainDetailService;
import com.cnatii.mom.hanger.vo.output.KanbanMaintainDetailGetVo;
import com.cnatii.mom.hanger.vo.output.KanbanMaintainGetVo;
import com.cnatii.mom.hanger.vo.query.KanbanMaintainDetailQueryVo;
import com.cnatii.mom.hanger.vo.query.KanbanMaintainQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 看板数据维护明细 前端控制器
 * </p>
 *
 * @author sxm
 * @since 2023-12-29
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/kanban-maintain-detail")
@RequiredArgsConstructor
@Tag(name = "看板数据维护明细")
public class KanbanMaintainDetailController {

    private final KanbanMaintainDetailService service;

    @PostMapping("/queryModelList")
    @Operation(summary = "根据条件查询看板数据明细款式列表")
    public RestResult<List<KanbanMaintainDetailGetVo>> queryModelList(@RequestBody @Valid KanbanMaintainDetailQueryVo kanbanMaintainDetailQueryVo) {

        //1、信息转换处理
        KanbanMaintainDetailQueryDto queryKanbanMaintainDto = KanbanMaintainDetailMapper.INSTANCE.queryVo2Dto(kanbanMaintainDetailQueryVo);

        //2、查询处理
        List<KanbanMaintainDetailViewDto> kanbanMaintainDetailViewDtos = service.queryModelList(queryKanbanMaintainDto);

        List<KanbanMaintainDetailGetVo> getVoList = new ArrayList<>();
        if (kanbanMaintainDetailViewDtos != null) {
            getVoList = KanbanMaintainDetailMapper.INSTANCE.viewDtoList2Vo(kanbanMaintainDetailViewDtos);
        }
        return RestResult.success(getVoList);
    }

}
