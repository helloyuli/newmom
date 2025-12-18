package com.cnatii.mom.hanger.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.crop.dto.query.CropInstructFormQueryDto;
import com.cnatii.mom.common.hanger.dto.query.YieldDayQueryDto;
import com.cnatii.mom.common.hanger.dto.view.YieldDayLineSumViewDto;
import com.cnatii.mom.common.hanger.dto.view.YieldDayStationSumViewDto;
import com.cnatii.mom.common.hanger.dto.view.YieldDayViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.query.ReportGroupQueryDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.hanger.biz.YieldDayBiz;
import com.cnatii.mom.hanger.entity.YieldDay;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.YieldDayMapper;
import com.cnatii.mom.hanger.service.YieldDayService;
import com.cnatii.mom.hanger.vo.output.YieldDayGetVo;
import com.cnatii.mom.hanger.vo.output.YieldDayLineSumGetVo;
import com.cnatii.mom.hanger.vo.output.YieldDayStationSumGetVo;
import com.cnatii.mom.hanger.vo.query.YieldDayQueryVo;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 日产量汇总表 前端控制器
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/yield-day")
@Tag(name = "日产量汇总表")
public class YieldDayController {

    private final YieldDayBiz biz;

    private final YieldDayService service;

    @Autowired(required = false)
    public YieldDayController(YieldDayBiz biz, YieldDayService service) {
        this.biz = biz;
        this.service = service;
    }

    /**
     * @describe 产量汇总明细导出
     * @author sxm
     **/
    @PostMapping("exportYieldDay")
    @Operation(summary = "产量汇总明细导出")
    public void exportYieldDay(@RequestBody YieldDayQueryVo queryYieldDayVo, HttpServletResponse response) {
        log.info("CropInstructFormController#exportInstructForm,请求参数为queryYieldDayVo:{}", queryYieldDayVo);

        // 1.产线ID替换成人机产线ID
        if (StrUtil.isNotBlank(queryYieldDayVo.getLineId())){
            queryYieldDayVo.setRankLineId(queryYieldDayVo.getLineId());
            queryYieldDayVo.setLineId(null);
        }

        // 2.信息转换处理
        YieldDayQueryDto queryYieldDayDto = YieldDayMapper.INSTANCE.queryVo2Dto(queryYieldDayVo);

        // 3.导出日产量汇总
        service.exportYieldDay(queryYieldDayDto, response);
    }

    /**
     * 分页查询日产量汇总表列表
     *
     * @param queryYieldDayVo 查询日产量汇总表vo
     * @return 日产量汇总表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询日产量汇总表列表")
    public RestResult<List<YieldDayGetVo>> queryPage(@RequestBody @Valid YieldDayQueryVo queryYieldDayVo) {
        log.info("OutYieldDayController#queryPage,请求参数信息为queryYieldDayVo:{}", JsonUtils.toJsonString(queryYieldDayVo));

        // 1.产线ID替换成人机产线ID
        if (StrUtil.isNotBlank(queryYieldDayVo.getLineId())){
            queryYieldDayVo.setRankLineId(queryYieldDayVo.getLineId());
            queryYieldDayVo.setLineId(null);
        }

        // 2、信息转换处理
        YieldDayQueryDto queryYieldDayDto = YieldDayMapper.INSTANCE.queryVo2Dto(queryYieldDayVo);

        // 3、查询处理
        PageInfo<YieldDayViewDto> pageInfo = service.queryYieldDayPage(queryYieldDayDto);

        List<YieldDayGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = YieldDayMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);

        // 4.汇总当日产量数据
//        Integer totalNum = biz.queryList(queryYieldDayDto).stream().mapToInt(YieldDay::getDayNum).sum();
        Integer totalNum = biz.querySumDayNum(queryYieldDayDto);
        List<TotalVO> totalList = new ArrayList<>(1);
        totalList.add(TotalVO.builder()
                .title("报工总计")
                .number(String.valueOf(totalNum))
                .build());

        // 5.返回查询数据
        return RestResult.success(getVoList, page, totalList);
    }

    /**
     * 手机端分页查询日产量汇总表列表
     *
     * @param queryYieldDayVo 查询日产量汇总表vo
     * @return 日产量汇总表列表
     */
    @PostMapping("/mobile/page")
    @Operation(summary = "手机端根据条件分页查询日产量汇总表列表")
    public RestResult<List<YieldDayLineSumGetVo>> queryPageByMobile(@RequestBody @Valid YieldDayQueryVo queryYieldDayVo) {
        // 1.产线ID替换成人机产线ID
        if (StrUtil.isNotBlank(queryYieldDayVo.getLineId())){
            queryYieldDayVo.setRankLineId(queryYieldDayVo.getLineId());
            queryYieldDayVo.setLineId(null);
        }

        // 2、信息转换处理
        YieldDayQueryDto queryYieldDayDto = YieldDayMapper.INSTANCE.queryVo2Dto(queryYieldDayVo);

        //获取当前登录用户信息
        queryYieldDayDto.setUserId(LoginHelper.getUserId());

        // 3、查询处理
        PageInfo<YieldDayLineSumViewDto> pageInfo = service.queryYieldDayLinePage(queryYieldDayDto);

        List<YieldDayLineSumGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = YieldDayMapper.INSTANCE.viewLineDtoList2Vo(pageInfo.getList());
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);

