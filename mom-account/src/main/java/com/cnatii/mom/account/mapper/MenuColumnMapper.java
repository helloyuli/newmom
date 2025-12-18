package com.cnatii.mom.account.mapper;

import com.cnatii.mom.account.entity.MenuColumn;
import com.cnatii.mom.account.vo.input.MenuColumnPostVo;
import com.cnatii.mom.account.vo.input.MenuColumnPutVo;
import com.cnatii.mom.account.vo.output.MenuColumnGetVo;
import com.cnatii.mom.account.vo.query.MenuColumnQueryVo;
import com.cnatii.mom.common.account.dto.add.MenuColumnAddDto;
import com.cnatii.mom.common.account.dto.modify.MenuColumnModifyDto;
import com.cnatii.mom.common.account.dto.query.MenuColumnQueryDto;
import com.cnatii.mom.common.account.dto.view.MenuColumnViewDto;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 菜单显示列表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-03-07
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MenuColumnMapper {

    MenuColumnMapper INSTANCE = Mappers.getMapper(MenuColumnMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link MenuColumnAddDto }
     */
    MenuColumnAddDto postVo2Dto(MenuColumnPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link MenuColumn }
     */
    MenuColumn addDto2Entity(MenuColumnAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link MenuColumn }>
     */
    List<MenuColumn> addDtoList2Entity(List<MenuColumnAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link MenuColumnModifyDto }
     */
    MenuColumnModifyDto putVo2Dto(MenuColumnPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link MenuColumn }
     */
    MenuColumn modifyDto2Entity(MenuColumnModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link MenuColumnQueryDto }
     */
    MenuColumnQueryDto queryVo2Dto(MenuColumnQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link MenuColumnViewDto }
     */
    MenuColumnViewDto entity2ViewDto(MenuColumn source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link MenuColumnViewDto }>
     */
    List<MenuColumnViewDto> entityList2ViewDtoList(List<MenuColumn> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link MenuColumnGetVo }
     */
    MenuColumnGetVo entity2Vo(MenuColumn source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MenuColumnGetVo }>
     */
    List<MenuColumnGetVo> entityList2VoList(List<MenuColumn> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link MenuColumnGetVo }
     */
    MenuColumnGetVo viewDto2Vo(MenuColumnViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MenuColumnGetVo }>
     */
    List<MenuColumnGetVo> viewDtoList2Vo(List<MenuColumnViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link MenuColumnViewDto }>
     */
    PageInfo<MenuColumnViewDto> entityPage2ViewPage(PageInfo<MenuColumn> source);

    List<MenuColumn> viewDtoList2EntityList(List<MenuColumnViewDto> source);
}
