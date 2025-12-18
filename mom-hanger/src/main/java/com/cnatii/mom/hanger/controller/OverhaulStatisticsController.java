package com.cnatii.mom.hanger.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.hanger.biz.OverhaulStatisticsBiz;
import com.cnatii.mom.common.hanger.dto.add.OverhaulStatisticsAddDto;
import com.cnatii.mom.common.hanger.dto.modify.OverhaulStatisticsModifyDto;
import com.cnatii.mom.common.hanger.dto.query.OverhaulStatisticsQueryDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulStatisticsViewDto;
import com.cnatii.mom.hanger.entity.OverhaulStatistics;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.OverhaulStatisticsMapper;
import com.cnatii.mom.hanger.service.OverhaulStatisticsService;
import com.cnatii.mom.hanger.vo.input.OverhaulStatisticsPostVo;
import com.cnatii.mom.hanger.vo.input.OverhaulStatisticsPutVo;
import com.cnatii.mom.hanger.vo.output.OverhaulStatisticsGetVo;
import com.cnatii.mom.hanger.vo.query.OverhaulStatisticsQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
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
 * 吊挂返修处理统计表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-08-19
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/overhaulStatistics")
@Tag(name = "吊挂返修处理统计表")
public class OverhaulStatisticsController {

    @Resource
    private OverhaulStatisticsBiz biz;

    @Resource
    private OverhaulStatisticsService service;

    /**
     * 生成吊挂返修处理统计表
     *
     * @param postOverhaulStatisticsVo 生成吊挂返修处理统计表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增吊挂返修处理统计表")
    public RestResult<String> add(@RequestBody @Valid OverhaulStatisticsPostVo postOverhaulStatisticsVo) {
        // 1、新增处理
        OverhaulStatisticsAddDto addDto = OverhaulStatisticsMapper.INSTANCE.postVo2Dto(postOverhaulStatisticsVo);
        service.create(addDto);
        return RestResult.success("新增成功");
    }


    /**
     * 更新吊挂返修处理统计表
     *
     * @param putOverhaulStatisticsVo 更新吊挂返修处理统计表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新吊挂返修处理统计表")
    public RestResult<String> update(@RequestBody @Valid OverhaulStatisticsPutVo putOverhaulStatisticsVo) {

        // 1、更新处理
        OverhaulStatisticsModifyDto modifyDto = OverhaulStatisticsMapper.INSTANCE.putVo2Dto(putOverhaulStatisticsVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除吊挂返修处理统计表
     *
     * @param id 吊挂返修处理统计表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除吊挂返修处理统计表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询吊挂返修处理统计表列表
     *
     * @param queryOverhaulStatisticsVo 查询吊挂返修处理统计表vo
     * @return 吊挂返修处理统计表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询吊挂返修处理统计表列表")
    public RestResult<List<OverhaulStatisticsGetVo>> queryPage(@RequestBody @Valid OverhaulStatisticsQueryVo queryOverhaulStatisticsVo) {

        //1、信息转换处理
        OverhaulStatisticsQueryDto queryOverhaulStatisticsDto = OverhaulStatisticsMapper.INSTANCE.queryVo2Dto(queryOverhaulStatisticsVo);

        //2、查询处理
        PageInfo<OverhaulStatisticsViewDto> pageInfo = service.queryOverhaulStatisticsPage(queryOverhaulStatisticsDto);

        List<OverhaulStatisticsGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = OverhaulStatisticsMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询吊挂返修处理统计表列表（不分页）
     *
     * @param queryOverhaulStatisticsVo 查询吊挂返修处理统计表vo
     * @return 吊挂返修处理统计表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询吊挂返修处理统计表列表")
    public RestResult<List<OverhaulStatisticsGetVo>> queryList(@RequestBody @Valid OverhaulStatisticsQueryVo queryOverhaulStatisticsVo) {

        //1、信息转换处理
        OverhaulStatisticsQueryDto queryOverhaulStatisticsDto = OverhaulStatisticsMapper.INSTANCE.queryVo2Dto(queryOverhaulStatisticsVo);

        //2、查询处理
        List<OverhaulStatistics> viewDtoList = biz.queryList(queryOverhaulStatisticsDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<OverhaulStatisticsGetVo> getVoList = OverhaulStatisticsMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询吊挂返修处理统计表详情
     *
     * @param id 吊挂返修处理统计表ID
     * @return 吊挂返修处理统计表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据吊挂返修处理统计表ID查询吊挂返修处理统计表详情")
    public RestResult<OverhaulStatisticsGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        OverhaulStatistics viewOverhaulStatisticsDto = biz.queryById(id);
        if (viewOverhaulStatisticsDto == null) {
            return RestResult.success(null);
        }

        OverhaulStatisticsGetVo getOverhaulStatisticsVo = OverhaulStatisticsMapper.INSTANCE.entity2Vo(viewOverhaulStatisticsDto);
        return RestResult.success(getOverhaulStatisticsVo);
    }

    @PostMapping("/export")
    @Operation(summary = "导出吊挂返修处理统计表")
    public void export(@RequestBody @Valid  OverhaulStatisticsQueryVo statisticsQueryVo, HttpServletResponse response) {
        service.export(OverhaulStatisticsMapper.INSTANCE.queryVo2Dto(statisticsQueryVo), response);
    }

}
