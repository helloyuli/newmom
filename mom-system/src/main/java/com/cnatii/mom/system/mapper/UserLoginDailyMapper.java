package com.cnatii.mom.system.mapper;

import com.cnatii.mom.common.system.dto.query.UserLoginDailyQueryDto;
import com.cnatii.mom.common.system.dto.view.UserLoginDailyViewDto;
import com.cnatii.mom.system.entity.UserLoginDaily;
import com.cnatii.mom.system.vo.output.UserLoginDailyGetVo;
import com.cnatii.mom.system.vo.query.UserLoginDailyQueryVo;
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
 * @since 2024-12-20
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface UserLoginDailyMapper {

    UserLoginDailyMapper INSTANCE = Mappers.getMapper(UserLoginDailyMapper.class);

    UserLoginDailyQueryDto queryVo2Dto(UserLoginDailyQueryVo source);

    UserLoginDailyViewDto entity2ViewDto(UserLoginDaily source);

    List<UserLoginDailyViewDto> entityList2ViewDtoList(List<UserLoginDaily> source);

    UserLoginDailyGetVo entity2Vo(UserLoginDaily source);

    List<UserLoginDailyGetVo> entityList2VoList(List<UserLoginDaily> source);

    UserLoginDailyGetVo viewDto2Vo(UserLoginDailyViewDto source);

    List<UserLoginDailyGetVo> viewDtoList2Vo(List<UserLoginDailyViewDto> source);

    PageInfo<UserLoginDailyViewDto> entityPage2ViewPage(PageInfo<UserLoginDaily> source);
}