        // 4.查询不分页数据 获取总数量
        List<YieldDayLineSumViewDto> yieldDayList = service.queryYieldDayLineList(queryYieldDayDto);
        List<TotalVO> totalList = new ArrayList<>(1);
        if (yieldDayList != null) {
            List<YieldDayLineSumGetVo> getsumlist = YieldDayMapper.INSTANCE.viewLineDtoList2Vo(yieldDayList);
            // 5.汇总当日产量数据
            Integer totalNum = getsumlist.stream().mapToInt(YieldDayLineSumGetVo::getDayNum).sum();
            totalList.add(TotalVO.builder().title("总计").number(String.valueOf(totalNum)).build());
        }

        // 6.返回查询数据
        return RestResult.success(getVoList, page, totalList);
    }


    /**
     * 手机端分页查询站位明细日产量汇总表列表
     *
     * @param queryYieldDayVo 查询日产量汇总表vo
     * @return 站位明细日产量汇总表列表
     */
    @PostMapping("/mobile/details")
    @Operation(summary = "手机端分页查询当前线内站位日产量汇总表列表")
    public RestResult<List<YieldDayStationSumGetVo>> queryPageByStation(@RequestBody @Valid YieldDayQueryVo queryYieldDayVo) {
        // 1.产线ID替换成人机产线ID
        if (StrUtil.isNotBlank(queryYieldDayVo.getLineId())){
            queryYieldDayVo.setRankLineId(queryYieldDayVo.getLineId());
            queryYieldDayVo.setLineId(null);
        }

        // 2、信息转换处理
        YieldDayQueryDto queryYieldDayDto = YieldDayMapper.INSTANCE.queryVo2Dto(queryYieldDayVo);

        //获取当前登录用户信息
        queryYieldDayDto.setUserId(LoginHelper.getUserId());

        // 3、查询处理
        PageInfo<YieldDayStationSumViewDto> pageInfo = service.queryYieldDayStationPage(queryYieldDayDto);

        List<YieldDayStationSumGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = YieldDayMapper.INSTANCE.viewStationDtoList2Vo(pageInfo.getList());
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);

        // 4.查询不分页数据 获取总数量
        List<YieldDayStationSumViewDto> yieldDayList = service.queryYieldDayStationList(queryYieldDayDto);
        List<TotalVO> totalList = new ArrayList<>(1);
        if (yieldDayList != null) {
            List<YieldDayStationSumGetVo> getsumlist = YieldDayMapper.INSTANCE.viewStationDtoList2Vo(yieldDayList);
            //5.汇总当日产量数据
            Integer totalNum = getsumlist.stream().mapToInt(YieldDayStationSumGetVo::getDayNum).sum();
            totalList.add(TotalVO.builder().title("总计").number(String.valueOf(totalNum)).build());
        }

        // 6.返回查询数据
        return RestResult.success(getVoList, page, totalList);
    }


    /**
     * 查询日产量汇总表详情
     *
     * @param id 日产量汇总表ID
     * @return 日产量汇总表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据日产量汇总表ID查询日产量汇总表详情")
    public RestResult<YieldDayGetVo> queryById(@PathVariable String id) {
        log.info("OutYieldDayController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        YieldDay viewYieldDayDto = biz.queryById(id);
        if (viewYieldDayDto == null) {
            return RestResult.success(null);
        }

        YieldDayGetVo getYieldDayVo = YieldDayMapper.INSTANCE.entity2Vo(viewYieldDayDto);
        return RestResult.success(getYieldDayVo);
    }


    @PostMapping("/queryModelTransferEfficiency")
    @Operation(summary = "查询转款效率报表")
    public RestResult<Object> queryModelTransferEfficiency(@RequestBody @Valid YieldDayQueryVo queryYieldDayVo) {
        // 1、信息转换处理
        YieldDayQueryDto queryYieldDayDto = YieldDayMapper.INSTANCE.queryVo2Dto(queryYieldDayVo);
        ArrayNode result = service.queryModelTransferEfficiency(queryYieldDayDto);
        return RestResult.success(result);
    }


    @PostMapping("/exportModelTransferEfficiency")
    @Operation(summary = "转款效率报表导出")
    public void exportModelTransferEfficiency(@RequestBody @Valid YieldDayQueryVo queryYieldDayVo, HttpServletResponse response) {
        YieldDayQueryDto queryYieldDayDto = YieldDayMapper.INSTANCE.queryVo2Dto(queryYieldDayVo);
        service.exportModelTransferEfficiency(queryYieldDayDto,response);
    }

    /**
     * 根据条件查询日产量工序列表
     *
     * @param queryYieldDayVo 根据条件查询日产量工序列表
     * @return 工序列表
     */
    @PostMapping("/queryProcessLibList")
    @Operation(summary = "根据条件查询工序列表")
    public RestResult<List<YieldDayGetVo>> queryList(@RequestBody @Valid YieldDayQueryVo queryYieldDayVo) {
        // 1、信息转换处理
        YieldDayQueryDto queryYieldDayDto = YieldDayMapper.INSTANCE.queryVo2Dto(queryYieldDayVo);

        queryYieldDayDto.setIsDateSearch(false);
        queryYieldDayDto.setStartDayDate(queryYieldDayVo.getDayDate());
        List<YieldDay> yieldDays = service.queryList(queryYieldDayDto);

        List<YieldDayGetVo> getVoList = new ArrayList<>();
        if (CollUtil.isNotEmpty(yieldDays)){
            // 根据工序名称，工序编号去重
            List<String> processLibNames = yieldDays.stream().map(s -> s.getProcessLibName()+"&"+s.getProcessLibCode()).distinct().toList();
            for (String processLibName : processLibNames) {
                String[] split = processLibName.split("&");
                if (split.length == 2){
                    getVoList.add(YieldDayGetVo.builder().processLibName(split[0]).processLibCode(split[1]).build());
                }
            }
        }

        return RestResult.success(getVoList);
    }


    /**
     * 车缝-吊挂平衡率报表
     * @param queryYieldDayVo
     * @return
     */
    @PostMapping("/queryYieldBalanceRating")
    @Operation(summary = "车缝-吊挂产量平衡率报表")
    public RestResult<List<JSONObject>> queryYieldBalanceRating(@RequestBody @Valid YieldDayQueryVo queryYieldDayVo) {

        return RestResult.success(service.queryYieldBalanceRating(queryYieldDayVo));
    }

    /**
     * 车缝-吊挂产量平衡率报表详情
     * @param queryYieldDayVo
     * @return
     */
    @PostMapping("/queryYieldBalanceRatingDetail")
    @Operation(summary = "车缝-吊挂产量平衡率报表详情")
    public RestResult<List<JSONObject>> queryYieldBalanceRatingDetail(@RequestBody @Valid YieldDayQueryVo queryYieldDayVo) {

        return RestResult.success(service.queryYieldBalanceRatingDetail(queryYieldDayVo));
    }

    @PostMapping({"/yieldBalanceRatingDetailExport"})
    @Operation(summary = "PC-吊挂产量平衡率报表详情-导出")
    public void yieldBalanceRatingDetailExport(@RequestBody @Valid YieldDayQueryVo queryYieldDayVo, HttpServletResponse response) {
        service.yieldBalanceRatingDetailExport(queryYieldDayVo, response);
    }
}
