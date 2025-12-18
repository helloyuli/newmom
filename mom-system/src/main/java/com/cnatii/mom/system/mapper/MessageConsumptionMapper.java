package com.cnatii.mom.system.mapper;

import com.cnatii.mom.common.system.dto.add.MessageConsumptionAddDto;
import com.cnatii.mom.common.system.dto.modify.MessageConsumptionModifyDto;
import com.cnatii.mom.common.system.dto.query.MessageConsumptionQueryDto;
import com.cnatii.mom.common.system.dto.view.MessageConsumptionViewDto;
import com.cnatii.mom.system.entity.MessageConsumption;
import com.cnatii.mom.system.vo.input.MessageConsumptionPostVo;
import com.cnatii.mom.system.vo.input.MessageConsumptionPutVo;
import com.cnatii.mom.system.vo.output.MessageConsumptionGetVo;
import com.cnatii.mom.system.vo.query.MessageConsumptionQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 消息消费表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-07-03
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MessageConsumptionMapper {

    MessageConsumptionMapper INSTANCE = Mappers.getMapper(MessageConsumptionMapper.class);

    MessageConsumptionAddDto postVo2Dto(MessageConsumptionPostVo source);

    MessageConsumption addDto2Entity(MessageConsumptionAddDto source);

    List<MessageConsumption> addDtoList2Entity(List<MessageConsumptionAddDto> source);

    MessageConsumptionModifyDto putVo2Dto(MessageConsumptionPutVo source);

    MessageConsumption modifyDto2Entity(MessageConsumptionModifyDto source);

    MessageConsumptionQueryDto queryVo2Dto(MessageConsumptionQueryVo source);

    MessageConsumptionViewDto entity2ViewDto(MessageConsumption source);

    List<MessageConsumptionViewDto> entityList2ViewDtoList(List<MessageConsumption> source);

    MessageConsumptionGetVo entity2Vo(MessageConsumption source);

    List<MessageConsumptionGetVo> entityList2VoList(List<MessageConsumption> source);

    MessageConsumptionGetVo viewDto2Vo(MessageConsumptionViewDto source);

    List<MessageConsumptionGetVo> viewDtoList2Vo(List<MessageConsumptionViewDto> source);

    PageInfo<MessageConsumptionViewDto> entityPage2ViewPage(PageInfo<MessageConsumption> source);
}
