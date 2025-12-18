package com.cnatii.mom.hanger.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.enums.hanger.RedisConstant;
import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.hanger.dto.add.HangerStationAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerStationModifyDto;
import com.cnatii.mom.common.hanger.dto.query.DeviceSubscribeQueryDto;
import com.cnatii.mom.common.hanger.dto.query.HangerStationQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerStationViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.hanger.biz.DeviceSubscribeBiz;
import com.cnatii.mom.hanger.biz.StationBiz;
import com.cnatii.mom.hanger.entity.DeviceSubscribe;
import com.cnatii.mom.hanger.entity.Station;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.StationMapper;
import com.cnatii.mom.hanger.service.StationService;
import com.cnatii.mom.hanger.vo.input.StationPostVo;
import com.cnatii.mom.hanger.vo.input.StationPutVo;
import com.cnatii.mom.hanger.vo.output.StationGetVo;
import com.cnatii.mom.hanger.vo.query.*;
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
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 吊挂站位管理 前端控制器
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/station")
@Tag(name = "吊挂站位管理")
public class StationController {

    private final StationBiz biz;
    private final StationService service;

    private final DeviceSubscribeBiz devicebiz;

    @Autowired(required = false)
    public StationController(StationBiz biz, StationService service, DeviceSubscribeBiz devicebiz) {
        this.biz = biz;
        this.service = service;
        this.devicebiz = devicebiz;
    }


    /**
     * 生成吊挂站位管理
     *
     * @param postStationVo 生成吊挂站位管理vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增吊挂站位管理")
    public RestResult<String> add(@RequestBody @Valid StationPostVo postStationVo) {
        log.info("StationController#add,请求参数信息为postStationVo:{}", JsonUtils.toJsonString(postStationVo));

        HangerStationAddDto addDto = StationMapper.INSTANCE.postVo2Dto(postStationVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新吊挂站位管理
     *
     * @param putStationVo 更新吊挂站位管理vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新吊挂站位管理")
    public RestResult<String> update(@RequestBody @Valid StationPutVo putStationVo) {
        log.info("StationController#update,请求参数信息为putStationVo:{}", JsonUtils.toJsonString(putStationVo));

        HangerStationModifyDto modifyDto = StationMapper.INSTANCE.putVo2Dto(putStationVo);

        Boolean updateFlg = service.update(modifyDto);
        if (CommonStringUtils.isNotEmpty(putStationVo.getStationCode())) {
            String stationRedisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.STATION_INFO + putStationVo.getStationCode();
            if (RedisUtils.isExistsObject(stationRedisKey)) {
                RedisUtils.deleteObject(stationRedisKey);
            }
        }
        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除吊挂站位管理
     *
     * @param id 吊挂站位管理Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除吊挂站位管理")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("StationController#delete,请求参数信息为id:{}", id);

        Boolean deleteFlg = service.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询吊挂站位管理列表
     *
     * @param queryStationVo 查询吊挂站位管理vo
     * @return 吊挂站位管理列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询吊挂站位管理列表")
    public RestResult<List<StationGetVo>> queryPage(@RequestBody @Valid StationQueryVo queryStationVo) {
        log.info("StationController#queryPage,请求参数信息为queryStationVo:{}", JsonUtils.toJsonString(queryStationVo));

        //1、信息转换处理
        HangerStationQueryDto queryStationDto = StationMapper.INSTANCE.queryVo2Dto(queryStationVo);


        //2、查询处理
        PageInfo<HangerStationViewDto> pageInfo = service.queryStationPage(queryStationDto);

        List<StationGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = StationMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     *  导出吊挂站位管理列表
     *
     * @param queryStationVo 查询吊挂站位管理vo
     * @param response 响应
     */
    @PostMapping("/exportStation")
    @Operation(summary = "导出吊挂站位管理列表")
    public void exportStation(@RequestBody @Valid StationQueryVo queryStationVo, HttpServletResponse response) {
        //1、信息转换处理
        HangerStationQueryDto queryStationDto = StationMapper.INSTANCE.queryVo2Dto(queryStationVo);
        service.exportStation(queryStationDto, response);
    }


