package com.cnatii.mom.hanger.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.account.dto.query.AccountMenuQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountMenuViewDto;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.add.DeviceSubscribeAddDto;
import com.cnatii.mom.common.hanger.dto.modify.DeviceSubscribeModifyDto;
import com.cnatii.mom.common.hanger.dto.query.DeviceSubscribeQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DeviceSubscribeViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.hanger.api.MesApi;
import com.cnatii.mom.hanger.biz.DeviceSubscribeBiz;
import com.cnatii.mom.hanger.biz.LineBiz;
import com.cnatii.mom.hanger.biz.StationBiz;
import com.cnatii.mom.hanger.entity.DeviceSubscribe;
import com.cnatii.mom.hanger.entity.Line;
import com.cnatii.mom.hanger.entity.Station;
import com.cnatii.mom.hanger.mapper.DeviceSubscribeMapper;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.service.DeviceSubscribeService;
import com.cnatii.mom.hanger.vo.input.DeviceSubscribePostVo;
import com.cnatii.mom.hanger.vo.input.DeviceSubscribePutVo;
import com.cnatii.mom.hanger.vo.output.DeviceSubscribeGetVo;
import com.cnatii.mom.hanger.vo.query.DeviceSubscribeQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * <p>
 * 设备订阅表 前端控制器
 * </p>
 *
 * @author csy
 * @since 2023-12-07
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/device-subscribe")
@Tag(name = "设备订阅表")
public class DeviceSubscribeController {

    private final DeviceSubscribeBiz biz;

    private final DeviceSubscribeService service;

    private final LineBiz lineBiz;

    private final StationBiz stationBiz;

    private MesApi mesApi;

    @Autowired(required = false)
    public DeviceSubscribeController(DeviceSubscribeBiz biz, DeviceSubscribeService service, LineBiz lineBiz,
                                     StationBiz stationBiz, MesApi mesApi) {
        this.biz = biz;
        this.service = service;
        this.lineBiz = lineBiz;
        this.stationBiz = stationBiz;
        this.mesApi = mesApi;
    }


    /**
     * 生成设备订阅表
     *
     * @param postVo 生成设备订阅表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增设备订阅表")
    public RestResult<String> add(@RequestBody @Valid DeviceSubscribePostVo postVo) {
        log.info("DeviceSubscribeController#add,请求参数信息为postDeviceSubscribeVo:{}", JsonUtils.toJsonString(postVo));

        // 1、新增处理
        DeviceSubscribeAddDto addDto = DeviceSubscribeMapper.INSTANCE.postVo2Dto(postVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    /**
     * 更新设备订阅表
     *
     * @param putDeviceSubscribeVo 更新设备订阅表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新设备订阅表")
    public RestResult<String> update(@RequestBody @Valid DeviceSubscribePutVo putDeviceSubscribeVo) {
        log.info("DeviceSubscribeController#update,请求参数信息为putDeviceSubscribeVo:{}", JsonUtils.toJsonString(putDeviceSubscribeVo));

        DeviceSubscribeModifyDto modifyDto = DeviceSubscribeMapper.INSTANCE.putVo2Dto(putDeviceSubscribeVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    /**
     * 设备绑定和解绑
     *
     * @param putDeviceSubscribeVo 更新设备订阅表vo
     * @return 更新结果
     */
    @PutMapping("/switchBind")
    @Operation(summary = "设备订阅绑定和解绑")
    public RestResult<String> switchBind(@RequestBody @Valid DeviceSubscribePutVo putDeviceSubscribeVo) {
        log.info("DeviceSubscribeController#switchBind,请求参数信息为putDeviceSubscribeVo:{}", JsonUtils.toJsonString(putDeviceSubscribeVo));

        // 1、更新处理
        DeviceSubscribeModifyDto modifyDto = DeviceSubscribeMapper.INSTANCE.putVo2Dto(putDeviceSubscribeVo);

        Boolean updateFlg = service.switchBind(modifyDto);

        return updateFlg ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }

