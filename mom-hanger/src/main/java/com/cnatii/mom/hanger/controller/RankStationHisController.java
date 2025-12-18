package com.cnatii.mom.hanger.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.hanger.biz.RankStationHisBiz;
import com.cnatii.mom.common.hanger.dto.add.RankStationHisAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankStationHisModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankStationHisQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankStationHisViewDto;
import com.cnatii.mom.hanger.entity.RankStationHis;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.RankStationHisMapper;
import com.cnatii.mom.hanger.vo.input.RankStationHisPostVo;
import com.cnatii.mom.hanger.vo.input.RankStationHisPutVo;
import com.cnatii.mom.hanger.vo.output.RankStationHisGetVo;
import com.cnatii.mom.hanger.vo.query.RankStationHisQueryVo;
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
 * 人机排位站位表-历史表 前端控制器
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/rank-station-his")
@Tag(name = "人机排位站位表-历史表")
public class RankStationHisController {

    private final RankStationHisBiz biz;

    @Autowired(required = false)
    public RankStationHisController(RankStationHisBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成人机排位站位表-历史表
     *
     * @param postRankStationHisVo 生成人机排位站位表-历史表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增人机排位站位表-历史表")
    public RestResult<String> add(@RequestBody @Valid RankStationHisPostVo postRankStationHisVo) {
        log.info("RankStationHisController#add,请求参数信息为postRankStationHisVo:{}", JsonUtils.toJsonString(postRankStationHisVo));

        // 1、新增处理
        RankStationHisAddDto addDto = RankStationHisMapper.INSTANCE.postVo2Dto(postRankStationHisVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新人机排位站位表-历史表
     *
     * @param putRankStationHisVo 更新人机排位站位表-历史表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新人机排位站位表-历史表")
    public RestResult<String> update(@RequestBody @Valid RankStationHisPutVo putRankStationHisVo) {
        log.info("RankStationHisController#update,请求参数信息为putRankStationHisVo:{}", JsonUtils.toJsonString(putRankStationHisVo));

        // 1、更新处理
        RankStationHisModifyDto modifyDto = RankStationHisMapper.INSTANCE.putVo2Dto(putRankStationHisVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除人机排位站位表-历史表
     *
     * @param id 人机排位站位表-历史表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除人机排位站位表-历史表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("RankStationHisController#delete,请求参数信息为id:{}", id);

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询人机排位站位表-历史表列表
     *
     * @param queryRankStationHisVo 查询人机排位站位表-历史表vo
     * @return 人机排位站位表-历史表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询人机排位站位表-历史表列表")
    public RestResult<List<RankStationHisGetVo>> queryPage(@RequestBody @Valid RankStationHisQueryVo queryRankStationHisVo) {
        log.info("RankStationHisController#queryPage,请求参数信息为queryRankStationHisVo:{}", JsonUtils.toJsonString(queryRankStationHisVo));

        //1、信息转换处理
        RankStationHisQueryDto queryRankStationHisDto = RankStationHisMapper.INSTANCE.queryVo2Dto(queryRankStationHisVo);

        //2、查询处理
        PageInfo<RankStationHisViewDto> pageInfo = biz.queryRankStationHisPage(queryRankStationHisDto);

        List<RankStationHisGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = RankStationHisMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询人机排位站位表-历史表列表（不分页）
     *
     * @param queryRankStationHisVo 查询人机排位站位表-历史表vo
     * @return 人机排位站位表-历史表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询人机排位站位表-历史表列表")
    public RestResult<List<RankStationHisGetVo>> queryList(@RequestBody @Valid RankStationHisQueryVo queryRankStationHisVo) {
        log.info("RankStationHisController#queryList,请求参数信息为queryRankStationHisVo:{}", JsonUtils.toJsonString(queryRankStationHisVo));

        //1、信息转换处理
        RankStationHisQueryDto queryRankStationHisDto = RankStationHisMapper.INSTANCE.queryVo2Dto(queryRankStationHisVo);

        //2、查询处理
        List<RankStationHis> viewDtoList = biz.queryList(queryRankStationHisDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<RankStationHisGetVo> getVoList = RankStationHisMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询人机排位站位表-历史表详情
     *
     * @param id 人机排位站位表-历史表ID
     * @return 人机排位站位表-历史表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据人机排位站位表-历史表ID查询人机排位站位表-历史表详情")
    public RestResult<RankStationHisGetVo> queryById(@PathVariable String id) {
        log.info("RankStationHisController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        RankStationHis viewRankStationHisDto = biz.queryById(id);
        if (viewRankStationHisDto == null) {
            return RestResult.success(null);
        }

        RankStationHisGetVo getRankStationHisVo = RankStationHisMapper.INSTANCE.entity2Vo(viewRankStationHisDto);
        return RestResult.success(getRankStationHisVo);
    }

}
