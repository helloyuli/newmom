package com.cnatii.mom.account.mapper;

import com.cnatii.mom.common.account.dto.add.SimpleMenuAddDto;
import com.cnatii.mom.common.account.dto.modify.SimpleMenuModifyDto;
import com.cnatii.mom.common.account.dto.query.SimpleMenuQueryDto;
import com.cnatii.mom.common.account.dto.view.SimpleMenuViewDto;
import com.cnatii.mom.account.entity.SimpleMenu;
import com.cnatii.mom.account.vo.input.SimpleMenuPostVo;
import com.cnatii.mom.account.vo.input.SimpleMenuPutVo;
import com.cnatii.mom.account.vo.output.SimpleMenuGetVo;
import com.cnatii.mom.account.vo.query.SimpleMenuQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 快捷菜单表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-09-09
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SimpleMenuMapper {

        SimpleMenuMapper INSTANCE = Mappers.getMapper(SimpleMenuMapper.class);

        SimpleMenuAddDto postVo2Dto(SimpleMenuPostVo source);

    SimpleMenu addDto2Entity(SimpleMenuAddDto source);

    List<SimpleMenu> addDtoList2Entity(List<SimpleMenuAddDto> source);

        SimpleMenuModifyDto putVo2Dto(SimpleMenuPutVo source);
    SimpleMenu modifyDto2Entity(SimpleMenuModifyDto source);

        SimpleMenuQueryDto queryVo2Dto(SimpleMenuQueryVo source);

        SimpleMenuViewDto entity2ViewDto(SimpleMenu source);

    List<SimpleMenuViewDto> entityList2ViewDtoList(List<SimpleMenu> source);

        SimpleMenuGetVo entity2Vo(SimpleMenu source);

    List<SimpleMenuGetVo> entityList2VoList(List<SimpleMenu> source);

        SimpleMenuGetVo viewDto2Vo(SimpleMenuViewDto source);

    List<SimpleMenuGetVo> viewDtoList2Vo(List<SimpleMenuViewDto> source);

    PageInfo<SimpleMenuViewDto> entityPage2ViewPage(PageInfo<SimpleMenu> source);
}
