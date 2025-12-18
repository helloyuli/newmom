package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.third.dto.iot.IotDeviceEnergyDto;
import com.cnatii.mom.report.vo.export.IotDeviceEnergyExportVo;
import com.cnatii.mom.report.vo.output.IotDeviceEnergyVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 转换器
 * </p>
 *
 * @author zhuangwj
 * @since 2025-11-21
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface IotMapper {

    IotMapper INSTANCE = Mappers.getMapper(IotMapper.class);

    List<IotDeviceEnergyExportVo> entityList2ExportList(List<IotDeviceEnergyDto> source);
    List<IotDeviceEnergyVo> dtoList2VoList(List<IotDeviceEnergyDto> source);
}
