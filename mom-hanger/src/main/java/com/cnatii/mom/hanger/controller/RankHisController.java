package com.cnatii.mom.hanger.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.hanger.biz.RankHisBiz;
import com.cnatii.mom.common.hanger.dto.add.RankHisAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankHisModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankHisQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankHisViewDto;
import com.cnatii.mom.hanger.entity.RankHis;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.RankHisMapper;
import com.cnatii.mom.hanger.vo.input.RankHisPostVo;
import com.cnatii.mom.hanger.vo.input.RankHisPutVo;
import com.cnatii.mom.hanger.vo.output.RankHisGetVo;
import com.cnatii.mom.hanger.vo.query.RankHisQueryVo;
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
 * 人机排位主表-历史表 前端控制器
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/rank-his")
@Tag(name = "人机排位主表-历史表")
public class RankHisController {

    private final RankHisBiz biz;

    @Autowired(required = false)
    public RankHisController(RankHisBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成人机排位主表-历史表
     *
     * @param postRankHisVo 生成人机排位主表-历史表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增人机排位主表-历史表")
    public RestResult<String> add(@RequestBody @Valid RankHisPostVo postRankHisVo) {
        log.info("RankHisController#add,请求参数信息为postRankHisVo:{}", JsonUtils.toJsonString(postRankHisVo));

        // 1、新增处理
        RankHisAddDto addDto = RankHisMapper.INSTANCE.postVo2Dto(postRankHisVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新人机排位主表-历史表
     *
     * @param putRankHisVo 更新人机排位主表-历史表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新人机排位主表-历史表")
    public RestResult<String> update(@RequestBody @Valid RankHisPutVo putRankHisVo) {
        log.info("RankHisController#update,请求参数信息为putRankHisVo:{}", JsonUtils.toJsonString(putRankHisVo));

        // 1、更新处理
        RankHisModifyDto modifyDto = RankHisMapper.INSTANCE.putVo2Dto(putRankHisVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除人机排位主表-历史表
     *
     * @param id 人机排位主表-历史表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除人机排位主表-历史表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("RankHisController#delete,请求参数信息为id:{}", id);

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询人机排位主表-历史表列表
     *
     * @param queryRankHisVo 查询人机排位主表-历史表vo
     * @return 人机排位主表-历史表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询人机排位主表-历史表列表")
    public RestResult<List<RankHisGetVo>> queryPage(@RequestBody @Valid RankHisQueryVo queryRankHisVo) {
        log.info("RankHisController#queryPage,请求参数信息为queryRankHisVo:{}", JsonUtils.toJsonString(queryRankHisVo));

        //1、信息转换处理
        RankHisQueryDto queryRankHisDto = RankHisMapper.INSTANCE.queryVo2Dto(queryRankHisVo);

        //2、查询处理
        PageInfo<RankHisViewDto> pageInfo = biz.queryRankHisPage(queryRankHisDto);

        List<RankHisGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = RankHisMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询人机排位主表-历史表列表（不分页）
     *
     * @param queryRankHisVo 查询人机排位主表-历史表vo
     * @return 人机排位主表-历史表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询人机排位主表-历史表列表")
    public RestResult<List<RankHisGetVo>> queryList(@RequestBody @Valid RankHisQueryVo queryRankHisVo) {
        log.info("RankHisController#queryList,请求参数信息为queryRankHisVo:{}", JsonUtils.toJsonString(queryRankHisVo));

        //1、信息转换处理
        RankHisQueryDto queryRankHisDto = RankHisMapper.INSTANCE.queryVo2Dto(queryRankHisVo);

        //2、查询处理
        List<RankHis> viewDtoList = biz.queryList(queryRankHisDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<RankHisGetVo> getVoList = RankHisMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询人机排位主表-历史表详情
     *
     * @param id 人机排位主表-历史表ID
     * @return 人机排位主表-历史表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据人机排位主表-历史表ID查询人机排位主表-历史表详情")
    public RestResult<RankHisGetVo> queryById(@PathVariable String id) {
        log.info("RankHisController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        RankHis viewRankHisDto = biz.queryById(id);
        if (viewRankHisDto == null) {
            return RestResult.success(null);
        }

        RankHisGetVo getRankHisVo = RankHisMapper.INSTANCE.entity2Vo(viewRankHisDto);
        return RestResult.success(getRankHisVo);
    }

}
