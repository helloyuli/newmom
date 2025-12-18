package com.cnatii.mom.hanger.controller;

import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.hanger.dto.add.RankStationAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankStationModifyDto;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.query.RankStationQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankStationViewDto;
import com.cnatii.mom.hanger.biz.RankStationBiz;
import com.cnatii.mom.hanger.entity.RankStation;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.RankStationMapper;
import com.cnatii.mom.hanger.mapper.StationMapper;
import com.cnatii.mom.hanger.service.RankStationService;
import com.cnatii.mom.hanger.vo.input.RankStationAddProcessVo;
import com.cnatii.mom.hanger.vo.input.RankStationPostVo;
import com.cnatii.mom.hanger.vo.input.RankStationPutVo;
import com.cnatii.mom.hanger.vo.output.RankStationByProcessFlowGetVo;
import com.cnatii.mom.hanger.vo.output.RankStationGetVo;
import com.cnatii.mom.hanger.vo.output.StationGetVo;
import com.cnatii.mom.hanger.vo.query.RankStationQueryVo;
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
 * 人机排位站位表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/rankStation")
@Tag(name = "人机排位站位表")
public class RankStationController {

    private final RankStationService service;

    @Autowired(required = false)
    public RankStationController(RankStationService service) {
        this.service = service;
    }


