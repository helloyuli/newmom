package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.DevicePersonAddDto;
import com.cnatii.mom.common.data.dto.modify.DevicePersonModifyDto;
import com.cnatii.mom.common.data.dto.query.DevicePersonQueryDto;
import com.cnatii.mom.common.data.dto.view.DevicePersonViewDto;
import com.cnatii.mom.data.entity.DevicePerson;
import com.cnatii.mom.data.vo.input.DevicePersonPostVo;
import com.cnatii.mom.data.vo.input.DevicePersonPutVo;
import com.cnatii.mom.data.vo.output.DevicePersonGetVo;
import com.cnatii.mom.data.vo.query.DevicePersonQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 设备操作员表 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-05-09
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface DevicePersonMapper {

    DevicePersonMapper INSTANCE = Mappers.getMapper(DevicePersonMapper.class);

    DevicePersonAddDto postVo2Dto(DevicePersonPostVo source);

    DevicePerson addDto2Entity(DevicePersonAddDto source);

    List<DevicePerson> addDtoList2Entity(List<DevicePersonAddDto> source);

    DevicePersonModifyDto putVo2Dto(DevicePersonPutVo source);

    DevicePerson modifyDto2Entity(DevicePersonModifyDto source);

    DevicePersonQueryDto queryVo2Dto(DevicePersonQueryVo source);

    DevicePersonViewDto entity2ViewDto(DevicePerson source);

    List<DevicePersonViewDto> entityList2ViewDtoList(List<DevicePerson> source);

    DevicePersonGetVo entity2Vo(DevicePerson source);

    List<DevicePersonGetVo> entityList2VoList(List<DevicePerson> source);

    DevicePersonGetVo viewDto2Vo(DevicePersonViewDto source);

    List<DevicePersonGetVo> viewDtoList2Vo(List<DevicePersonViewDto> source);

    PageInfo<DevicePersonViewDto> entityPage2ViewPage(PageInfo<DevicePerson> source);
}
