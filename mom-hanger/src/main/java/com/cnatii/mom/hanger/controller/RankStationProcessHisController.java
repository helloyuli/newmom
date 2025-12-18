package com.cnatii.mom.hanger.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.hanger.biz.RankStationProcessHisBiz;
import com.cnatii.mom.common.hanger.dto.add.RankStationProcessHisAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankStationProcessHisModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankStationProcessHisQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankStationProcessHisViewDto;
import com.cnatii.mom.hanger.entity.RankStationProcessHis;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.RankStationProcessHisMapper;
import com.cnatii.mom.hanger.vo.input.RankStationProcessHisPostVo;
import com.cnatii.mom.hanger.vo.input.RankStationProcessHisPutVo;
import com.cnatii.mom.hanger.vo.output.RankStationProcessHisGetVo;
import com.cnatii.mom.hanger.vo.query.RankStationProcessHisQueryVo;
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
 * 人机排位站位工序表-历史表 前端控制器
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/rank-station-process-his")
@Tag(name = "人机排位站位工序表-历史表")
public class RankStationProcessHisController {

    private final RankStationProcessHisBiz biz;

    @Autowired(required = false)
    public RankStationProcessHisController(RankStationProcessHisBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成人机排位站位工序表-历史表
     *
     * @param postRankStationProcessHisVo 生成人机排位站位工序表-历史表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增人机排位站位工序表-历史表")
    public RestResult<String> add(@RequestBody @Valid RankStationProcessHisPostVo postRankStationProcessHisVo) {
        log.info("RankStationProcessHisController#add,请求参数信息为postRankStationProcessHisVo:{}", JsonUtils.toJsonString(postRankStationProcessHisVo));

        // 1、新增处理
        RankStationProcessHisAddDto addDto = RankStationProcessHisMapper.INSTANCE.postVo2Dto(postRankStationProcessHisVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新人机排位站位工序表-历史表
     *
     * @param putRankStationProcessHisVo 更新人机排位站位工序表-历史表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新人机排位站位工序表-历史表")
    public RestResult<String> update(@RequestBody @Valid RankStationProcessHisPutVo putRankStationProcessHisVo) {
        log.info("RankStationProcessHisController#update,请求参数信息为putRankStationProcessHisVo:{}", JsonUtils.toJsonString(putRankStationProcessHisVo));

        // 1、更新处理
        RankStationProcessHisModifyDto modifyDto = RankStationProcessHisMapper.INSTANCE.putVo2Dto(putRankStationProcessHisVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除人机排位站位工序表-历史表
     *
     * @param id 人机排位站位工序表-历史表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除人机排位站位工序表-历史表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("RankStationProcessHisController#delete,请求参数信息为id:{}", id);

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询人机排位站位工序表-历史表列表
     *
     * @param queryRankStationProcessHisVo 查询人机排位站位工序表-历史表vo
     * @return 人机排位站位工序表-历史表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询人机排位站位工序表-历史表列表")
    public RestResult<List<RankStationProcessHisGetVo>> queryPage(@RequestBody @Valid RankStationProcessHisQueryVo queryRankStationProcessHisVo) {
        log.info("RankStationProcessHisController#queryPage,请求参数信息为queryRankStationProcessHisVo:{}", JsonUtils.toJsonString(queryRankStationProcessHisVo));

        //1、信息转换处理
        RankStationProcessHisQueryDto queryRankStationProcessHisDto = RankStationProcessHisMapper.INSTANCE.queryVo2Dto(queryRankStationProcessHisVo);

        //2、查询处理
        PageInfo<RankStationProcessHisViewDto> pageInfo = biz.queryRankStationProcessHisPage(queryRankStationProcessHisDto);

        List<RankStationProcessHisGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = RankStationProcessHisMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询人机排位站位工序表-历史表列表（不分页）
     *
     * @param queryRankStationProcessHisVo 查询人机排位站位工序表-历史表vo
     * @return 人机排位站位工序表-历史表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询人机排位站位工序表-历史表列表")
    public RestResult<List<RankStationProcessHisGetVo>> queryList(@RequestBody @Valid RankStationProcessHisQueryVo queryRankStationProcessHisVo) {
        log.info("RankStationProcessHisController#queryList,请求参数信息为queryRankStationProcessHisVo:{}", JsonUtils.toJsonString(queryRankStationProcessHisVo));

        //1、信息转换处理
        RankStationProcessHisQueryDto queryRankStationProcessHisDto = RankStationProcessHisMapper.INSTANCE.queryVo2Dto(queryRankStationProcessHisVo);

        //2、查询处理
        List<RankStationProcessHis> viewDtoList = biz.queryList(queryRankStationProcessHisDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<RankStationProcessHisGetVo> getVoList = RankStationProcessHisMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询人机排位站位工序表-历史表详情
     *
     * @param id 人机排位站位工序表-历史表ID
     * @return 人机排位站位工序表-历史表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据人机排位站位工序表-历史表ID查询人机排位站位工序表-历史表详情")
    public RestResult<RankStationProcessHisGetVo> queryById(@PathVariable String id) {
        log.info("RankStationProcessHisController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        RankStationProcessHis viewRankStationProcessHisDto = biz.queryById(id);
        if (viewRankStationProcessHisDto == null) {
            return RestResult.success(null);
        }

        RankStationProcessHisGetVo getRankStationProcessHisVo = RankStationProcessHisMapper.INSTANCE.entity2Vo(viewRankStationProcessHisDto);
        return RestResult.success(getRankStationProcessHisVo);
    }

}
