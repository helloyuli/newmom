package com.cnatii.mom.hanger.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.exception.InaException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.enums.hanger.CarrierStatus;
import com.cnatii.mom.common.enums.hanger.RedisConstant;
import com.cnatii.mom.common.hanger.dto.add.HangerCarrierAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerCarrierModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HangerCarrierQueryDto;
import com.cnatii.mom.common.hanger.dto.query.RefreshCycleQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerCarrierViewDto;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.hanger.biz.CarrierBiz;
import com.cnatii.mom.hanger.biz.SingleFlowBiz;
import com.cnatii.mom.hanger.entity.Carrier;
import com.cnatii.mom.hanger.entity.RefreshCycle;
import com.cnatii.mom.hanger.entity.SingleFlow;
import com.cnatii.mom.hanger.mapper.CarrierMapper;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.service.CarrierService;
import com.cnatii.mom.hanger.service.RefreshCycleService;
import com.cnatii.mom.hanger.vo.input.CarrierPostVo;
import com.cnatii.mom.hanger.vo.input.CarrierPutVo;
import com.cnatii.mom.hanger.vo.output.CarrierGetVo;
import com.cnatii.mom.hanger.vo.query.CarrierQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * <p>
 * 吊挂衣架信息 前端控制器
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-09
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/carrier")
@Tag(name = "吊挂衣架信息")
public class CarrierController {

    private final CarrierBiz biz;
    private final CarrierService service;
    private final RefreshCycleService refreshCycleService;
    private final SingleFlowBiz singleFlowBiz;

    @Autowired(required = false)
    public CarrierController(CarrierBiz biz, CarrierService service, RefreshCycleService refreshCycleService,
                             SingleFlowBiz singleFlowBiz) {
        this.biz = biz;
        this.service = service;
        this.refreshCycleService = refreshCycleService;
        this.singleFlowBiz = singleFlowBiz;
    }


    /**
     * 生成吊挂衣架信息
     *
     * @param postCarrierVo 生成吊挂衣架信息vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增吊挂衣架信息")
    public RestResult<String> add(@RequestBody @Valid CarrierPostVo postCarrierVo) {
        HangerCarrierAddDto addDto = CarrierMapper.INSTANCE.postVo2Dto(postCarrierVo);
        return CommonStringUtils.isNotEmpty(service.add(addDto)) ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    /**
     * 查询吊挂衣架信息
     *
     * @param id 吊挂衣架表信息ID
     * @return 吊挂衣架表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据吊挂衣架表信息ID查询吊挂衣架表信息")
    public RestResult<CarrierGetVo> queryById(@PathVariable String id) {
        CarrierGetVo carrierGetVo = service.queryById(id);
        if (carrierGetVo == null) {
            return RestResult.success(null);
        }

        return RestResult.success(carrierGetVo);
    }

    /**
     * 分页查询吊挂衣架信息列表
     *
     * @param queryCarrierVo 查询吊挂衣架信息vo
     * @return 吊挂衣架信息列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询吊挂衣架信息列表")
    public RestResult<List<CarrierGetVo>> queryPage(@RequestBody @Valid CarrierQueryVo queryCarrierVo) {
        //1、信息转换处理
        HangerCarrierQueryDto queryCarrierDto = CarrierMapper.INSTANCE.queryVo2Dto(queryCarrierVo);

        //2、查询处理
        PageInfo<HangerCarrierViewDto> pageInfo = service.queryPage(queryCarrierDto);

        List<CarrierGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = CarrierMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        if (CollUtil.isEmpty(getVoList)) {
            Page page = PageMapper.INSTANCE.mapping(pageInfo);
            return RestResult.success(getVoList, page);
        }

        //3.转换前端展示内容锁定状态
        for (CarrierGetVo carrierGetVo : getVoList) {
            if (carrierGetVo.getLockStatus()) {
                carrierGetVo.setLockStatusName("已锁");
                carrierGetVo.setBtnsStatus(4);
            } else {
                carrierGetVo.setLockStatusName("未锁");
                carrierGetVo.setBtnsStatus(3);
            }

            // 赋值尺码
            SingleFlow singleFlow = singleFlowBiz.queryById(carrierGetVo.getSingleFlowId());
            if (singleFlow != null) {
                carrierGetVo.setMeasures(singleFlow.getMeasures());
            }
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 分页查询指定打站吊挂衣架信息列表
     *
     * @param queryVo 查询吊挂衣架信息vo
     * @return 吊挂衣架信息列表
     */
    @PostMapping("/assignGoalPage")
    @Operation(summary = "分页查询指定打站吊挂衣架信息列表")
    public RestResult<List<CarrierGetVo>> assignGoalPage(@RequestBody @Valid CarrierQueryVo queryVo) {
        //1、信息转换处理
        HangerCarrierQueryDto queryDto = CarrierMapper.INSTANCE.queryVo2Dto(queryVo);

        //2、查询处理(如果当前站位ID为空则不显示衣架列表)
        PageInfo<HangerCarrierViewDto> pageInfo = new PageInfo<>();

        if (Optional.ofNullable(queryDto).isPresent() && StrUtil.isNotBlank(queryDto.getCurrentStationId())) {
            pageInfo = service.queryPage(queryDto);
        }

        List<CarrierGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = CarrierMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);

