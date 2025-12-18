package com.cnatii.mom.hanger.mapper;


import com.cnatii.mom.common.hanger.dto.add.CarrierLogAddDto;
import com.cnatii.mom.common.hanger.dto.modify.CarrierLogModifyDto;
import com.cnatii.mom.common.hanger.dto.query.CarrierLogQueryDto;
import com.cnatii.mom.common.hanger.dto.view.CarrierLogViewDto;
import com.cnatii.mom.hanger.entity.CarrierLog;
import com.cnatii.mom.hanger.vo.input.CarrierLogPostVo;
import com.cnatii.mom.hanger.vo.input.CarrierLogPutVo;
import com.cnatii.mom.hanger.vo.output.CarrierLogGetVo;
import com.cnatii.mom.hanger.vo.output.CarrierLogVo;
import com.cnatii.mom.hanger.vo.query.CarrierLogQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 吊挂衣架流水表信息 转换器
 * </p>
 *
 * @author liyang
 * @since 2023-11-29
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface CarrierLogMapper {

    CarrierLogMapper INSTANCE = Mappers.getMapper(CarrierLogMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link CarrierLogAddDto }
     */
    CarrierLogAddDto postVo2Dto(CarrierLogPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link CarrierLog }
     */
    CarrierLog addDto2Entity(CarrierLogAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link CarrierLog }>
     */
    List<CarrierLog> addDtoList2Entity(List<CarrierLogAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link CarrierLogModifyDto }
     */
    CarrierLogModifyDto putVo2Dto(CarrierLogPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link CarrierLog }
     */
    CarrierLog modifyDto2Entity(CarrierLogModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link CarrierLogQueryDto }
     */
    CarrierLogQueryDto queryVo2Dto(CarrierLogQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link CarrierLogViewDto }
     */
    CarrierLogViewDto entity2ViewDto(CarrierLog source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link CarrierLogViewDto }>
     */
    List<CarrierLogViewDto> entityList2ViewDtoList(List<CarrierLog> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link CarrierLogGetVo }
     */
    CarrierLogGetVo entity2Vo(CarrierLog source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link CarrierLogGetVo }>
     */
    List<CarrierLogGetVo> entityList2VoList(List<CarrierLog> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link CarrierLogGetVo }
     */
    CarrierLogGetVo viewDto2Vo(CarrierLogViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link CarrierLogGetVo }>
     */
    List<CarrierLogGetVo> viewDtoList2Vo(List<CarrierLogViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link CarrierLogViewDto }>
     */
    PageInfo<CarrierLogViewDto> entityPage2ViewPage(PageInfo<CarrierLog> source);
}
