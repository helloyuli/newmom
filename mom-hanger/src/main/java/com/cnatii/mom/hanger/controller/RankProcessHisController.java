package com.cnatii.mom.hanger.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.hanger.biz.RankProcessHisBiz;
import com.cnatii.mom.common.hanger.dto.add.RankProcessHisAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankProcessHisModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankProcessHisQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessHisViewDto;
import com.cnatii.mom.hanger.entity.RankProcessHis;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.RankProcessHisMapper;
import com.cnatii.mom.hanger.vo.input.RankProcessHisPostVo;
import com.cnatii.mom.hanger.vo.input.RankProcessHisPutVo;
import com.cnatii.mom.hanger.vo.output.RankProcessHisGetVo;
import com.cnatii.mom.hanger.vo.query.RankProcessHisQueryVo;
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
 * 人机排位工序表-历史表 前端控制器
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/rank-process-his")
@Tag(name = "人机排位工序表-历史表")
public class RankProcessHisController {

    private final RankProcessHisBiz biz;

    @Autowired(required = false)
    public RankProcessHisController(RankProcessHisBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成人机排位工序表-历史表
     *
     * @param postRankProcessHisVo 生成人机排位工序表-历史表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增人机排位工序表-历史表")
    public RestResult<String> add(@RequestBody @Valid RankProcessHisPostVo postRankProcessHisVo) {
        log.info("RankProcessHisController#add,请求参数信息为postRankProcessHisVo:{}", JsonUtils.toJsonString(postRankProcessHisVo));

        // 1、新增处理
        RankProcessHisAddDto addDto = RankProcessHisMapper.INSTANCE.postVo2Dto(postRankProcessHisVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新人机排位工序表-历史表
     *
     * @param putRankProcessHisVo 更新人机排位工序表-历史表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新人机排位工序表-历史表")
    public RestResult<String> update(@RequestBody @Valid RankProcessHisPutVo putRankProcessHisVo) {
        log.info("RankProcessHisController#update,请求参数信息为putRankProcessHisVo:{}", JsonUtils.toJsonString(putRankProcessHisVo));

        // 1、更新处理
        RankProcessHisModifyDto modifyDto = RankProcessHisMapper.INSTANCE.putVo2Dto(putRankProcessHisVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除人机排位工序表-历史表
     *
     * @param id 人机排位工序表-历史表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除人机排位工序表-历史表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("RankProcessHisController#delete,请求参数信息为id:{}", id);

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询人机排位工序表-历史表列表
     *
     * @param queryRankProcessHisVo 查询人机排位工序表-历史表vo
     * @return 人机排位工序表-历史表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询人机排位工序表-历史表列表")
    public RestResult<List<RankProcessHisGetVo>> queryPage(@RequestBody @Valid RankProcessHisQueryVo queryRankProcessHisVo) {
        log.info("RankProcessHisController#queryPage,请求参数信息为queryRankProcessHisVo:{}", JsonUtils.toJsonString(queryRankProcessHisVo));

        //1、信息转换处理
        RankProcessHisQueryDto queryRankProcessHisDto = RankProcessHisMapper.INSTANCE.queryVo2Dto(queryRankProcessHisVo);

        //2、查询处理
        PageInfo<RankProcessHisViewDto> pageInfo = biz.queryRankProcessHisPage(queryRankProcessHisDto);

        List<RankProcessHisGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = RankProcessHisMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询人机排位工序表-历史表列表（不分页）
     *
     * @param queryRankProcessHisVo 查询人机排位工序表-历史表vo
     * @return 人机排位工序表-历史表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询人机排位工序表-历史表列表")
    public RestResult<List<RankProcessHisGetVo>> queryList(@RequestBody @Valid RankProcessHisQueryVo queryRankProcessHisVo) {
        log.info("RankProcessHisController#queryList,请求参数信息为queryRankProcessHisVo:{}", JsonUtils.toJsonString(queryRankProcessHisVo));

        //1、信息转换处理
        RankProcessHisQueryDto queryRankProcessHisDto = RankProcessHisMapper.INSTANCE.queryVo2Dto(queryRankProcessHisVo);

        //2、查询处理
        List<RankProcessHis> viewDtoList = biz.queryList(queryRankProcessHisDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<RankProcessHisGetVo> getVoList = RankProcessHisMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询人机排位工序表-历史表详情
     *
     * @param id 人机排位工序表-历史表ID
     * @return 人机排位工序表-历史表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据人机排位工序表-历史表ID查询人机排位工序表-历史表详情")
    public RestResult<RankProcessHisGetVo> queryById(@PathVariable String id) {
        log.info("RankProcessHisController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        RankProcessHis viewRankProcessHisDto = biz.queryById(id);
        if (viewRankProcessHisDto == null) {
            return RestResult.success(null);
        }

        RankProcessHisGetVo getRankProcessHisVo = RankProcessHisMapper.INSTANCE.entity2Vo(viewRankProcessHisDto);
        return RestResult.success(getRankProcessHisVo);
    }

}