        // 3.判断指定打站是否可选(在途和站位的可以选中)
        if (CollUtil.isEmpty(getVoList)) {
            return RestResult.success(getVoList, page);
        }

        for (CarrierGetVo carrierGetVo : getVoList) {
            if (Objects.equals(carrierGetVo.getStatus(), CarrierStatus.CITY.getCode())) {
                carrierGetVo.setIsRowUnSelected(Boolean.FALSE);
            } else {
                carrierGetVo.setIsRowUnSelected(Boolean.TRUE);
            }
        }

        return RestResult.success(getVoList, page);
    }

    /**
     * 分页查询站位在途在轨衣架信息
     *
     * @param queryCarrierVo 查询吊挂衣架信息vo
     * @return 吊挂衣架信息列表
     */
    @PostMapping("/routeInorbitPage")
    @Operation(summary = "根据条件分页查询站位在途在轨衣架信息")
    public RestResult<List<CarrierGetVo>> queryRouteInorbitPage(@RequestBody @Valid CarrierQueryVo queryCarrierVo) {
        if (CommonStringUtils.isEmpty(queryCarrierVo.getCurrentStationId())) {
            return RestResult.fail("请选择站位查询");
        }
        //1、信息转换处理
        HangerCarrierQueryDto queryCarrierDto = CarrierMapper.INSTANCE.queryVo2Dto(queryCarrierVo);
        //2、校验租户
        //3、查询处理
        PageInfo<HangerCarrierViewDto> pageInfo = service.queryRouteInorbitCarrierPage(queryCarrierDto);

        List<CarrierGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = CarrierMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }
        LocalDateTime targetUpdateTime = this.getUpdateTime();
        for (CarrierGetVo getVo : getVoList) {
            LocalDateTime updatetime = getVo.getUpdateTime();
            if (updatetime.isBefore(targetUpdateTime)) {
                getVo.setBtnsStatus(0);
                getVo.setDelStatus("禁用");
            } else {
                getVo.setBtnsStatus(1);
                getVo.setDelStatus("启用");
            }
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 禁用衣架
     *
     * @param id 吊挂衣架表信息ID
     * @return 吊挂衣架表信息
     */
    @GetMapping("/forbidCarrierById/{id}")
    @Operation(summary = "禁用衣架")
    public RestResult<String> forbidCarrierById(@PathVariable String id) {
        LocalDateTime targetUpdateTime = this.getUpdateTime();
        Carrier carrier = biz.queryById(id);
        LocalDateTime dateTime = carrier.getUpdateTime();

        HangerCarrierModifyDto dto = new HangerCarrierModifyDto();
        dto.setId(id);
        if (dateTime.isBefore(targetUpdateTime)) {
            dto.setUpdateTime(LocalDateTime.now());
        } else {
            dto.setUpdateTime(targetUpdateTime.minusDays(3));
        }
        biz.updateTime(dto);
        //boolean deleteFlg=biz.updateById(carrier);
        return RestResult.success("操作成功");
    }

    /**
     * 获取衣架周期更新时间
     *
     * @return
     */
    private LocalDateTime getUpdateTime() {
        Integer days = RedisUtils.getCacheObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.REFRESH_CYCLE_DAY);
        if (Objects.isNull(days)) {
            RefreshCycleQueryDto queryDto = RefreshCycleQueryDto.builder().build();
            RefreshCycle cycle = refreshCycleService.queryByModel(queryDto);
            if (Objects.isNull(cycle)) {
                throw new InaException("没有配置周期信息, 请联系管理员");
            }
            days = cycle.getCycleDays();
            RedisUtils.setCacheObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.REFRESH_CYCLE_DAY, days, Duration.ofHours(4));
        }
        //当前时间往前天数
        LocalDateTime dateTime = LocalDateTime.now().minusDays(days);
        return dateTime;
    }

    /**
     * 解锁吊挂衣架信息
     *
     * @param carrierPutVo 吊挂衣架信息vo
     * @return 变更结果
     */
    @PutMapping("/unlock")
    @Operation(summary = "解锁吊挂衣架信息")
    public RestResult<String> unlock(@RequestBody @Valid CarrierPutVo carrierPutVo) {
        HangerCarrierModifyDto modifyDto = CarrierMapper.INSTANCE.putVo2Dto(carrierPutVo);

        Boolean flag = service.unlockCarrier(modifyDto);

        return flag ? RestResult.success("解锁成功") : RestResult.fail("解锁失败");
    }
}
