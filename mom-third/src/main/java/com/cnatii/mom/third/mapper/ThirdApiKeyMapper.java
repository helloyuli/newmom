package com.cnatii.mom.third.mapper;

import com.cnatii.mom.common.third.dto.add.ThirdApiKeyAddDto;
import com.cnatii.mom.common.third.dto.modify.ThirdApiKeyModifyDto;
import com.cnatii.mom.common.third.dto.query.ThirdApiKeyQueryDto;
import com.cnatii.mom.common.third.dto.view.ThirdApiKeyViewDto;
import com.cnatii.mom.third.entity.ThirdApiKey;
import com.cnatii.mom.third.vo.input.ThirdApiKeyPostVo;
import com.cnatii.mom.third.vo.input.ThirdApiKeyPutVo;
import com.cnatii.mom.third.vo.output.ThirdApiKeyGetVo;
import com.cnatii.mom.third.vo.query.ThirdApiKeyQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 三方API密钥表 转换器
 * </p>
 *
 * @author WangY
 * @since 2025-01-07
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ThirdApiKeyMapper {

    ThirdApiKeyMapper INSTANCE = Mappers.getMapper(ThirdApiKeyMapper.class);

    ThirdApiKeyAddDto postVo2Dto(ThirdApiKeyPostVo source);

    ThirdApiKey addDto2Entity(ThirdApiKeyAddDto source);

    List<ThirdApiKey> addDtoList2Entity(List<ThirdApiKeyAddDto> source);

    ThirdApiKeyModifyDto putVo2Dto(ThirdApiKeyPutVo source);

    ThirdApiKey modifyDto2Entity(ThirdApiKeyModifyDto source);

    ThirdApiKeyQueryDto queryVo2Dto(ThirdApiKeyQueryVo source);

    ThirdApiKeyViewDto entity2ViewDto(ThirdApiKey source);

    List<ThirdApiKeyViewDto> entityList2ViewDtoList(List<ThirdApiKey> source);

    ThirdApiKeyGetVo entity2Vo(ThirdApiKey source);

    List<ThirdApiKeyGetVo> entityList2VoList(List<ThirdApiKey> source);

    ThirdApiKeyGetVo viewDto2Vo(ThirdApiKeyViewDto source);

    List<ThirdApiKeyGetVo> viewDtoList2Vo(List<ThirdApiKeyViewDto> source);

    PageInfo<ThirdApiKeyViewDto> entityPage2ViewPage(PageInfo<ThirdApiKey> source);
}
