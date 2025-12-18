package com.cnatii.mom.account.mapper;

import com.cnatii.mom.account.entity.Menu;
import com.cnatii.mom.account.vo.input.MenuBatchPostVo;
import com.cnatii.mom.account.vo.input.MenuModifyStoreyPostVo;
import com.cnatii.mom.account.vo.input.MenuPostVo;
import com.cnatii.mom.account.vo.input.MenuPutVo;
import com.cnatii.mom.account.vo.output.MenuGetVo;
import com.cnatii.mom.account.vo.output.MenuVo;
import com.cnatii.mom.account.vo.query.MenuQueryVo;
import com.cnatii.mom.common.account.dto.add.AccountMenuAddDto;
import com.cnatii.mom.common.account.dto.gmom.AccountFunctionMenuMapViewDto;
import com.cnatii.mom.common.account.dto.gmom.AccountFunctionViewDto;
import com.cnatii.mom.common.account.dto.modify.AccountMenuModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountMenuQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountMenuViewDto;
import com.cnatii.mom.common.system.dto.view.SystemFunctionMenuMapViewDto;
import com.cnatii.mom.common.system.dto.view.SystemFunctionViewDto;
import com.github.pagehelper.PageInfo;
import jakarta.validation.Valid;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 菜单表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-11
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MenuMapper {

    MenuMapper INSTANCE = Mappers.getMapper(MenuMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link AccountMenuAddDto }
     */
    AccountMenuAddDto postVo2Dto(MenuPostVo source);

    /**
     * 批postVo转换dto
     *
     * @param source 来源
     * @return {@link AccountMenuAddDto }
     */
    AccountMenuAddDto batchPostVo2Dto(MenuBatchPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link Menu }
     */
    Menu addDto2Entity(AccountMenuAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link Menu }>
     */
    List<Menu> addDtoList2Entity(List<AccountMenuAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link AccountMenuModifyDto }
     */
    AccountMenuModifyDto putVo2Dto(MenuPutVo source);

    /**
     * 楼层vo2 dto
     *
     * @param source 来源
     * @return {@link AccountMenuModifyDto }
     */
    AccountMenuModifyDto storeyVo2Dto(@Valid MenuModifyStoreyPostVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link Menu }
     */
    Menu modifyDto2Entity(AccountMenuModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link AccountMenuQueryDto }
     */
    AccountMenuQueryDto queryVo2Dto(MenuQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link AccountMenuViewDto }
     */
    AccountMenuViewDto entity2ViewDto(Menu source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     */
    List<AccountFunctionMenuMapViewDto> systemFunctionMenuMapList2AccountViewDtoList(List<SystemFunctionMenuMapViewDto> source);
    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     */
    List<SystemFunctionMenuMapViewDto> accountFunctionMenuMapList2SystemViewDtoList(List<AccountFunctionMenuMapViewDto> source);



    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     */
    List<AccountFunctionViewDto> systemFunctionList2AccountViewDtoList(List<SystemFunctionViewDto> source);
    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     */
    List<SystemFunctionViewDto> accountFunctionList2SystemViewDtoList(List<AccountFunctionViewDto> source);


    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link AccountMenuViewDto }>
     */
    List<AccountMenuViewDto> entityList2ViewDtoList(List<Menu> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link MenuGetVo }
     */
    MenuGetVo entity2Vo(Menu source);

    /**
     * 实体对象转换成VO对象
     *
     * @param source 来源
     * @return {@link MenuGetVo }
     */
    List<MenuVo> entityListToVoList(List<Menu> source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MenuGetVo }>
     */
    List<MenuGetVo> entityList2VoList(List<Menu> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link MenuGetVo }
     */
    MenuGetVo viewDto2Vo(AccountMenuViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MenuGetVo }>
     */
    @Mapping(target = "menuType", expression = "java(menuType == null ? null : String.valueOf(menuType))")
    List<MenuGetVo> viewDtoList2Vo(List<AccountMenuViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link AccountMenuViewDto }>
     */
    PageInfo<AccountMenuViewDto> entityPage2ViewPage(PageInfo<Menu> source);

    List<Menu> viewDtoList2EntityList(List<AccountMenuViewDto> source);
}
