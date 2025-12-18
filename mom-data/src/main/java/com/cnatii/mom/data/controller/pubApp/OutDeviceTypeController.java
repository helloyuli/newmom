package com.cnatii.mom.data.controller.pubApp;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.query.DataDeviceTypeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDeviceTypeViewDto;
import com.cnatii.mom.data.mapper.DeviceTypeMapper;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.service.DeviceTypeService;
import com.cnatii.mom.data.vo.output.DeviceTypeGetVo;
import com.cnatii.mom.data.vo.query.DeviceTypeQueryVo;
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
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/device-type")
@Tag(name = "设备类型表")
public class OutDeviceTypeController {

    @Resource
    private DeviceTypeService service;

    /**
     * 分页查询设备类型表列表
     *
     * @param queryDeviceTypeVo 查询设备类型表vo
     * @return 设备类型表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询设备类型表列表")
    public RestResult<List<DeviceTypeGetVo>> queryPage(@RequestBody @Valid DeviceTypeQueryVo queryDeviceTypeVo) {

        //1、信息转换处理
        DataDeviceTypeQueryDto queryDeviceTypeDto = DeviceTypeMapper.INSTANCE.queryVo2Dto(queryDeviceTypeVo);

        // 查询启用设备
        queryDeviceTypeDto.setTypeStatus(true);

        PageInfo<DataDeviceTypeViewDto> pageInfo = service.queryDeviceTypePage(queryDeviceTypeDto);

        List<DeviceTypeGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = DeviceTypeMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


}
