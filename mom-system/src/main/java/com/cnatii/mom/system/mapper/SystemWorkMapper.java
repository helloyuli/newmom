package com.cnatii.mom.system.mapper;

import com.cnatii.mom.common.system.dto.view.SystemWorkViewDto;
import com.cnatii.mom.system.entity.SystemWork;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;


/**
 * <p>
 * 系统运行报表 转换器
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-29
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SystemWorkMapper {

    SystemWorkMapper INSTANCE = Mappers.getMapper(SystemWorkMapper.class);


    PageInfo<SystemWorkViewDto> entityPage2ViewPage(PageInfo<SystemWork> source);

    SystemWork view2EntityDto(SystemWorkViewDto source);

}
