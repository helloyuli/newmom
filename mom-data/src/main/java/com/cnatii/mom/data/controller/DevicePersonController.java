//package com.cnatii.mom.data.controller;
//
//import com.cnatii.mom.common.json.utils.JsonUtils;
//import com.cnatii.mom.common.core.http.Page;
//import com.cnatii.mom.common.core.http.RestResult;
//import com.cnatii.mom.data.biz.DevicePersonBiz;
//import com.cnatii.mom.common.data.dto.add.DevicePersonAddDto;
//import com.cnatii.mom.common.data.dto.modify.DevicePersonModifyDto;
//import com.cnatii.mom.common.data.dto.query.DevicePersonQueryDto;
//import com.cnatii.mom.common.data.dto.view.DevicePersonViewDto;
//import com.cnatii.mom.data.entity.DevicePerson;
//import com.cnatii.mom.data.mapper.PageMapper;
//import com.cnatii.mom.data.mapper.DevicePersonMapper;
//import com.cnatii.mom.data.vo.input.DevicePersonPostVo;
//import com.cnatii.mom.data.vo.input.DevicePersonPutVo;
//import com.cnatii.mom.data.vo.output.DevicePersonGetVo;
//import com.cnatii.mom.data.vo.query.DevicePersonQueryVo;
//
//import com.github.pagehelper.PageInfo;
//import io.swagger.v3.oas.annotations.Operation;
//import lombok.extern.slf4j.Slf4j;
//import cn.hutool.core.collection.CollUtil;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.validation.annotation.Validated;
//import org.springframework.web.bind.annotation.*;
//import io.swagger.v3.oas.annotations.tags.Tag;
//
//import jakarta.validation.Valid;
//
//import java.util.ArrayList;
//import java.util.List;
//
///**
// * <p>
// * 设备操作员表 前端控制器
// * </p>
// *
// * @author hcy
// * @since 2025-05-09
// */
//@Slf4j
//@RestController
//@Validated
//@RequestMapping("/device-person")
//@Tag(name = "设备操作员表")
//public class DevicePersonController {
//
//    private final DevicePersonBiz biz;
//
//    @Autowired(required = false)
//    public DevicePersonController(DevicePersonBiz biz) {
//        this.biz = biz;
//    }
//
//
//    /**
//     * 生成设备操作员表
//     *
//     * @param postDevicePersonVo 生成设备操作员表vo
//     * @return 新增结果
//     */
//    @PostMapping("/create")
//    @Operation(summary = "新增设备操作员表")
//    public RestResult<String> add(@RequestBody @Valid DevicePersonPostVo postDevicePersonVo) {
//
//        // 1、新增处理
//        DevicePersonAddDto addDto = DevicePersonMapper.INSTANCE.postVo2Dto(postDevicePersonVo);
//
//        Boolean addFlg = biz.add(addDto);
//
//        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
//    }
//
//
//    /**
//     * 更新设备操作员表
//     *
//     * @param putDevicePersonVo 更新设备操作员表vo
//     * @return 更新结果
//     */
//    @PutMapping("/update")
//    @Operation(summary = "更新设备操作员表")
//    public RestResult<String> update(@RequestBody @Valid DevicePersonPutVo putDevicePersonVo) {
//
//        // 1、更新处理
//        DevicePersonModifyDto modifyDto = DevicePersonMapper.INSTANCE.putVo2Dto(putDevicePersonVo);
//
//        Boolean updateFlg = biz.update(modifyDto);
//
//        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
//    }
//
//
//    /**
//     * 删除设备操作员表
//     *
//     * @param id 设备操作员表Id
//     * @return 删除结果
//     */
//    @DeleteMapping("/delete/{id}")
//    @Operation(summary = "删除设备操作员表")
//    public RestResult<String> delete(@PathVariable String id) {
//
//        Boolean deleteFlg = biz.delete(id);
//
//        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
//    }
//
//
//    /**
//     * 分页查询设备操作员表列表
//     *
//     * @param queryDevicePersonVo 查询设备操作员表vo
//     * @return 设备操作员表列表
//     */
//    @PostMapping("/page")
//    @Operation(summary = "根据条件分页查询设备操作员表列表")
//    public RestResult<List<DevicePersonGetVo>> queryPage(@RequestBody @Valid DevicePersonQueryVo queryDevicePersonVo) {
//
//        //1、信息转换处理
//        DevicePersonQueryDto queryDevicePersonDto = DevicePersonMapper.INSTANCE.queryVo2Dto(queryDevicePersonVo);
//
//        //2、查询处理
//        PageInfo<DevicePersonViewDto> pageInfo = biz.queryDevicePersonPage(queryDevicePersonDto);
//
//        List<DevicePersonGetVo> getVoList = new ArrayList<>();
//        if (pageInfo != null) {
//            getVoList = DevicePersonMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
//        }
//
//        Page page = PageMapper.INSTANCE.mapping(pageInfo);
//        return RestResult.success(getVoList, page);
//    }
//
//
//    /**
//     * 查询设备操作员表列表（不分页）
//     *
//     * @param queryDevicePersonVo 查询设备操作员表vo
//     * @return 设备操作员表列表
//     */
//    @PostMapping("/queryList")
//    @Operation(summary = "根据条件查询设备操作员表列表")
//    public RestResult<List<DevicePersonGetVo>> queryList(@RequestBody @Valid DevicePersonQueryVo queryDevicePersonVo) {
//
//        //1、信息转换处理
//        DevicePersonQueryDto queryDevicePersonDto = DevicePersonMapper.INSTANCE.queryVo2Dto(queryDevicePersonVo);
//
//        //2、查询处理
//        List<DevicePerson> viewDtoList = biz.queryList(queryDevicePersonDto);
//
//        if (CollUtil.isEmpty(viewDtoList)) {
//            return RestResult.success(null);
//        }
//        List<DevicePersonGetVo> getVoList = DevicePersonMapper.INSTANCE.entityList2VoList(viewDtoList);
//        return RestResult.success(getVoList);
//    }
//
//
//    /**
//     * 查询设备操作员表详情
//     *
//     * @param id 设备操作员表ID
//     * @return 设备操作员表信息
//     */
//    @GetMapping("/queryById/{id}")
//    @Operation(summary = "根据设备操作员表ID查询设备操作员表详情")
//    public RestResult<DevicePersonGetVo> queryById(@PathVariable String id) {
//
//        //1、查询处理
//        DevicePerson viewDevicePersonDto = biz.queryById(id);
//        if (viewDevicePersonDto == null) {
//            return RestResult.success(null);
//        }
//
//        DevicePersonGetVo getDevicePersonVo = DevicePersonMapper.INSTANCE.entity2Vo(viewDevicePersonDto);
//        return RestResult.success(getDevicePersonVo);
//    }
//
//}
