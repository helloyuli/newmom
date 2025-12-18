package com.cnatii.mom.system.mapper;

import com.cnatii.mom.common.system.dto.add.MessageAddDto;
import com.cnatii.mom.common.system.dto.modify.MessageModifyDto;
import com.cnatii.mom.common.system.dto.query.MessageQueryDto;
import com.cnatii.mom.common.system.dto.view.MessageViewDto;
import com.cnatii.mom.system.entity.Message;
import com.cnatii.mom.system.vo.input.MessagePostVo;
import com.cnatii.mom.system.vo.input.MessagePutVo;
import com.cnatii.mom.system.vo.output.MessageGetVo;
import com.cnatii.mom.system.vo.query.MessageQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 消息通知表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-06-26
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MessageMapper {

    MessageMapper INSTANCE = Mappers.getMapper(MessageMapper.class);

    MessageAddDto postVo2Dto(MessagePostVo source);

    Message addDto2Entity(MessageAddDto source);

    List<Message> addDtoList2Entity(List<MessageAddDto> source);

    MessageModifyDto putVo2Dto(MessagePutVo source);

    Message modifyDto2Entity(MessageModifyDto source);

    MessageQueryDto queryVo2Dto(MessageQueryVo source);

    MessageViewDto entity2ViewDto(Message source);

    List<MessageViewDto> entityList2ViewDtoList(List<Message> source);

    MessageGetVo entity2Vo(Message source);

    List<MessageGetVo> entityList2VoList(List<Message> source);

    MessageGetVo viewDto2Vo(MessageViewDto source);

    List<MessageGetVo> viewDtoList2Vo(List<MessageViewDto> source);

    List<Message> viewDtoList2Entity(List<MessageViewDto> source);

    PageInfo<MessageViewDto> entityPage2ViewPage(PageInfo<Message> source);
}
