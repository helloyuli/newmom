package com.cnatii.mom.hanger.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.hanger.biz.RankProcessFlowLogBiz;
import com.cnatii.mom.common.hanger.dto.add.RankProcessFlowLogAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankProcessFlowLogModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankProcessFlowLogQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessFlowLogViewDto;
import com.cnatii.mom.hanger.entity.RankProcessFlowLog;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.RankProcessFlowLogMapper;
import com.cnatii.mom.hanger.vo.input.RankProcessFlowLogPostVo;
import com.cnatii.mom.hanger.vo.input.RankProcessFlowLogPutVo;
import com.cnatii.mom.hanger.vo.output.RankProcessFlowLogGetVo;
import com.cnatii.mom.hanger.vo.query.RankProcessFlowLogQueryVo;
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
 * 款式工序流日志表 前端控制器
 * </p>
 *
 * @author sxm
 * @since 2024-01-06
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/rank-process-flow-log")
@Tag(name = "款式工序流日志表")
public class RankProcessFlowLogController {

    private final RankProcessFlowLogBiz biz;

    @Autowired(required = false)
    public RankProcessFlowLogController(RankProcessFlowLogBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成款式工序流日志表
     *
     * @param postRankProcessFlowLogVo 生成款式工序流日志表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增款式工序流日志表")
    public RestResult<String> add(@RequestBody @Valid RankProcessFlowLogPostVo postRankProcessFlowLogVo) {

        // 1、新增处理
        RankProcessFlowLogAddDto addDto = RankProcessFlowLogMapper.INSTANCE.postVo2Dto(postRankProcessFlowLogVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新款式工序流日志表
     *
     * @param putRankProcessFlowLogVo 更新款式工序流日志表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新款式工序流日志表")
    public RestResult<String> update(@RequestBody @Valid RankProcessFlowLogPutVo putRankProcessFlowLogVo) {

        // 1、更新处理
        RankProcessFlowLogModifyDto modifyDto = RankProcessFlowLogMapper.INSTANCE.putVo2Dto(putRankProcessFlowLogVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除款式工序流日志表
     *
     * @param id 款式工序流日志表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除款式工序流日志表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询款式工序流日志表列表
     *
     * @param queryRankProcessFlowLogVo 查询款式工序流日志表vo
     * @return 款式工序流日志表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询款式工序流日志表列表")
    public RestResult<List<RankProcessFlowLogGetVo>> queryPage(@RequestBody @Valid RankProcessFlowLogQueryVo queryRankProcessFlowLogVo) {

        //1、信息转换处理
        RankProcessFlowLogQueryDto queryRankProcessFlowLogDto = RankProcessFlowLogMapper.INSTANCE.queryVo2Dto(queryRankProcessFlowLogVo);

        //2、查询处理
        PageInfo<RankProcessFlowLogViewDto> pageInfo = biz.queryRankProcessFlowLogPage(queryRankProcessFlowLogDto);

        List<RankProcessFlowLogGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = RankProcessFlowLogMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询款式工序流日志表列表（不分页）
     *
     * @param queryRankProcessFlowLogVo 查询款式工序流日志表vo
     * @return 款式工序流日志表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询款式工序流日志表列表")
    public RestResult<List<RankProcessFlowLogGetVo>> queryList(@RequestBody @Valid RankProcessFlowLogQueryVo queryRankProcessFlowLogVo) {

        //1、信息转换处理
        RankProcessFlowLogQueryDto queryRankProcessFlowLogDto = RankProcessFlowLogMapper.INSTANCE.queryVo2Dto(queryRankProcessFlowLogVo);

        //2、查询处理
        List<RankProcessFlowLog> viewDtoList = biz.queryList(queryRankProcessFlowLogDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<RankProcessFlowLogGetVo> getVoList = RankProcessFlowLogMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询款式工序流日志表详情
     *
     * @param id 款式工序流日志表ID
     * @return 款式工序流日志表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据款式工序流日志表ID查询款式工序流日志表详情")
    public RestResult<RankProcessFlowLogGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        RankProcessFlowLog viewRankProcessFlowLogDto = biz.queryById(id);
        if (viewRankProcessFlowLogDto == null) {
            return RestResult.success(null);
        }

        RankProcessFlowLogGetVo getRankProcessFlowLogVo = RankProcessFlowLogMapper.INSTANCE.entity2Vo(viewRankProcessFlowLogDto);
        return RestResult.success(getRankProcessFlowLogVo);
    }

}
