package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.DataDeviceAddDto;
import com.cnatii.mom.common.data.dto.modify.DataDeviceModifyDto;
import com.cnatii.mom.common.data.dto.query.DataDeviceQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDeviceViewDto;
import com.cnatii.mom.data.entity.Device;
import com.cnatii.mom.data.vo.input.DevicePostVo;
import com.cnatii.mom.data.vo.input.DevicePutVo;
import com.cnatii.mom.data.vo.output.DeviceGetVo;
import com.cnatii.mom.data.vo.query.DeviceQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 设备信息表 转换器
 * </p>
 *
 * @author csy
 * @since 2023-10-07
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface DeviceMapper {

    DeviceMapper INSTANCE = Mappers.getMapper(DeviceMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DataDeviceAddDto }
     */
    DataDeviceAddDto postVo2Dto(DevicePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link Device }
     */
    Device addDto2Entity(DataDeviceAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link Device }>
     */
    List<Device> addDtoList2Entity(List<DataDeviceAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DataDeviceModifyDto }
     */
    DataDeviceModifyDto putVo2Dto(DevicePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link Device }
     */
    Device modifyDto2Entity(DataDeviceModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataDeviceQueryDto }
     */
    DataDeviceQueryDto queryVo2Dto(DeviceQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DataDeviceViewDto }
     */
    DataDeviceViewDto entity2ViewDto(Device source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataDeviceViewDto }>
     */
    List<DataDeviceViewDto> entityList2ViewDtoList(List<Device> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link DeviceGetVo }
     */
    DeviceGetVo entity2Vo(Device source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link DeviceGetVo }>
     */
    List<DeviceGetVo> entityList2VoList(List<Device> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link DeviceGetVo }
     */
    DeviceGetVo viewDto2Vo(DataDeviceViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link DeviceGetVo }>
     */
    List<DeviceGetVo> viewDtoList2Vo(List<DataDeviceViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataDeviceViewDto }>
     */
    PageInfo<DataDeviceViewDto> entityPage2ViewPage(PageInfo<Device> source);
}
