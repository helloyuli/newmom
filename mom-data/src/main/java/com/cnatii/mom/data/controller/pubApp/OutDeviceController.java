package com.cnatii.mom.data.controller.pubApp;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.query.DataDeviceQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDeviceViewDto;
import com.cnatii.mom.data.mapper.DeviceMapper;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.service.DeviceService;
import com.cnatii.mom.data.vo.output.DeviceGetVo;
import com.cnatii.mom.data.vo.query.DeviceQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/device")
@Tag(name = "设备表")
public class OutDeviceController {

    @Resource
    private DeviceService service;

    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询设备信息表列表")
    public RestResult<List<DeviceGetVo>> queryPage(@RequestBody @Valid DeviceQueryVo queryDeviceVo) {

        //1、信息转换处理
        DataDeviceQueryDto queryDeviceDto = DeviceMapper.INSTANCE.queryVo2Dto(queryDeviceVo);

        //3、查询处理
        PageInfo<DataDeviceViewDto> pageInfo = service.queryDevicePage(queryDeviceDto);

        List<DeviceGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = DeviceMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


}
