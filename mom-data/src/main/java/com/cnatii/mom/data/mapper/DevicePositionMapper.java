package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.DataDevicePositionAddDto;
import com.cnatii.mom.common.data.dto.modify.DataDevicePositionModifyDto;
import com.cnatii.mom.common.data.dto.query.DataDevicePositionQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDevicePositionViewDto;
import com.cnatii.mom.data.entity.DevicePosition;
import com.cnatii.mom.data.vo.input.DevicePositionPostVo;
import com.cnatii.mom.data.vo.input.DevicePositionPutVo;
import com.cnatii.mom.data.vo.output.DevicePositionGetVo;
import com.cnatii.mom.data.vo.query.DevicePositionQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 设备位置表 转换器
 * </p>
 *
 * @author csy
 * @since 2023-10-07
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface DevicePositionMapper {

    DevicePositionMapper INSTANCE = Mappers.getMapper(DevicePositionMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DataDevicePositionAddDto }
     */
    DataDevicePositionAddDto postVo2Dto(DevicePositionPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link DevicePosition }
     */
    DevicePosition addDto2Entity(DataDevicePositionAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link DevicePosition }>
     */
    List<DevicePosition> addDtoList2Entity(List<DataDevicePositionAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DataDevicePositionModifyDto }
     */
    DataDevicePositionModifyDto putVo2Dto(DevicePositionPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link DevicePosition }
     */
    DevicePosition modifyDto2Entity(DataDevicePositionModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataDevicePositionQueryDto }
     */
    DataDevicePositionQueryDto queryVo2Dto(DevicePositionQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DataDevicePositionViewDto }
     */
    DataDevicePositionViewDto entity2ViewDto(DevicePosition source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataDevicePositionViewDto }>
     */
    List<DataDevicePositionViewDto> entityList2ViewDtoList(List<DevicePosition> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link DevicePositionGetVo }
     */
    DevicePositionGetVo entity2Vo(DevicePosition source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link DevicePositionGetVo }>
     */
    List<DevicePositionGetVo> entityList2VoList(List<DevicePosition> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link DevicePositionGetVo }
     */
    DevicePositionGetVo viewDto2Vo(DataDevicePositionViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link DevicePositionGetVo }>
     */
    List<DevicePositionGetVo> viewDtoList2Vo(List<DataDevicePositionViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataDevicePositionViewDto }>
     */
    PageInfo<DataDevicePositionViewDto> entityPage2ViewPage(PageInfo<DevicePosition> source);
}
