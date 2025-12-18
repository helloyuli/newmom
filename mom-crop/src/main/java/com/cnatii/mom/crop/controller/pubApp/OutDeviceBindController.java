package com.cnatii.mom.crop.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.add.DeviceBindAddDto;
import com.cnatii.mom.common.crop.dto.modify.DeviceBindModifyDto;
import com.cnatii.mom.common.crop.dto.query.DeviceBindQueryDto;
import com.cnatii.mom.common.crop.dto.view.DeviceBindViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.crop.biz.DeviceBindBiz;
import com.cnatii.mom.crop.entity.DeviceBind;
import com.cnatii.mom.crop.mapper.DeviceBindMapper;
import com.cnatii.mom.crop.service.DeviceBindService;
import com.cnatii.mom.crop.vo.input.DeviceBindPostVo;
import com.cnatii.mom.crop.vo.input.DeviceBindPutVo;
import com.cnatii.mom.crop.vo.output.DeviceBindGetVo;
import com.cnatii.mom.crop.vo.query.DeviceBindQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 设备绑定明细表 前端控制器
 * </p>
 *
 * @author sxm
 * @since 2023-12-01
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/device-bind")
@Tag(name = "APP-设备绑定明细表")
public class OutDeviceBindController {

    private final DeviceBindBiz biz;
    private final DeviceBindService service;


    @Autowired(required = false)
    public OutDeviceBindController(DeviceBindBiz biz, DeviceBindService service) {
        this.biz = biz;
        this.service = service;
    }

    /**
     * 查询拉布机设备列表 (裁剪报工 、 平板拉布 绑定拉布查询拉布机专用接口)
     *
     * @return
     */
    @GetMapping("/querySpreaderDeviceList")
    @Operation(summary = "查询拉布机设备列表")
    public RestResult<List<ObjectNode>> querySpreaderDeviceList() {
        List<ObjectNode> objectNodes = service.querySpreaderDeviceList();
        return RestResult.success(objectNodes);
    }

    /**
     * 更新设备绑定明细表
     *
     * @param postDeviceBindVo 更新设备绑定明细表vo
     * @return 更新结果
     */
    @PutMapping("/updateDeviceBind")
    @Operation(summary = "更新设备绑定明细表")
    public RestResult<String> updateDeviceBind(@RequestBody DeviceBindPostVo postDeviceBindVo) {

        DeviceBindAddDto deviceBindAddDto = DeviceBindMapper.INSTANCE.postVo2Dto(postDeviceBindVo);

        Boolean updateFlg = service.updateDeviceBind(deviceBindAddDto);

        return updateFlg ? RestResult.success("绑定更新成功") : RestResult.fail("绑定更新失败");
    }


    /**
     * 查询设备绑定明细表列表（不分页）
     *
     * @param queryDeviceBindVo 查询设备绑定明细表vo
     * @return 设备绑定明细表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询设备绑定明细表列表")
    public RestResult<List<DeviceBindGetVo>> queryList(@RequestBody @Valid DeviceBindQueryVo queryDeviceBindVo) {
        log.info("OutDeviceBindController#queryList,请求参数信息为queryDeviceBindVo:{}", JsonUtils.toJsonString(queryDeviceBindVo));

        //1、信息转换处理
        DeviceBindQueryDto queryDeviceBindDto = DeviceBindMapper.INSTANCE.queryVo2Dto(queryDeviceBindVo);
        queryDeviceBindDto.setUserId(LoginHelper.getUserId());
        //2、查询处理
        List<DeviceBindViewDto> deviceBindViewDtos = service.queryList(queryDeviceBindDto);

        if (CollUtil.isEmpty(deviceBindViewDtos)) {
            return RestResult.success(null);
        }
        List<DeviceBindGetVo> getVoList = DeviceBindMapper.INSTANCE.viewDtoList2Vo(deviceBindViewDtos);
        return RestResult.success(getVoList);
    }


    @PostMapping("/updateBindDevicePerson")
    @Operation(summary = "修改绑定设备人员")
    public RestResult<String> updateBindDevicePerson(@RequestBody @Valid String param) {
//        DeviceBindModifyDto deviceBindModifyDto = DeviceBindMapper.INSTANCE.putVo2Dto(deviceBindPutVo);
        Boolean updateFlg = service.updateBindDevicePerson(param);
        return updateFlg ? RestResult.success("更新人员成功") : RestResult.fail("更新人员失败");
    }

}
