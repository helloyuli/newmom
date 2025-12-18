package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.report.dto.view.DeliveryStatisticViewDto;
import com.cnatii.mom.report.entity.DeliveryStatistic;
import com.cnatii.mom.report.vo.output.DeliveryStatisticGetVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 报工记录表 转换器
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-25
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface DeliveryStatisticMapper {

    DeliveryStatisticMapper INSTANCE = Mappers.getMapper(DeliveryStatisticMapper.class);


    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link DeliveryStatisticGetVo }>
     */
    List<DeliveryStatisticGetVo> viewDtoList2Vo(List<DeliveryStatisticViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DeliveryStatisticViewDto }>
     */
    PageInfo<DeliveryStatisticViewDto> entityPage2ViewPage(PageInfo<DeliveryStatistic> source);
}
