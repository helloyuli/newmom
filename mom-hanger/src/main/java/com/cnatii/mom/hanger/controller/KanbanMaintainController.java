package com.cnatii.mom.hanger.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.modify.KanbanMaintainModifyDto;
import com.cnatii.mom.common.hanger.dto.query.KanbanMaintainQueryDto;
import com.cnatii.mom.common.hanger.dto.view.KanbanMaintainViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.hanger.mapper.KanbanMaintainMapper;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.service.KanbanMaintainService;
import com.cnatii.mom.hanger.vo.input.KanbanMaintainPutVo;
import com.cnatii.mom.hanger.vo.output.KanbanMaintainGetVo;
import com.cnatii.mom.hanger.vo.query.KanbanMaintainQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 看板数据维护 前端控制器
 * </p>
 *
 * @author sxm
 * @since 2023-12-29
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/kanban-maintain")
@Tag(name = "看板数据维护")
public class KanbanMaintainController {

    private final KanbanMaintainService service;

    @Autowired(required = false)
    public KanbanMaintainController(KanbanMaintainService service) {
        this.service = service;
    }

    /**
     * 更新看板数据维护
     *
     * @param putKanbanMaintainVo 更新看板数据维护vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新看板数据维护")
    public RestResult<String> update(@RequestBody @Valid KanbanMaintainPutVo putKanbanMaintainVo) {
        log.info("KanbanMaintainController#update,请求参数信息为putKanbanMaintainVo:{}", JsonUtils.toJsonString(putKanbanMaintainVo));

        // 1、更新处理
        KanbanMaintainModifyDto modifyDto = KanbanMaintainMapper.INSTANCE.putVo2Dto(putKanbanMaintainVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 分页查询看板数据维护列表
     *
     * @param queryKanbanMaintainVo 查询看板数据维护vo
     * @return 看板数据维护列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询看板数据维护列表")
    public RestResult<List<KanbanMaintainGetVo>> queryPage(@RequestBody @Valid KanbanMaintainQueryVo queryKanbanMaintainVo) {
        log.info("KanbanMaintainController#queryPage,请求参数信息为queryKanbanMaintainVo:{}", JsonUtils.toJsonString(queryKanbanMaintainVo));

        //1、信息转换处理
        KanbanMaintainQueryDto queryKanbanMaintainDto = KanbanMaintainMapper.INSTANCE.queryVo2Dto(queryKanbanMaintainVo);

        //2、查询处理
        PageInfo<KanbanMaintainViewDto> pageInfo = service.queryKanbanMaintainPage(queryKanbanMaintainDto);

        List<KanbanMaintainGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = KanbanMaintainMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 修复历史数据
     *
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/fixHistoryData")
    @Operation(summary = "修复历史数据")
    public RestResult<String> fixHistoryData(){
        service.fixHistoryData();
        return RestResult.success("修复成功");
    }

    /**
     * 导入看板数据
     */
    @PostMapping("/importKanbanData")
    @Operation(summary = "导入考勤")
    public RestResult<String> importKanbanData(@RequestParam("file") MultipartFile file){
        service.importKanbanData(file);
        return RestResult.success("导入成功");
    }

}
