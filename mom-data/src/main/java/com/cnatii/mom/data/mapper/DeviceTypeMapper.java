package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.DataDeviceTypeAddDto;
import com.cnatii.mom.common.data.dto.modify.DataDeviceTypeModifyDto;
import com.cnatii.mom.common.data.dto.query.DataDeviceTypeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDeviceTypeViewDto;
import com.cnatii.mom.data.entity.DeviceType;
import com.cnatii.mom.data.vo.input.DeviceTypePostVo;
import com.cnatii.mom.data.vo.input.DeviceTypePutVo;
import com.cnatii.mom.data.vo.output.DeviceTypeGetVo;
import com.cnatii.mom.data.vo.query.DeviceTypeQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 设备类型表 转换器
 * </p>
 *
 * @author csy
 * @since 2023-10-07
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface DeviceTypeMapper {

    DeviceTypeMapper INSTANCE = Mappers.getMapper(DeviceTypeMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DataDeviceTypeAddDto }
     */
    DataDeviceTypeAddDto postVo2Dto(DeviceTypePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link DeviceType }
     */
    DeviceType addDto2Entity(DataDeviceTypeAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link DeviceType }>
     */
    List<DeviceType> addDtoList2Entity(List<DataDeviceTypeAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DataDeviceTypeModifyDto }
     */
    DataDeviceTypeModifyDto putVo2Dto(DeviceTypePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link DeviceType }
     */
    DeviceType modifyDto2Entity(DataDeviceTypeModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataDeviceTypeQueryDto }
     */
    DataDeviceTypeQueryDto queryVo2Dto(DeviceTypeQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DataDeviceTypeViewDto }
     */
    DataDeviceTypeViewDto entity2ViewDto(DeviceType source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataDeviceTypeViewDto }>
     */
    List<DataDeviceTypeViewDto> entityList2ViewDtoList(List<DeviceType> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link DeviceTypeGetVo }
     */
    DeviceTypeGetVo entity2Vo(DeviceType source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link DeviceTypeGetVo }>
     */
    List<DeviceTypeGetVo> entityList2VoList(List<DeviceType> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link DeviceTypeGetVo }
     */
    DeviceTypeGetVo viewDto2Vo(DataDeviceTypeViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link DeviceTypeGetVo }>
     */
    List<DeviceTypeGetVo> viewDtoList2Vo(List<DataDeviceTypeViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataDeviceTypeViewDto }>
     */
    PageInfo<DataDeviceTypeViewDto> entityPage2ViewPage(PageInfo<DeviceType> source);
}
