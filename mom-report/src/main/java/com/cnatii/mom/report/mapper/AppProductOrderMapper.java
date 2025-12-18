package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.report.dto.query.AppProductOrderQueryDto;
import com.cnatii.mom.common.report.dto.view.AppDayProductionDetailViewDto;
import com.cnatii.mom.common.report.dto.view.AppDayProductionViewDto;
import com.cnatii.mom.common.report.dto.view.AppProductOrderViewDto;
import com.cnatii.mom.report.vo.output.AppDayProductionDetailGetVo;
import com.cnatii.mom.report.vo.output.AppDayProductionGetVo;
import com.cnatii.mom.report.vo.output.AppProductOrderGetVo;
import com.cnatii.mom.report.vo.query.AppProductOrderQueryVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 在产订单类转换mapper
 *
 * @author WangY
 * @date 2024/04/25
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface AppProductOrderMapper {

    AppProductOrderMapper INSTANCE = Mappers.getMapper(AppProductOrderMapper.class);


    /**
     * queryVo转换dto
     *
     * @param queryVo 查询vo
     * @return {@link AppProductOrderQueryDto }
     */
    AppProductOrderQueryDto queryVo2Dto(AppProductOrderQueryVo queryVo);

    /**
     * 查看dto列表2获取列表
     *
     * @param source 来源
     * @return {@link List }<{@link AppProductOrderGetVo }>
     */
    List<AppProductOrderGetVo> viewDtoList2GetList(List<AppProductOrderViewDto> source);

    /**
     * 日视图dto列表2获取列表
     *
     * @param source 来源
     * @return {@link List }<{@link AppDayProductionGetVo }>
     */
    List<AppDayProductionGetVo> dayViewDtoList2GetList(List<AppDayProductionViewDto> source);

    List<AppDayProductionDetailGetVo> detailViewDtoList2GetList(List<AppDayProductionDetailViewDto> source);
}
