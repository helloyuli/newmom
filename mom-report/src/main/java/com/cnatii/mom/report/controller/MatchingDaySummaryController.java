package com.cnatii.mom.report.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.report.biz.MatchingDaySummaryBiz;
import com.cnatii.mom.common.report.dto.add.MatchingDaySummaryAddDto;
import com.cnatii.mom.common.report.dto.modify.MatchingDaySummaryModifyDto;
import com.cnatii.mom.common.report.dto.query.MatchingDaySummaryQueryDto;
import com.cnatii.mom.common.report.dto.view.MatchingDaySummaryViewDto;
import com.cnatii.mom.report.entity.MatchingDaySummary;
import com.cnatii.mom.report.mapper.PageMapper;
import com.cnatii.mom.report.mapper.MatchingDaySummaryMapper;
import com.cnatii.mom.report.vo.input.MatchingDaySummaryPostVo;
import com.cnatii.mom.report.vo.input.MatchingDaySummaryPutVo;
import com.cnatii.mom.report.vo.output.MatchingDaySummaryGetVo;
import com.cnatii.mom.report.vo.query.MatchingDaySummaryQueryVo;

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
 * 配套日产量报表 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2025-09-11
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/matching-day-summary")
@Tag(name = "配套日产量报表")
public class MatchingDaySummaryController {

    private final MatchingDaySummaryBiz biz;

    @Autowired(required = false)
    public MatchingDaySummaryController(MatchingDaySummaryBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成配套日产量报表
     *
     * @param postMatchingDaySummaryVo 生成配套日产量报表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增配套日产量报表")
    public RestResult<String> add(@RequestBody @Valid MatchingDaySummaryPostVo postMatchingDaySummaryVo) {

        // 1、新增处理
        MatchingDaySummaryAddDto addDto = MatchingDaySummaryMapper.INSTANCE.postVo2Dto(postMatchingDaySummaryVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新配套日产量报表
     *
     * @param putMatchingDaySummaryVo 更新配套日产量报表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新配套日产量报表")
    public RestResult<String> update(@RequestBody @Valid MatchingDaySummaryPutVo putMatchingDaySummaryVo) {

        // 1、更新处理
        MatchingDaySummaryModifyDto modifyDto = MatchingDaySummaryMapper.INSTANCE.putVo2Dto(putMatchingDaySummaryVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除配套日产量报表
     *
     * @param id 配套日产量报表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除配套日产量报表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询配套日产量报表列表
     *
     * @param queryMatchingDaySummaryVo 查询配套日产量报表vo
     * @return 配套日产量报表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询配套日产量报表列表")
    public RestResult<List<MatchingDaySummaryGetVo>> queryPage(@RequestBody @Valid MatchingDaySummaryQueryVo queryMatchingDaySummaryVo) {

        //1、信息转换处理
        MatchingDaySummaryQueryDto queryMatchingDaySummaryDto = MatchingDaySummaryMapper.INSTANCE.queryVo2Dto(queryMatchingDaySummaryVo);

        //2、查询处理
        PageInfo<MatchingDaySummaryViewDto> pageInfo = biz.queryMatchingDaySummaryPage(queryMatchingDaySummaryDto);

        List<MatchingDaySummaryGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = MatchingDaySummaryMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询配套日产量报表列表（不分页）
     *
     * @param queryMatchingDaySummaryVo 查询配套日产量报表vo
     * @return 配套日产量报表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询配套日产量报表列表")
    public RestResult<List<MatchingDaySummaryGetVo>> queryList(@RequestBody @Valid MatchingDaySummaryQueryVo queryMatchingDaySummaryVo) {

        //1、信息转换处理
        MatchingDaySummaryQueryDto queryMatchingDaySummaryDto = MatchingDaySummaryMapper.INSTANCE.queryVo2Dto(queryMatchingDaySummaryVo);

        //2、查询处理
        List<MatchingDaySummary> viewDtoList = biz.queryList(queryMatchingDaySummaryDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<MatchingDaySummaryGetVo> getVoList = MatchingDaySummaryMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询配套日产量报表详情
     *
     * @param id 配套日产量报表ID
     * @return 配套日产量报表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据配套日产量报表ID查询配套日产量报表详情")
    public RestResult<MatchingDaySummaryGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        MatchingDaySummary viewMatchingDaySummaryDto = biz.queryById(id);
        if (viewMatchingDaySummaryDto == null) {
            return RestResult.success(null);
        }

        MatchingDaySummaryGetVo getMatchingDaySummaryVo = MatchingDaySummaryMapper.INSTANCE.entity2Vo(viewMatchingDaySummaryDto);
        return RestResult.success(getMatchingDaySummaryVo);
    }

}
