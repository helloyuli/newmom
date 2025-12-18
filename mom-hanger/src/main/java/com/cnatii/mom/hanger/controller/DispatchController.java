package com.cnatii.mom.hanger.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.add.DispatchAddDto;
import com.cnatii.mom.common.hanger.dto.modify.DispatchModifyDto;
import com.cnatii.mom.common.hanger.dto.query.DispatchQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchViewDto;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.hanger.mapper.DispatchMapper;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.service.DispatchService;
import com.cnatii.mom.hanger.vo.input.DispatchPostVo;
import com.cnatii.mom.hanger.vo.input.DispatchPutVo;
import com.cnatii.mom.hanger.vo.output.DispatchGetVo;
import com.cnatii.mom.hanger.vo.query.DispatchQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 派工主表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/dispatch")
@Tag(name = "派工主表")
public class DispatchController {

    @Resource
    private DispatchService service;

    @PostMapping("/initDispatch")
    @Operation(summary = "初始化派工主表")
    public RestResult<String> initDispatch(@RequestBody @Valid DispatchPostVo postVo){
        DispatchAddDto addDto = DispatchMapper.INSTANCE.postVo2Dto(postVo);
        service.initDispatch(addDto);
        return RestResult.success("同步成功");
    }


    /**
     * 更新派工主表
     *
     * @param putDispatchVo 更新派工主表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新派工主表")
    public RestResult<String> update(@RequestBody @Valid DispatchPutVo putDispatchVo) {
        // 1、更新处理
        DispatchModifyDto modifyDto = DispatchMapper.INSTANCE.putVo2Dto(putDispatchVo);
        service.update(modifyDto);
        return RestResult.success("更新成功");
    }


    /**
     * 分页查询派工主表列表
     *
     * @param queryDispatchVo 查询派工主表vo
     * @return 派工主表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询派工主表列表")
    public RestResult<List<DispatchGetVo>> queryPage(@RequestBody @Valid DispatchQueryVo queryDispatchVo) {

        //1、信息转换处理
        DispatchQueryDto queryDispatchDto = DispatchMapper.INSTANCE.queryVo2Dto(queryDispatchVo);

        //2、查询处理
        PageInfo<DispatchViewDto> pageInfo = service.queryPage(queryDispatchDto);

        List<DispatchGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = DispatchMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询派工主表详情
     *
     * @param id 派工主表ID
     * @return 派工主表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据派工主表ID查询派工主表详情")
    public RestResult<DispatchGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        DispatchViewDto viewDispatchDto = service.queryById(id);
        if (viewDispatchDto == null) {
            return RestResult.success(null);
        }
        DispatchGetVo getDispatchVo = DispatchMapper.INSTANCE.viewDto2Vo(viewDispatchDto);
        return RestResult.success(getDispatchVo);
    }


    /**
     * 修改派工工序排序
     *
     * @param putDispatchVo 发送电子邮件
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/changeProcessSort")
    @Operation(summary = "修改派工工序排序")
    public RestResult<String> changeProcessSort(@RequestBody @Valid DispatchPutVo putDispatchVo){
        DispatchModifyDto modifyDto = DispatchMapper.INSTANCE.putVo2Dto(putDispatchVo);
        service.changeProcessSort(modifyDto);
        return RestResult.success("修改成功");
    }

    /**
     * 修改派工状态
     *
     * @param putVo 把vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/updateStatus")
    @Operation(summary = "修改派工状态")
    public RestResult<String> updateStatus(@RequestBody DispatchPutVo putVo){
        DispatchModifyDto modifyDto = DispatchMapper.INSTANCE.putVo2Dto(putVo);
        service.updateStatus(modifyDto);
        return RestResult.success("修改成功");
    }


    /**
     * 人机排位工序流主动同步款式工序流
     *
     * @param queryVo 查询vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/syncRankProcessFlow")
    @Operation(summary = "人机排位工序流主动同步款式工序流")
    @RepeatSubmit
    public RestResult<String> syncRankProcessFlow(@RequestBody DispatchQueryVo queryVo) {
        service.syncRankProcessFlow(queryVo.getId());
        return RestResult.success("同步成功");
    }

}