    /**
     * 查询人机排位站位表列表（不分页）
     *
     * @param queryRankStationVo 查询人机排位站位表vo
     * @return 人机排位站位表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询人机排位站位表列表")
    public RestResult<List<RankStationGetVo>> queryList(@RequestBody @Valid RankStationQueryVo queryRankStationVo) {
        log.info("RankStationController#queryList,请求参数信息为queryRankStationVo:{}", JsonUtils.toJsonString(queryRankStationVo));

        //1、信息转换处理
        RankStationQueryDto queryRankStationDto = RankStationMapper.INSTANCE.queryVo2Dto(queryRankStationVo);

        //2、查询处理
        List<RankStationViewDto> viewDtoList = service.queryList(queryRankStationDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<RankStationGetVo> getVoList = RankStationMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }

    /**
     * 分页查询人机排位站位列表
     *
     * @param queryVo 查询vo
     * @return {@link RestResult}<{@link PageInfo}<{@link RankStationGetVo}>>
     */
    @PostMapping("/page")
    @Operation(summary = "分页查询人机排位站位表列表")
    public RestResult<List<RankStationGetVo>> queryPage(@RequestBody @Valid RankStationQueryVo queryVo) {
        log.info("RankStationController#queryList,queryPage:{}", JsonUtils.toJsonString(queryVo));

        //1、信息转换处理
        RankStationQueryDto queryRankStationDto = RankStationMapper.INSTANCE.queryVo2Dto(queryVo);

        PageInfo<RankStationViewDto> pageInfo = service.queryPage(queryRankStationDto);

        List<RankStationGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = RankStationMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);

    }


    /**
     * 人机排位站位新增工序
     *
     * @param requestVo 请求vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/addProcess")
    @Operation(summary = "人机排位站位新增工序")
    @RepeatSubmit(interval = 5000)
    public RestResult<String> addProcess(@RequestBody @Valid RankStationAddProcessVo requestVo) {
        log.info("RankStationController#addProcess,请求参数信息为requestVo:{}", JsonUtils.toJsonString(requestVo));

        RankStationModifyDto rankStationModifyDto = RankStationMapper.INSTANCE.addProcessVo2Dto(requestVo);

        Boolean addFlag = service.addProcess(rankStationModifyDto);

        return addFlag ? RestResult.success("添加成功") : RestResult.fail("添加失败");

    }

    /**
     * 修改站位信息
     *
     * @param requestVo 请求vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/modifyStation")
    @Operation(summary = "修改站位信息")
    public RestResult<String> modifyStation(@RequestBody @Valid RankStationPutVo requestVo) {
        log.info("RankStationController#modifyStation,请求参数信息为requestVo:{}", JsonUtils.toJsonString(requestVo));

        RankStationModifyDto modifyDto = RankStationMapper.INSTANCE.putVo2Dto(requestVo);

        Boolean modifyFlag = service.modifyStation(modifyDto);

        return modifyFlag ? RestResult.success("修改成功") : RestResult.fail("修改失败");
    }


    /**
     * 拷贝站位
     *
     * @param requestVo 请求vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/copyStation")
    @Operation(summary = "拷贝站位")
    public RestResult<String> copyStation(@RequestBody @Valid RankStationPutVo requestVo) {
        log.info("RankStationController#copyStation,请求参数信息为requestVo:{}", JsonUtils.toJsonString(requestVo));

        RankStationModifyDto rankStationModifyDto = RankStationMapper.INSTANCE.putVo2Dto(requestVo);

        Boolean copyFlag = service.copyStation(rankStationModifyDto);

        return copyFlag ? RestResult.success("拷贝成功") : RestResult.fail("拷贝失败");

    }

    /**
     * 修改站位状态
     *
     * @param requestVo 请求vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/modifyStationStatus")
    @Operation(summary = "修改站位状态")
    public RestResult<String> modifyStationStatus(@RequestBody @Valid RankStationPutVo requestVo) {
        log.info("RankStationController#modifyStationStatus,请求参数信息为requestVo:{}", JsonUtils.toJsonString(requestVo));

        RankStationModifyDto modifyDto = RankStationMapper.INSTANCE.putVo2Dto(requestVo);

        Boolean modifyFlag = service.modifyStationStatus(modifyDto);

        return modifyFlag ? RestResult.success("修改成功") : RestResult.fail("修改失败");
    }

    /**
     * 检查站位停用前，站位下的工序是否是唯一工序
     *
     * @param queryVo 查询vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/checkStationStatus")
    @Operation(summary = "检查站位停用前，站位下的工序是否是唯一工序")
    public RestResult<String> checkStationStatus(@RequestBody RankStationQueryVo queryVo) {
        log.info("RankStationController#checkStationStatus,请求参数信息为requestVo:{}", JsonUtils.toJsonString(queryVo));

        RankStationQueryDto rankStationQueryDto = RankStationMapper.INSTANCE.queryVo2Dto(queryVo);

        String returnMsg = service.checkStationStatus(rankStationQueryDto);

        return StrUtil.isNotBlank(returnMsg) ? RestResult.success(returnMsg) : RestResult.fail("");
    }


    /**
     * 添加跨线站位
     *
     * @param requestVo 请求vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/addSpanStation")
    @Operation(summary = "添加跨线站位")
    @RepeatSubmit(interval = 5000)
    public RestResult<String> addSpanStation(@RequestBody @Valid RankStationPostVo requestVo) {
        log.info("RankStationController#addSpanStation,请求参数信息为requestVo:{}", JsonUtils.toJsonString(requestVo));

        RankStationAddDto addDto = RankStationMapper.INSTANCE.postVo2Dto(requestVo);

        Boolean addFlag = service.addSpanStation(addDto);

        return addFlag ? RestResult.success("添加成功") : RestResult.fail("添加失败");

    }


    /**
     * @describe 人机排位站位视图
     * @author sxm
     * @date 2024/1/29 16:01
     **/
    @PostMapping("/rankStationView")
    @Operation(summary = "人机排位站位视图")
    public RestResult<List<RankStationByProcessFlowGetVo>> rankStationView(@RequestBody RankStationPostVo requestVo) {
        //2、查询处理
        List<RankStationByProcessFlowGetVo> viewDtoList = service.rankStationView(requestVo.getRankId());

        return RestResult.success(viewDtoList);
    }

    /**
     * 修复人机排位站位下关联字段的历史数据
     *
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/fixData")
    @Operation(summary ="修复人机排位站位下关联字段的历史数据")
    public RestResult<String> fixData(@RequestBody RankStationQueryVo queryVo){

        RankStationQueryDto rankStationQueryDto = RankStationMapper.INSTANCE.queryVo2Dto(queryVo);

        Boolean fixFlag = service.fixData(rankStationQueryDto);
        return fixFlag ? RestResult.success("修复成功") : RestResult.fail("修复失败");
    }
}
