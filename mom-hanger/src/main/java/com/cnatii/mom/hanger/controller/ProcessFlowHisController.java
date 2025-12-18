package com.cnatii.mom.hanger.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.hanger.biz.ProcessFlowHisBiz;
import com.cnatii.mom.common.hanger.dto.add.ProcessFlowHisAddDto;
import com.cnatii.mom.common.hanger.dto.modify.ProcessFlowHisModifyDto;
import com.cnatii.mom.common.hanger.dto.query.ProcessFlowHisQueryDto;
import com.cnatii.mom.common.hanger.dto.view.ProcessFlowHisViewDto;
import com.cnatii.mom.hanger.entity.ProcessFlowHis;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.ProcessFlowHisMapper;
import com.cnatii.mom.hanger.vo.input.ProcessFlowHisPostVo;
import com.cnatii.mom.hanger.vo.input.ProcessFlowHisPutVo;
import com.cnatii.mom.hanger.vo.output.ProcessFlowHisGetVo;
import com.cnatii.mom.hanger.vo.query.ProcessFlowHisQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 款式工序流-历史表 前端控制器
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/process-flow-his")
@Tag(name = "款式工序流-历史表")
public class ProcessFlowHisController {

    private final ProcessFlowHisBiz biz;

    @Autowired(required = false)
    public ProcessFlowHisController(ProcessFlowHisBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成款式工序流-历史表
     *
     * @param postProcessFlowHisVo 生成款式工序流-历史表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增款式工序流-历史表")
    public RestResult<String> add(@RequestBody @Valid ProcessFlowHisPostVo postProcessFlowHisVo) {
        log.info("ProcessFlowHisController#add,请求参数信息为postProcessFlowHisVo:{}", JsonUtils.toJsonString(postProcessFlowHisVo));

        // 1、新增处理
        ProcessFlowHisAddDto addDto = ProcessFlowHisMapper.INSTANCE.postVo2Dto(postProcessFlowHisVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新款式工序流-历史表
     *
     * @param putProcessFlowHisVo 更新款式工序流-历史表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新款式工序流-历史表")
    public RestResult<String> update(@RequestBody @Valid ProcessFlowHisPutVo putProcessFlowHisVo) {
        log.info("ProcessFlowHisController#update,请求参数信息为putProcessFlowHisVo:{}", JsonUtils.toJsonString(putProcessFlowHisVo));

        // 1、更新处理
        ProcessFlowHisModifyDto modifyDto = ProcessFlowHisMapper.INSTANCE.putVo2Dto(putProcessFlowHisVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除款式工序流-历史表
     *
     * @param id 款式工序流-历史表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除款式工序流-历史表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("ProcessFlowHisController#delete,请求参数信息为id:{}", id);

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询款式工序流-历史表列表
     *
     * @param queryProcessFlowHisVo 查询款式工序流-历史表vo
     * @return 款式工序流-历史表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询款式工序流-历史表列表")
    public RestResult<List<ProcessFlowHisGetVo>> queryPage(@RequestBody @Valid ProcessFlowHisQueryVo queryProcessFlowHisVo) {
        log.info("ProcessFlowHisController#queryPage,请求参数信息为queryProcessFlowHisVo:{}", JsonUtils.toJsonString(queryProcessFlowHisVo));

        //1、信息转换处理
        ProcessFlowHisQueryDto queryProcessFlowHisDto = ProcessFlowHisMapper.INSTANCE.queryVo2Dto(queryProcessFlowHisVo);

        //2、查询处理
        PageInfo<ProcessFlowHisViewDto> pageInfo = biz.queryProcessFlowHisPage(queryProcessFlowHisDto);

        List<ProcessFlowHisGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ProcessFlowHisMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询款式工序流-历史表列表（不分页）
     *
     * @param queryProcessFlowHisVo 查询款式工序流-历史表vo
     * @return 款式工序流-历史表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询款式工序流-历史表列表")
    public RestResult<List<ProcessFlowHisGetVo>> queryList(@RequestBody @Valid ProcessFlowHisQueryVo queryProcessFlowHisVo) {
        log.info("ProcessFlowHisController#queryList,请求参数信息为queryProcessFlowHisVo:{}", JsonUtils.toJsonString(queryProcessFlowHisVo));

        //1、信息转换处理
        ProcessFlowHisQueryDto queryProcessFlowHisDto = ProcessFlowHisMapper.INSTANCE.queryVo2Dto(queryProcessFlowHisVo);

        //2、查询处理
        List<ProcessFlowHis> viewDtoList = biz.queryList(queryProcessFlowHisDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ProcessFlowHisGetVo> getVoList = ProcessFlowHisMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询款式工序流-历史表详情
     *
     * @param id 款式工序流-历史表ID
     * @return 款式工序流-历史表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据款式工序流-历史表ID查询款式工序流-历史表详情")
    public RestResult<ProcessFlowHisGetVo> queryById(@PathVariable String id) {
        log.info("ProcessFlowHisController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        ProcessFlowHis viewProcessFlowHisDto = biz.queryById(id);
        if (viewProcessFlowHisDto == null) {
            return RestResult.success(null);
        }

        ProcessFlowHisGetVo getProcessFlowHisVo = ProcessFlowHisMapper.INSTANCE.entity2Vo(viewProcessFlowHisDto);
        return RestResult.success(getProcessFlowHisVo);
    }

}
