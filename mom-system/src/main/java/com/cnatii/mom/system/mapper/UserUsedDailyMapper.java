package com.cnatii.mom.system.mapper;

import com.cnatii.mom.common.system.dto.add.UserUsedDailyAddDto;
import com.cnatii.mom.common.system.dto.query.UserUsedDailyQueryDto;
import com.cnatii.mom.common.system.dto.view.UserUsedDailyViewDto;
import com.cnatii.mom.system.entity.UserUsedDaily;
import com.cnatii.mom.system.vo.output.UserUsedDailyGetVo;
import com.cnatii.mom.system.vo.query.UserUsedDailyQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 转换器
 * </p>
 *
 * @author zhuangwj
 * @since 2024-09-10
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface UserUsedDailyMapper {

    UserUsedDailyMapper INSTANCE = Mappers.getMapper(UserUsedDailyMapper.class);

    UserUsedDaily addDto2Entity(UserUsedDailyAddDto source);

    List<UserUsedDaily> addDtoList2Entity(List<UserUsedDailyAddDto> source);

    UserUsedDailyQueryDto queryVo2Dto(UserUsedDailyQueryVo source);

    UserUsedDailyViewDto entity2ViewDto(UserUsedDaily source);

    List<UserUsedDailyViewDto> entityList2ViewDtoList(List<UserUsedDaily> source);

    UserUsedDailyGetVo entity2Vo(UserUsedDaily source);

    List<UserUsedDailyGetVo> entityList2VoList(List<UserUsedDaily> source);

    UserUsedDailyGetVo viewDto2Vo(UserUsedDailyViewDto source);

    List<UserUsedDailyGetVo> viewDtoList2Vo(List<UserUsedDailyViewDto> source);

    PageInfo<UserUsedDailyViewDto> entityPage2ViewPage(PageInfo<UserUsedDaily> source);
}