    /**
     * 分页查询设备订阅表列表
     *
     * @param queryDeviceSubscribeVo 查询设备订阅表vo
     * @return 设备订阅表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询设备订阅表列表")
    public RestResult<List<DeviceSubscribeGetVo>> queryPage(@RequestBody @Valid DeviceSubscribeQueryVo queryDeviceSubscribeVo) {
        log.info("DeviceSubscribeController#queryPage,请求参数信息为queryDeviceSubscribeVo:{}", JsonUtils.toJsonString(queryDeviceSubscribeVo));

        //1、信息转换处理
        DeviceSubscribeQueryDto queryDeviceSubscribeDto = DeviceSubscribeMapper.INSTANCE.queryVo2Dto(queryDeviceSubscribeVo);

        //2、查询处理
        PageInfo<DeviceSubscribeViewDto> pageInfo = biz.queryDeviceSubscribePage(queryDeviceSubscribeDto);

        List<DeviceSubscribeGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = DeviceSubscribeMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        //3.重组前端返回字段
        if (CollUtil.isNotEmpty(getVoList)) {
            getVoList = combDeviceSub(getVoList);
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询设备订阅表列表（不分页）
     *
     * @param queryDeviceSubscribeVo 查询设备订阅表vo
     * @return 设备订阅表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询设备订阅表列表")
    public RestResult<List<DeviceSubscribeGetVo>> queryList(@RequestBody @Valid DeviceSubscribeQueryVo queryDeviceSubscribeVo) {
        log.info("DeviceSubscribeController#queryList,请求参数信息为queryDeviceSubscribeVo:{}", JsonUtils.toJsonString(queryDeviceSubscribeVo));

        //1.信息转换处理
        DeviceSubscribeQueryDto queryDeviceSubscribeDto = DeviceSubscribeMapper.INSTANCE.queryVo2Dto(queryDeviceSubscribeVo);

        //2、查询处理
        List<DeviceSubscribe> viewDtoList = biz.queryList(queryDeviceSubscribeDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }

        //3.实体类型转换
        List<DeviceSubscribeGetVo> getVoList = DeviceSubscribeMapper.INSTANCE.entityList2VoList(viewDtoList);

        //4.重组需要返回前端的字段
        return RestResult.success(combDeviceSub(getVoList));
    }

    /**
     * 查询设备是否已经订阅
     *
     * @param mac mac地址
     * @return 是否绑定
     */
    @GetMapping("/isBandDeviceSub/{mac}")
    @Operation(summary = "查询设备是否已经订阅")
    public RestResult<String> isBandDeviceSub(@PathVariable("mac") String mac) {
        log.info("DeviceSubscribeController#isBandDeviceSub,请求参数信息为mac:{}", mac);

        Boolean flag = service.isBandDeviceSub(mac);

        return flag ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }

    /**
     * 查询重组前端返回参数
     *
     * @param getVoList
     * @return
     */
    private List<DeviceSubscribeGetVo> combDeviceSub(List<DeviceSubscribeGetVo> getVoList) {
        for (DeviceSubscribeGetVo getVo : getVoList) {
            // 根据查询ID查询产线信息
            Line line = lineBiz.queryById(getVo.getLineId());

            if (Optional.ofNullable(line).isPresent()) {
                getVo.setLineName(line.getLineName());
            }

            // 根据站位ID查询站位信息
            Station station = stationBiz.queryById(getVo.getStationId());

            if (Optional.ofNullable(station).isPresent()) {
                getVo.setStationName(station.getStationName());
            }

            // 根据菜单ID查询菜单信息
            if (StrUtil.isNotBlank(getVo.getMenuId())) {
                Map<String, Object> objectMap = new HashMap<>(4);
                objectMap.put("id", getVo.getMenuId());
                AccountMenuViewDto menuViewDto = mesApi.queryAccountMenu(objectMap);

                if (Optional.ofNullable(menuViewDto).isPresent()) {
                    getVo.setMenuName(menuViewDto.getTitle());
                }
            }

            // 订阅状态名称和操作按钮是否显隐
            if (getVo.getSubStatus()) {
                getVo.setSubStatusName("已订阅");
                getVo.setBtnsStatus(1);
            } else {
                getVo.setSubStatusName("未订阅");
                getVo.setBtnsStatus(0);
            }
        }

        return getVoList;
    }
}
