package com.cnatii.mom.account.mapper;

import com.cnatii.mom.account.vo.input.EasyPoiMenuButtonVo;
import com.cnatii.mom.common.account.dto.add.MenuButtonAddDto;
import com.cnatii.mom.common.account.dto.modify.MenuButtonModifyDto;
import com.cnatii.mom.common.account.dto.query.MenuButtonQueryDto;
import com.cnatii.mom.common.account.dto.view.MenuButtonViewDto;
import com.cnatii.mom.account.entity.MenuButton;
import com.cnatii.mom.account.vo.input.MenuButtonPostVo;
import com.cnatii.mom.account.vo.input.MenuButtonPutVo;
import com.cnatii.mom.account.vo.output.MenuButtonGetVo;
import com.cnatii.mom.account.vo.query.MenuButtonQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 菜单按钮表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-03-07
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MenuButtonMapper {

    MenuButtonMapper INSTANCE = Mappers.getMapper(MenuButtonMapper.class);

    /**
     * postvo2dto
     *
     * @param source 来源
     * @return {@link MenuButtonAddDto }
     */
    MenuButtonAddDto postVo2Dto(MenuButtonPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link MenuButton }
     */
    MenuButton addDto2Entity(MenuButtonAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link MenuButton }
     */
    List<MenuButton> addDtoList2Entity(List<MenuButtonAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link MenuButtonModifyDto }
     */
    MenuButtonModifyDto putVo2Dto(MenuButtonPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link MenuButton }
     */
    MenuButton modifyDto2Entity(MenuButtonModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link MenuButtonQueryDto }
     */
    MenuButtonQueryDto queryVo2Dto(MenuButtonQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link MenuButtonViewDto }
     */
    MenuButtonViewDto entity2ViewDto(MenuButton source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link MenuButtonViewDto }
     */
    MenuButton ViewDto2entity(MenuButtonViewDto source);
    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link MenuButtonViewDto }
     */
    MenuButton PoiDto2entity(EasyPoiMenuButtonVo source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link MenuButtonViewDto }>
     */
    List<MenuButtonViewDto> entityList2ViewDtoList(List<MenuButton> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link MenuButtonGetVo }
     */
    MenuButtonGetVo entity2Vo(MenuButton source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MenuButtonGetVo }>
     */
    List<MenuButtonGetVo> entityList2VoList(List<MenuButton> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link MenuButtonGetVo }
     */
    MenuButtonGetVo viewDto2Vo(MenuButtonViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MenuButtonGetVo }>
     */
    List<MenuButtonGetVo> viewDtoList2Vo(List<MenuButtonViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link MenuButtonViewDto }>
     */
    PageInfo<MenuButtonViewDto> entityPage2ViewPage(PageInfo<MenuButton> source);

    List<MenuButton> viewDtoList2EntityList(List<MenuButtonViewDto> source);

}
