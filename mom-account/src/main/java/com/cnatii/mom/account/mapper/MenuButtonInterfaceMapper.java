package com.cnatii.mom.account.mapper;

import com.cnatii.mom.account.entity.MenuButtonInterface;
import com.cnatii.mom.account.vo.input.MenuButtonInterfacePostVo;
import com.cnatii.mom.account.vo.input.MenuButtonInterfacePutVo;
import com.cnatii.mom.account.vo.output.MenuButtonInterfaceGetVo;
import com.cnatii.mom.account.vo.query.MenuButtonInterfaceQueryVo;
import com.cnatii.mom.common.account.dto.add.MenuButtonInterfaceAddDto;
import com.cnatii.mom.common.account.dto.modify.MenuButtonInterfaceModifyDto;
import com.cnatii.mom.common.account.dto.query.MenuButtonInterfaceQueryDto;
import com.cnatii.mom.common.account.dto.view.MenuButtonInterfaceViewDto;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 菜单按钮接口表转换器接口，使用MapStruct实现对象之间的映射。
 * 该接口定义了不同对象之间的转换方法，包括从视图对象到数据传输对象（DTO）、从DTO到实体对象（Entity）等的转换。
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MenuButtonInterfaceMapper {
    /**
     * 转换器实例
     */
    MenuButtonInterfaceMapper INSTANCE = Mappers.getMapper(MenuButtonInterfaceMapper.class);

    /**
     * 将输入视图对象MenuButtonInterfacePostVo转换为添加数据传输对象MenuButtonInterfaceAddDto。
     *
     * @param source 输入视图对象
     * @return 转换后的添加数据传输对象
     */
    MenuButtonInterfaceAddDto postVo2Dto(MenuButtonInterfacePostVo source);

    /**
     * 将添加数据传输对象MenuButtonInterfaceAddDto转换为实体对象MenuButtonInterface。
     *
     * @param source 添加数据传输对象
     * @return 转换后的实体对象
     */
    MenuButtonInterface addDto2Entity(MenuButtonInterfaceAddDto source);

    /**
     * 将添加数据传输对象列表List<MenuButtonInterfaceAddDto>转换为实体对象列表List<MenuButtonInterface>。
     *
     * @param source 添加数据传输对象列表
     * @return 转换后的实体对象列表
     */
    List<MenuButtonInterface> addDtoList2Entity(List<MenuButtonInterfaceAddDto> source);

    /**
     * 将更新视图对象MenuButtonInterfacePutVo转换为更新数据传输对象MenuButtonInterfaceModifyDto。
     *
     * @param source 更新视图对象
     * @return 转换后的更新数据传输对象
     */
    MenuButtonInterfaceModifyDto putVo2Dto(MenuButtonInterfacePutVo source);

    /**
     * 将更新数据传输对象MenuButtonInterfaceModifyDto转换为实体对象MenuButtonInterface。
     *
     * @param source 更新数据传输对象
     * @return 转换后的实体对象
     */
    MenuButtonInterface modifyDto2Entity(MenuButtonInterfaceModifyDto source);

    /**
     * 将查询视图对象MenuButtonInterfaceQueryVo转换为查询数据传输对象MenuButtonInterfaceQueryDto。
     *
     * @param source 查询视图对象
     * @return 转换后的查询数据传输对象
     */
    MenuButtonInterfaceQueryDto queryVo2Dto(MenuButtonInterfaceQueryVo source);

    /**
     * 将实体对象MenuButtonInterface转换为视图数据传输对象MenuButtonInterfaceViewDto。
     *
     * @param source 实体对象
     * @return 转换后的视图数据传输对象
     */
    MenuButtonInterfaceViewDto entity2ViewDto(MenuButtonInterface source);

    /**
     *
     *
     * @param source 实体对象
     * @return 转换后的视图数据传输对象
     */
    MenuButtonInterface ViewDto2entity( MenuButtonInterfaceViewDto source);

    /**
     * 将实体对象列表List<MenuButtonInterface>转换为视图数据传输对象列表List<MenuButtonInterfaceViewDto>。
     *
     * @param source 实体对象列表
     * @return 转换后的视图数据传输对象列表
     */
    List<MenuButtonInterfaceViewDto> entityList2ViewDtoList(List<MenuButtonInterface> source);

    /**
     * 将实体对象MenuButtonInterface转换为获取视图对象MenuButtonInterfaceGetVo。
     *
     * @param source 实体对象
     * @return 转换后的获取视图对象
     */
    MenuButtonInterfaceGetVo entity2Vo(MenuButtonInterface source);

    /**
     * 将实体对象列表List<MenuButtonInterface>转换为获取视图对象列表List<MenuButtonInterfaceGetVo>。
     *
     * @param source 实体对象列表
     * @return 转换后的获取视图对象列表
     */
    List<MenuButtonInterfaceGetVo> entityList2VoList(List<MenuButtonInterface> source);

    /**
     * 将视图数据传输对象MenuButtonInterfaceViewDto转换为获取视图对象MenuButtonInterfaceGetVo。
     *
     * @param source 视图数据传输对象
     * @return 转换后的获取视图对象
     */
    MenuButtonInterfaceGetVo viewDto2Vo(MenuButtonInterfaceViewDto source);

    /**
     * 将视图数据传输对象列表List<MenuButtonInterfaceViewDto>转换为获取视图对象列表List<MenuButtonInterfaceGetVo>。
     *
     * @param source 视图数据传输对象列表
     * @return 转换后的获取视图对象列表
     */
    List<MenuButtonInterfaceGetVo> viewDtoList2Vo(List<MenuButtonInterfaceViewDto> source);

    /**
     * 将实体对象分页信息PageInfo<MenuButtonInterface>转换为视图对象分页信息PageInfo<MenuButtonInterfaceViewDto>。
     *
     * @param source 实体对象分页信息
     * @return 转换后的视图对象分页信息
     */
    PageInfo<MenuButtonInterfaceViewDto> entityPage2ViewPage(PageInfo<MenuButtonInterface> source);
}
