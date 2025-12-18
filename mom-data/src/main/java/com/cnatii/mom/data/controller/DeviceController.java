package com.cnatii.mom.data.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.add.DataDeviceAddDto;
import com.cnatii.mom.common.data.dto.modify.DataDeviceModifyDto;
import com.cnatii.mom.common.data.dto.query.DataDeviceQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDeviceViewDto;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.data.biz.DeviceBiz;
import com.cnatii.mom.data.entity.Device;
import com.cnatii.mom.data.mapper.DeviceMapper;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.service.DeviceService;
import com.cnatii.mom.data.vo.input.DevicePostVo;
import com.cnatii.mom.data.vo.input.DevicePutVo;
import com.cnatii.mom.data.vo.output.DeviceGetVo;
import com.cnatii.mom.data.vo.query.DeviceQueryVo;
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
 * 设备信息表 前端控制器
 * </p>
 *
 * @author csy
 * @since 2023-10-07
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/device")
@Tag(name = "设备信息表")
public class DeviceController {

    private final DeviceBiz biz;
    private final DeviceService service;

    @Autowired(required = false)
    public DeviceController(DeviceBiz biz, DeviceService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成设备信息表
     *
     * @param postDeviceVo 生成设备信息表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增设备信息表")
    public RestResult<String> add(@RequestBody @Valid DevicePostVo postDeviceVo) {
        log.info("DeviceController#add,请求参数信息为postDeviceVo:{}", JsonUtils.toJsonString(postDeviceVo));
        // 1、校验设备编码是否重复
        DataDeviceQueryDto queryDeviceDto = DataDeviceQueryDto.builder().eqDeviceCode(postDeviceVo.getDeviceCode()).build();
        List<Device> viewDtoList = biz.queryList(queryDeviceDto);

        if (CollUtil.isNotEmpty(viewDtoList) && viewDtoList.size() > 0) {
            return RestResult.fail("设备编号已经存在");
        }

        // 2、新增处理
        DataDeviceAddDto addDto = DeviceMapper.INSTANCE.postVo2Dto(postDeviceVo);
        addDto.setSource(Source.INSERT.getCode());

        Boolean addFlg = service.insertModel(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新设备信息表
     *
     * @param putDeviceVo 更新设备信息表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新设备信息表")
    public RestResult<String> update(@RequestBody @Valid DevicePutVo putDeviceVo) {
        log.info("DeviceController#update,请求参数信息为putDeviceVo:{}", JsonUtils.toJsonString(putDeviceVo));
        // 1、校验设备编码是否重复
        DataDeviceQueryDto queryDeviceDto = DataDeviceQueryDto.builder().eqDeviceCode(putDeviceVo.getDeviceCode()).build();
        List<Device> viewDtoList = biz.queryList(queryDeviceDto);

        if (CollUtil.isNotEmpty(viewDtoList) && viewDtoList.stream()
                .filter(device -> !StrUtil.equals(device.getId(), putDeviceVo.getId()))
                .anyMatch(device -> StrUtil.equals(device.getDeviceCode(), putDeviceVo.getDeviceCode()))) {
            return RestResult.fail("设备编号已经存在");
        }


        // 2、更新处理
        DataDeviceModifyDto modifyDto = DeviceMapper.INSTANCE.putVo2Dto(putDeviceVo);
        Boolean updateFlg = service.updateModel(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除设备信息表
     *
     * @param id 设备信息表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除设备信息表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("DeviceController#delete,请求参数信息为id:{}", id);
        Boolean deleteFlg = biz.delete(id);
        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询设备信息表列表
     *
     * @param queryDeviceVo 查询设备信息表vo
     * @return 设备信息表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询设备信息表列表")
    public RestResult<List<DeviceGetVo>> queryPage(@RequestBody @Valid DeviceQueryVo queryDeviceVo) {
        log.info("DeviceController#queryPage,请求参数信息为queryDeviceVo:{}", JsonUtils.toJsonString(queryDeviceVo));

        //1、信息转换处理
        DataDeviceQueryDto queryDeviceDto = DeviceMapper.INSTANCE.queryVo2Dto(queryDeviceVo);

        //2、校验租户

        //3、查询处理
        PageInfo<DataDeviceViewDto> pageInfo = service.queryDevicePage(queryDeviceDto);

        List<DeviceGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = DeviceMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询设备信息表列表（不分页）
     *
     * @param queryDeviceVo 查询设备信息表vo
     * @return 设备信息表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询设备信息表列表")
    public RestResult<List<DeviceGetVo>> queryList(@RequestBody @Valid DeviceQueryVo queryDeviceVo) {
        log.info("DeviceController#queryList,请求参数信息为queryDeviceVo:{}", JsonUtils.toJsonString(queryDeviceVo));

        //1、信息转换处理
        DataDeviceQueryDto queryDeviceDto = DeviceMapper.INSTANCE.queryVo2Dto(queryDeviceVo);

        //2、校验租户

        //3、查询处理
        List<DataDeviceViewDto> viewDtoList = service.queryList(queryDeviceDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<DeviceGetVo> getVoList = DeviceMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询设备信息表详情
     *
     * @param id 设备信息表ID
     * @return 设备信息表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据设备信息表ID查询设备信息表详情")
    public RestResult<DeviceGetVo> queryById(@PathVariable String id) {
        log.info("DeviceController#queryById,请求参数信息为id:{}", id);

        //1、查询处理

        DataDeviceViewDto viewDeviceDto = service.queryById(id);

        if (viewDeviceDto == null) {
            return RestResult.success(null);
        }

        DeviceGetVo getDeviceVo = DeviceMapper.INSTANCE.viewDto2Vo(viewDeviceDto);
        return RestResult.success(getDeviceVo);
    }



}
