package com.cnatii.mom.hanger.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.query.CarrierLogQueryDto;
import com.cnatii.mom.common.hanger.dto.view.CarrierLogViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.hanger.biz.CarrierLogBiz;
import com.cnatii.mom.hanger.biz.StationBiz;
import com.cnatii.mom.hanger.entity.CarrierLog;
import com.cnatii.mom.hanger.entity.Station;
import com.cnatii.mom.hanger.mapper.CarrierLogMapper;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.service.CarrierLogService;
import com.cnatii.mom.hanger.vo.output.CarrierLogGetVo;
import com.cnatii.mom.hanger.vo.query.CarrierLogQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 吊挂衣架流水表信息 前端控制器
 * </p>
 *
 * @author liyang
 * @since 2023-11-29
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/carrier-log")
@Tag(name = "吊挂衣架流水表信息")
public class CarrierLogController {
    @Resource
    private CarrierLogBiz biz;

    @Resource
    private CarrierLogService service;

    @Resource
    private StationBiz stationBiz;

    /**
     * 分页查询吊挂衣架流水表信息列表
     *
     * @param queryCarrierLogVo 查询吊挂衣架流水表信息vo
     * @return 吊挂衣架流水表信息列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询吊挂衣架流水表信息列表")
    public RestResult<List<CarrierLogGetVo>> queryPage(@RequestBody @Valid CarrierLogQueryVo queryCarrierLogVo) {
        log.info("CarrierLogController#queryPage,请求参数信息为queryCarrierLogVo:{}", JsonUtils.toJsonString(queryCarrierLogVo));

        //1、信息转换处理
        CarrierLogQueryDto queryCarrierLogDto = CarrierLogMapper.INSTANCE.queryVo2Dto(queryCarrierLogVo);

        //2、查询处理
        PageInfo<CarrierLogViewDto> pageInfo = service.queryCarrierLogPage(queryCarrierLogDto);

        List<CarrierLogGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = CarrierLogMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        if (CollUtil.isEmpty(getVoList)){
            Page page = PageMapper.INSTANCE.mapping(pageInfo);
            return RestResult.success(getVoList, page);
        }

        // 3.重组前端返回参数
        for (CarrierLogGetVo logGetVo : getVoList){
            if (StrUtil.isNotBlank(logGetVo.getPrevStationId())){
                Station prevStation = stationBiz.queryById(logGetVo.getPrevStationId());
                logGetVo.setPrevStationCode(prevStation.getStationCode());
            }
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 查询吊挂衣架流水表信息详情
     *
     * @param id 吊挂衣架流水表信息ID
     * @return 吊挂衣架流水表信息信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据吊挂衣架流水表信息ID查询吊挂衣架流水表信息详情")
    public RestResult<CarrierLogGetVo> queryById(@PathVariable String id) {
        log.info("CarrierLogController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        CarrierLog viewCarrierLogDto = biz.queryById(id);
        if (viewCarrierLogDto == null) {
            return RestResult.success(null);
        }

        CarrierLogGetVo getCarrierLogVo = CarrierLogMapper.INSTANCE.entity2Vo(viewCarrierLogDto);
        return RestResult.success(getCarrierLogVo);
    }
}
