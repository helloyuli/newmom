package com.cnatii.mom.hanger.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.hanger.biz.RankLogBiz;
import com.cnatii.mom.common.hanger.dto.add.RankLogAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankLogModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankLogQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankLogViewDto;
import com.cnatii.mom.hanger.entity.RankLog;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.RankLogMapper;
import com.cnatii.mom.hanger.service.RankLogService;
import com.cnatii.mom.hanger.vo.input.RankLogPostVo;
import com.cnatii.mom.hanger.vo.input.RankLogPutVo;
import com.cnatii.mom.hanger.vo.output.RankLogGetVo;
import com.cnatii.mom.hanger.vo.query.RankLogQueryVo;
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
 * 人机排位日志表 前端控制器
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/rankLog")
@Tag(name = "人机排位日志表")
public class RankLogController {

    private final RankLogBiz biz;

    private final RankLogService service;

    @Autowired(required = false)
    public RankLogController(RankLogBiz biz, RankLogService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成人机排位日志表
     *
     * @param postRankLogVo 生成人机排位日志表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增人机排位日志表")
    public RestResult<String> add(@RequestBody @Valid RankLogPostVo postRankLogVo) {
        log.info("RankLogController#add,请求参数信息为postRankLogVo:{}", JsonUtils.toJsonString(postRankLogVo));

        // 1、新增处理
        RankLogAddDto addDto = RankLogMapper.INSTANCE.postVo2Dto(postRankLogVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新人机排位日志表
     *
     * @param putRankLogVo 更新人机排位日志表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新人机排位日志表")
    public RestResult<String> update(@RequestBody @Valid RankLogPutVo putRankLogVo) {
        log.info("RankLogController#update,请求参数信息为putRankLogVo:{}", JsonUtils.toJsonString(putRankLogVo));

        // 1、更新处理
        RankLogModifyDto modifyDto = RankLogMapper.INSTANCE.putVo2Dto(putRankLogVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除人机排位日志表
     *
     * @param id 人机排位日志表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除人机排位日志表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("RankLogController#delete,请求参数信息为id:{}", id);

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询人机排位日志表列表
     *
     * @param queryRankLogVo 查询人机排位日志表vo
     * @return 人机排位日志表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询人机排位日志表列表")
    public RestResult<List<RankLogGetVo>> queryPage(@RequestBody @Valid RankLogQueryVo queryRankLogVo) {
        log.info("RankLogController#queryPage,请求参数信息为queryRankLogVo:{}", JsonUtils.toJsonString(queryRankLogVo));

        //1、信息转换处理
        RankLogQueryDto queryRankLogDto = RankLogMapper.INSTANCE.queryVo2Dto(queryRankLogVo);

        // 切换人机日志查询ID(前端ID赋值的是人机ID不是日志ID)
        queryRankLogDto.setRankId(queryRankLogDto.getId());
        queryRankLogDto.setId(null);

        //2、查询处理
        PageInfo<RankLogViewDto> pageInfo = biz.queryRankLogPage(queryRankLogDto);

        List<RankLogGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = RankLogMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询人机排位日志表列表（不分页）
     *
     * @param queryRankLogVo 查询人机排位日志表vo
     * @return 人机排位日志表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询人机排位日志表列表")
    public RestResult<List<RankLogGetVo>> queryList(@RequestBody @Valid RankLogQueryVo queryRankLogVo) {
        log.info("RankLogController#queryList,请求参数信息为queryRankLogVo:{}", JsonUtils.toJsonString(queryRankLogVo));

        //1、信息转换处理
        RankLogQueryDto queryRankLogDto = RankLogMapper.INSTANCE.queryVo2Dto(queryRankLogVo);

        //2、查询处理
        List<RankLogViewDto> viewDtoList = service.queryList(queryRankLogDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<RankLogGetVo> getVoList = RankLogMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询人机排位日志表详情
     *
     * @param id 人机排位日志表ID
     * @return 人机排位日志表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据人机排位日志表ID查询人机排位日志表详情")
    public RestResult<RankLogGetVo> queryById(@PathVariable String id) {
        log.info("RankLogController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        RankLog viewRankLogDto = biz.queryById(id);
        if (viewRankLogDto == null) {
            return RestResult.success(null);
        }

        RankLogGetVo getRankLogVo = RankLogMapper.INSTANCE.entity2Vo(viewRankLogDto);
        return RestResult.success(getRankLogVo);
    }

}
