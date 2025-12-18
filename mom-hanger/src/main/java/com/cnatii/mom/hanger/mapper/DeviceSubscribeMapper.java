package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.DeviceSubscribeAddDto;
import com.cnatii.mom.common.hanger.dto.modify.DeviceSubscribeModifyDto;
import com.cnatii.mom.common.hanger.dto.query.DeviceSubscribeQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DeviceSubscribeViewDto;
import com.cnatii.mom.hanger.entity.DeviceSubscribe;
import com.cnatii.mom.hanger.vo.input.DeviceSubscribePostVo;
import com.cnatii.mom.hanger.vo.input.DeviceSubscribePutVo;
import com.cnatii.mom.hanger.vo.output.DeviceSubscribeGetVo;
import com.cnatii.mom.hanger.vo.query.DeviceSubscribeQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 设备订阅表 转换器
 * </p>
 *
 * @author csy
 * @since 2023-12-07
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface DeviceSubscribeMapper {

    DeviceSubscribeMapper INSTANCE = Mappers.getMapper(DeviceSubscribeMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DeviceSubscribeAddDto }
     */
    DeviceSubscribeAddDto postVo2Dto(DeviceSubscribePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link DeviceSubscribe }
     */
    DeviceSubscribe addDto2Entity(DeviceSubscribeAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link DeviceSubscribe }>
     */
    List<DeviceSubscribe> addDtoList2Entity(List<DeviceSubscribeAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DeviceSubscribeModifyDto }
     */
    DeviceSubscribeModifyDto putVo2Dto(DeviceSubscribePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link DeviceSubscribe }
     */
    DeviceSubscribe modifyDto2Entity(DeviceSubscribeModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DeviceSubscribeQueryDto }
     */
    DeviceSubscribeQueryDto queryVo2Dto(DeviceSubscribeQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DeviceSubscribeViewDto }
     */
    DeviceSubscribeViewDto entity2ViewDto(DeviceSubscribe source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DeviceSubscribeViewDto }>
     */
    List<DeviceSubscribeViewDto> entityList2ViewDtoList(List<DeviceSubscribe> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link DeviceSubscribeGetVo }
     */
    DeviceSubscribeGetVo entity2Vo(DeviceSubscribe source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link DeviceSubscribeGetVo }>
     */
    List<DeviceSubscribeGetVo> entityList2VoList(List<DeviceSubscribe> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link DeviceSubscribeGetVo }
     */
    DeviceSubscribeGetVo viewDto2Vo(DeviceSubscribeViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link DeviceSubscribeGetVo }>
     */
    List<DeviceSubscribeGetVo> viewDtoList2Vo(List<DeviceSubscribeViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DeviceSubscribeViewDto }>
     */
    PageInfo<DeviceSubscribeViewDto> entityPage2ViewPage(PageInfo<DeviceSubscribe> source);
}
