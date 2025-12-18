package com.cnatii.mom.data.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.text.CharSequenceUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.add.DataDeviceTypeAddDto;
import com.cnatii.mom.common.data.dto.modify.DataDeviceTypeModifyDto;
import com.cnatii.mom.common.data.dto.query.DataDeviceTypeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDeviceTypeViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.data.biz.DeviceTypeBiz;
import com.cnatii.mom.data.entity.DeviceType;
import com.cnatii.mom.data.mapper.DeviceTypeMapper;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.service.DeviceTypeService;
import com.cnatii.mom.data.vo.input.DeviceTypePostVo;
import com.cnatii.mom.data.vo.input.DeviceTypePutVo;
import com.cnatii.mom.data.vo.output.DeviceTypeGetVo;
import com.cnatii.mom.data.vo.query.DeviceTypeQueryVo;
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
 * 设备类型表 前端控制器
 * </p>
 *
 * @author csy
 * @since 2023-10-07
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/device-type")
@Tag(name = "设备类型表")
public class DeviceTypeController {

    @Resource
    private DeviceTypeBiz biz;
    @Resource
    private DeviceTypeService service;


    /**
     * 生成设备类型表
     *
     * @param postDeviceTypeVo 生成设备类型表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增设备类型表")
    public RestResult<String> add(@RequestBody @Valid DeviceTypePostVo postDeviceTypeVo) {
        log.info("DeviceTypeController#add,请求参数信息为postDeviceTypeVo:{}", JsonUtils.toJsonString(postDeviceTypeVo));
        // 1、检验类型编码是否重复
        DataDeviceTypeQueryDto queryDeviceTypeDto = DataDeviceTypeQueryDto.builder()
                .eqTypeCode(postDeviceTypeVo.getTypeCode()).build();
        List<DeviceType> viewDtoList = biz.queryList(queryDeviceTypeDto);

        if (CollUtil.isNotEmpty(viewDtoList) && !viewDtoList.isEmpty()) {
            return RestResult.fail("设备类型编码已经存在");
        }

        // 2、新增处理
        DataDeviceTypeAddDto addDto = DeviceTypeMapper.INSTANCE.postVo2Dto(postDeviceTypeVo);

        Boolean addFlg = service.add(addDto);

        return Boolean.TRUE.equals(addFlg) ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新设备类型表
     *
     * @param putDeviceTypeVo 更新设备类型表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新设备类型表")
    public RestResult<String> update(@RequestBody @Valid DeviceTypePutVo putDeviceTypeVo) {
        log.info("DeviceTypeController#update,请求参数信息为putDeviceTypeVo:{}", JsonUtils.toJsonString(putDeviceTypeVo));
        // 1、检验类型编码是否重复
        DataDeviceTypeQueryDto queryDeviceTypeDto = DataDeviceTypeQueryDto.builder()
                .eqTypeCode(putDeviceTypeVo.getTypeCode()).build();
        List<DeviceType> viewDtoList = biz.queryList(queryDeviceTypeDto);

        if (CollUtil.isNotEmpty(viewDtoList) && viewDtoList.stream()
                .filter(deviceType -> !CharSequenceUtil.equals(deviceType.getId(), putDeviceTypeVo.getId()))
                .anyMatch(deviceType -> CharSequenceUtil.equals(deviceType.getTypeCode(), putDeviceTypeVo.getTypeCode()))) {
            return RestResult.fail("设备类型编码已经存在");
        }

        // 2、更新处理
        DataDeviceTypeModifyDto modifyDto = DeviceTypeMapper.INSTANCE.putVo2Dto(putDeviceTypeVo);

        Boolean updateFlg = service.update(modifyDto);

        return Boolean.TRUE.equals(updateFlg) ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除设备类型表
     *
     * @param id 设备类型表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除设备类型表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("DeviceTypeController#delete,请求参数信息为id:{}", id);


        Boolean deleteFlg = service.delete(id);

        return Boolean.TRUE.equals(deleteFlg) ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询设备类型表列表
     *
     * @param queryDeviceTypeVo 查询设备类型表vo
     * @return 设备类型表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询设备类型表列表")
    public RestResult<List<DeviceTypeGetVo>> queryPage(@RequestBody @Valid DeviceTypeQueryVo queryDeviceTypeVo) {
        log.info("DeviceTypeController#queryPage,请求参数信息为queryDeviceTypeVo:{}", JsonUtils.toJsonString(queryDeviceTypeVo));

        //1、信息转换处理
        DataDeviceTypeQueryDto queryDeviceTypeDto = DeviceTypeMapper.INSTANCE.queryVo2Dto(queryDeviceTypeVo);

        //2、校验租户

        //3、查询处理
        PageInfo<DataDeviceTypeViewDto> pageInfo = service.queryDeviceTypePage(queryDeviceTypeDto);

        List<DeviceTypeGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = DeviceTypeMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询设备类型表列表（不分页）
     *
     * @param queryDeviceTypeVo 查询设备类型表vo
     * @return 设备类型表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询设备类型表列表")
    public RestResult<List<DeviceTypeGetVo>> queryList(@RequestBody @Valid DeviceTypeQueryVo queryDeviceTypeVo) {
        log.info("DeviceTypeController#queryList,请求参数信息为queryDeviceTypeVo:{}", JsonUtils.toJsonString(queryDeviceTypeVo));

        //1、信息转换处理
        DataDeviceTypeQueryDto queryDeviceTypeDto = DeviceTypeMapper.INSTANCE.queryVo2Dto(queryDeviceTypeVo);

        //2、校验租户

        //3、查询处理
        List<DeviceType> viewDtoList = biz.queryList(queryDeviceTypeDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<DeviceTypeGetVo> getVoList = DeviceTypeMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询设备类型表详情
     *
     * @param id 设备类型表ID
     * @return 设备类型表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据设备类型表ID查询设备类型表详情")
    public RestResult<DeviceTypeGetVo> queryById(@PathVariable String id) {
        log.info("DeviceTypeController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        DeviceType viewDeviceTypeDto = biz.queryById(id);
        if (viewDeviceTypeDto == null) {
            return RestResult.success(null);
        }

        DeviceTypeGetVo getDeviceTypeVo = DeviceTypeMapper.INSTANCE.entity2Vo(viewDeviceTypeDto);
        return RestResult.success(getDeviceTypeVo);
    }

    /**
     * 查询设备类型表详情远程调用
     *
     * @param id 设备类型表ID
     * @return 设备类型表信息
     */
    @GetMapping("/queryHttpById/{id}")
    public RestResult<DataDeviceTypeViewDto> queryHttpById(@PathVariable String id) {
        log.info("DeviceTypeController#queryHttpById,请求参数信息为id:{}", id);

        //1、查询处理
        DeviceType viewDeviceTypeDto = biz.queryById(id);
        if (viewDeviceTypeDto == null) {
            return RestResult.success(null);
        }

        return RestResult.success(DeviceTypeMapper.INSTANCE.entity2ViewDto(viewDeviceTypeDto));
    }
}