    /**
     * 查询吊挂站位管理列表（不分页）
     *
     * @param queryStationVo 查询吊挂站位管理vo
     * @return 吊挂站位管理列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "查询吊挂站位管理列表")
    public RestResult<List<StationGetVo>> queryList(@RequestBody @Valid StationQueryVo queryStationVo) {
        log.info("StationController#queryList,请求参数信息为StationQueryVo:{}", JsonUtils.toJsonString(queryStationVo));

        //1、信息转换处理
        HangerStationQueryDto queryStationDto = StationMapper.INSTANCE.queryVo2Dto(queryStationVo);

        // 2.查询处理
        List<HangerStationViewDto> stationList = service.queryList(queryStationDto);

        if (CollUtil.isEmpty(stationList)) {
            return RestResult.success(null);
        }

        // 3.实体类型转换
        List<StationGetVo> stationGetVos = StationMapper.INSTANCE.viewDtoList2Vo(stationList);

        // 4.返回查询结果内容
        return RestResult.success(stationGetVos);
    }

    /**
     * 打站记录-抽屉表头站位名称查询
     *
     * @param queryStationVo 打站记录-抽屉表头站位名称查询vo
     * @return 打站记录-抽屉表头站位名称查询
     */
    @PostMapping("/queryLockerHead")
    @Operation(summary = "打站记录-抽屉表头站位名称查询")
    public RestResult<StationGetVo> queryLockerHead(@RequestBody @Valid StationQueryVo queryStationVo) {
        //1、信息转换处理
        HangerStationQueryDto queryStationDto = StationMapper.INSTANCE.queryVo2Dto(queryStationVo);

        if(StrUtil.isBlank(queryStationDto.getId())) {
            return RestResult.success(null);
        }
        //1、查询处理
        HangerStationViewDto viewStationDto = service.queryById(queryStationDto.getId());
        if (viewStationDto == null) {
            return RestResult.success(null);
        }

        StationGetVo getStationVo = StationMapper.INSTANCE.viewDto2Vo(viewStationDto);
        return RestResult.success(getStationVo);
    }



    /**
     * 查询吊挂站位管理详情
     *
     * @param id 吊挂站位管理ID
     * @return 吊挂站位管理信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据吊挂站位管理ID查询吊挂站位管理详情")
    public RestResult<StationGetVo> queryById(@PathVariable String id) {
        log.info("StationController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        HangerStationViewDto viewStationDto = service.queryById(id);
        if (viewStationDto == null) {
            return RestResult.success(null);
        }

        StationGetVo getStationVo = StationMapper.INSTANCE.viewDto2Vo(viewStationDto);
        return RestResult.success(getStationVo);
    }

    /**
     * 组检站位启用/暂停初始化查询
     *
     * @param putStationVo 更新吊挂站位管理vo
     * @return 更新结果
     */
    @PostMapping("/groupInspecQuery")
    @Operation(summary = "组检站位停用查询")
    public RestResult<Map<String, Object>> groupInspecQuery(@RequestBody @Valid StationStopQuerystatusVo putStationVo) {
        log.info("StationController#groupInspecQuery,请求参数信息为putStationVo:{}", JsonUtils.toJsonString(putStationVo));
        String deviceid = putStationVo.getDeviceId();
        // 1.根据MAC地址查询设备订阅表是否已经存在
        DeviceSubscribeQueryDto queryDto = DeviceSubscribeQueryDto.builder().deviceMac(deviceid).build();
        DeviceSubscribe deviceSubscribe = devicebiz.queryByModel(queryDto);

        String stationid = deviceSubscribe.getStationId();
        Station station = biz.queryById(stationid);
        boolean status = true;
        if ("0".equals(station.getStationHardFullStatus())) {
            status = true;
        } else {
            status = false;
        }
        Map<String, Object> result = new HashMap<>();
        result.put("deviceId", deviceid);
        result.put("status", status);
        return RestResult.success(result);
    }

