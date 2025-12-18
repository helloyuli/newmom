package com.cnatii.mom.hanger.controller.pubApp;

import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.hanger.dto.query.YieldDayQueryDto;
import com.cnatii.mom.common.hanger.dto.view.YieldDayLineSumViewDto;
import com.cnatii.mom.common.hanger.dto.view.YieldDayStationSumViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.YieldDayMapper;
import com.cnatii.mom.hanger.service.YieldDayService;
import com.cnatii.mom.hanger.vo.output.YieldDayLineSumGetVo;
import com.cnatii.mom.hanger.vo.output.YieldDayStationSumGetVo;
import com.cnatii.mom.hanger.vo.query.YieldDayQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/yield-day")
@Tag(name = "APP-日产量汇总表")
public class OutYieldDayController {

    private final YieldDayService service;

    @Autowired(required = false)
    public OutYieldDayController(YieldDayService service) {
        this.service = service;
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
        if (StrUtil.isNotBlank(queryYieldDayVo.getLineId())) {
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
        if (StrUtil.isNotBlank(queryYieldDayVo.getLineId())) {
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


}
