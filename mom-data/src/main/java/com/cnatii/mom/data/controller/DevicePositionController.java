package com.cnatii.mom.data.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.add.DataDevicePositionAddDto;
import com.cnatii.mom.common.data.dto.modify.DataDevicePositionModifyDto;
import com.cnatii.mom.common.data.dto.query.DataDevicePositionQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDevicePositionViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.data.biz.DevicePositionBiz;
import com.cnatii.mom.data.entity.DevicePosition;
import com.cnatii.mom.data.mapper.DevicePositionMapper;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.service.DevicePositionService;
import com.cnatii.mom.data.vo.input.DevicePositionPostVo;
import com.cnatii.mom.data.vo.input.DevicePositionPutVo;
import com.cnatii.mom.data.vo.output.CommonSelectVo;
import com.cnatii.mom.data.vo.output.DevicePositionGetVo;
import com.cnatii.mom.data.vo.query.DevicePositionQueryVo;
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
 * 设备位置表 前端控制器
 * </p>
 *
 * @author csy
 * @since 2023-10-07
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/device-position")
@Tag(name = "设备位置表")
public class DevicePositionController {

    private final DevicePositionBiz biz;
    private final DevicePositionService service;

    @Autowired(required = false)
    public DevicePositionController(DevicePositionBiz biz, DevicePositionService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成设备位置表
     *
     * @param postDevicePositionVo 生成设备位置表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增设备位置表")
    public RestResult<String> add(@RequestBody @Valid DevicePositionPostVo postDevicePositionVo) {
        log.info("DevicePositionController#add,请求参数信息为postDevicePositionVo:{}", JsonUtils.toJsonString(postDevicePositionVo));
        // 1、检验设备位置编码是否重复
        DataDevicePositionQueryDto queryDevicePositionDto = DataDevicePositionQueryDto.builder()
                .eqPosCode(postDevicePositionVo.getPosCode()).build();
        List<DevicePosition> viewDtoList = biz.queryList(queryDevicePositionDto);

        if (CollUtil.isNotEmpty(viewDtoList) && viewDtoList.size() > 0){
            return RestResult.fail("设备位置编码已经存在");
        }

        // 2、新增处理
        DataDevicePositionAddDto addDto = DevicePositionMapper.INSTANCE.postVo2Dto(postDevicePositionVo);


        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新设备位置表
     *
     * @param putDevicePositionVo 更新设备位置表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新设备位置表")
    public RestResult<String> update(@RequestBody @Valid DevicePositionPutVo putDevicePositionVo) {
        log.info("DevicePositionController#update,请求参数信息为putDevicePositionVo:{}", JsonUtils.toJsonString(putDevicePositionVo));
        // 1、检验设备位置编码是否重复
        DataDevicePositionQueryDto queryDevicePositionDto = DataDevicePositionQueryDto.builder()
                .eqPosCode(putDevicePositionVo.getPosCode()).build();
        List<DevicePosition> viewDtoList = biz.queryList(queryDevicePositionDto);

        if (CollUtil.isNotEmpty(viewDtoList) && viewDtoList.stream()
                .filter(devicePos -> !StrUtil.equals(devicePos.getId(), putDevicePositionVo.getId()))
                .anyMatch(devicePos -> StrUtil.equals(devicePos.getPosCode(), putDevicePositionVo.getPosCode()))){
            return RestResult.fail("设备位置编码已经存在");
        }

        // 2、更新处理
        DataDevicePositionModifyDto modifyDto = DevicePositionMapper.INSTANCE.putVo2Dto(putDevicePositionVo);


        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除设备位置表
     *
     * @param id 设备位置表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除设备位置表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("DevicePositionController#delete,请求参数信息为id:{}", id);


        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询设备位置表列表
     *
     * @param queryDevicePositionVo 查询设备位置表vo
     * @return 设备位置表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询设备位置表列表")
    public RestResult<List<DevicePositionGetVo>> queryPage(@RequestBody @Valid DevicePositionQueryVo queryDevicePositionVo) {
        log.info("DevicePositionController#queryPage,请求参数信息为queryDevicePositionVo:{}", JsonUtils.toJsonString(queryDevicePositionVo));

        //1、信息转换处理
        DataDevicePositionQueryDto queryDevicePositionDto = DevicePositionMapper.INSTANCE.queryVo2Dto(queryDevicePositionVo);

        //2、校验租户

        //3、查询处理
        PageInfo<DataDevicePositionViewDto> pageInfo = service.queryDevicePositionPage(queryDevicePositionDto);

        List<DevicePositionGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = DevicePositionMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询设备位置表列表（不分页）
     *
     * @param queryDevicePositionVo 查询设备位置表vo
     * @return 设备位置表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询设备位置表列表")
    public RestResult<List<DevicePositionGetVo>> queryList(@RequestBody @Valid DevicePositionQueryVo queryDevicePositionVo) {
        log.info("DevicePositionController#queryList,请求参数信息为queryDevicePositionVo:{}", JsonUtils.toJsonString(queryDevicePositionVo));

        //1、信息转换处理
        DataDevicePositionQueryDto queryDevicePositionDto = DevicePositionMapper.INSTANCE.queryVo2Dto(queryDevicePositionVo);

        //2、校验租户

        //3、查询处理
        List<DataDevicePositionViewDto> devicePositionList = service.queryList(queryDevicePositionDto);

        if (CollUtil.isEmpty(devicePositionList)) {
            return RestResult.success(null);
        }
        List<DevicePositionGetVo> getVoList = DevicePositionMapper.INSTANCE.viewDtoList2Vo(devicePositionList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询设备位置表详情
     *
     * @param id 设备位置表ID
     * @return 设备位置表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据设备位置表ID查询设备位置表详情")
    public RestResult<DevicePositionGetVo> queryById(@PathVariable String id) {
        log.info("DevicePositionController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        DevicePosition viewDevicePositionDto = biz.queryById(id);
        if (viewDevicePositionDto == null) {
            return RestResult.success(null);
        }

        DevicePositionGetVo getDevicePositionVo = DevicePositionMapper.INSTANCE.entity2Vo(viewDevicePositionDto);
        return RestResult.success(getDevicePositionVo);
    }



    @PostMapping("/queryDevicePositionNameList")
    @Operation(summary = "根据条件查询设备位置name列表")
    public RestResult<List<CommonSelectVo>> queryDevicePositionNameList(@RequestBody DevicePositionQueryVo queryDevicePositionVo) {
        log.info("DevicePositionController#queryDevicePositionNameList,请求参数信息为queryDevicePositionVo:{}", JsonUtils.toJsonString(queryDevicePositionVo));
        DataDevicePositionQueryDto queryDevicePositionDto = DevicePositionMapper.INSTANCE.queryVo2Dto(queryDevicePositionVo);

        List<DevicePosition> devicePositionList = biz.queryList(queryDevicePositionDto);

        if (CollUtil.isEmpty(devicePositionList)) {
            return RestResult.success(null);
        }

        List<CommonSelectVo> returnList = new ArrayList<>();
        for (DevicePosition devicePosition : devicePositionList) {
            CommonSelectVo selectVo = new CommonSelectVo();
            selectVo.setCode(devicePosition.getId());

            String name = devicePosition.getPosCode() + "[" + devicePosition.getPosName() + "]";
            selectVo.setName(name);

            returnList.add(selectVo);
        }
        return RestResult.success(returnList);
    }
}