    /**
     * 组检站位停用按钮
     *
     * @param putStationVo 更新吊挂站位管理vo
     * @return 更新结果
     */
    @PutMapping("/groupInspecSusepd")
    @Operation(summary = "组检站位停用按钮")
    public RestResult<String> groupInspecSusepd(@RequestBody @Valid StationStopQueryVo putStationVo) {
        log.info("StationController#groupInspecSusepd,请求参数信息为putStationVo:{}", JsonUtils.toJsonString(putStationVo));

        String deviceid = putStationVo.getDeviceId();
        Boolean status = putStationVo.getStatus();
        // 1.根据MAC地址查询设备订阅表是否已经存在
        DeviceSubscribeQueryDto queryDto = DeviceSubscribeQueryDto.builder().deviceMac(deviceid).build();
        DeviceSubscribe deviceSubscribe = devicebiz.queryByModel(queryDto);

        String stationid = deviceSubscribe.getStationId();

        HangerStationModifyDto dto = new HangerStationModifyDto();
        dto.setId(stationid);
        if (status) {
            dto.setStationHardFullStatus("0");
        } else {
            dto.setStationHardFullStatus("1");
        }
        biz.update(dto);
        return RestResult.success("更新成功");
    }

    /**
     * 鸟勾库区容量
     *
     * @param queryStationVo 鸟勾库区容量管理vo
     * @return 查询结果
     */
    @PostMapping("/queryStationCapacity")
    @Operation(summary = "鸟勾库区容量")
    public RestResult<List<StationGetVo>> queryStationCapacity(@RequestBody @Valid StationQueryVo queryStationVo) {
        log.info("StationController#queryStationCapacity,请求参数信息为queryStationVo:{}", JsonUtils.toJsonString(queryStationVo));

        //1、信息转换处理
        HangerStationQueryDto queryStationDto = StationMapper.INSTANCE.queryVo2Dto(queryStationVo);


        //2、查询处理
        PageInfo<HangerStationViewDto> pageInfo = service.queryStationCapacityPage(queryStationDto);

        List<StationGetVo> getVoList = new ArrayList<>();
        List<TotalVO> totalList = new ArrayList<>(1);
        if (pageInfo != null) {
            getVoList = StationMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());

            //4.合计数据
            Integer maxVolumeNum = getVoList.stream().mapToInt(StationGetVo::getMaxVolume).sum();
            Integer currentVolumeNum = getVoList.stream().mapToInt(StationGetVo::getCurrentVolume).sum();
            Integer residueNum = getVoList.stream().mapToInt(StationGetVo::getResidue).sum();
            totalList.add(TotalVO.builder().title("总数量总合计").number(String.valueOf(maxVolumeNum)).build());
            totalList.add(TotalVO.builder().title("已入库合计").number(String.valueOf(currentVolumeNum)).build());
            totalList.add(TotalVO.builder().title("剩余数量合计").number(String.valueOf(residueNum)).build());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page,totalList);
    }


    /**
     * 鸟勾库区容量 导出
     *
     * @param queryStationVo 鸟勾库区容量导出信息列表vo
     * @return 鸟勾库区容量导出信息列表
     */
    @PostMapping("/exportReport")
    @Operation(summary = "库区容量导出")
    public void exportReport(@RequestBody @Valid StationQueryVo queryStationVo, HttpServletResponse response) {
        //1、信息转换处理
        HangerStationQueryDto queryStationDto = StationMapper.INSTANCE.queryVo2Dto(queryStationVo);

        //2、查询处理
        service.exportReport(queryStationDto, response);
    }


}
