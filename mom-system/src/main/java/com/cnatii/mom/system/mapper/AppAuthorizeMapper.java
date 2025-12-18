package com.cnatii.mom.system.mapper;

import com.cnatii.mom.common.system.dto.add.SystemAppAuthorizeAddDto;
import com.cnatii.mom.common.system.dto.modify.SystemAppAuthorizeModifyDto;
import com.cnatii.mom.common.system.dto.query.SystemAppAuthorizeQueryDto;
import com.cnatii.mom.common.system.dto.view.SystemAppAuthorizeViewDto;
import com.cnatii.mom.system.entity.AppAuthorize;
import com.cnatii.mom.system.vo.input.AppAuthorizePostVo;
import com.cnatii.mom.system.vo.input.AppAuthorizePutVo;
import com.cnatii.mom.system.vo.output.AppAuthorizeGetVo;
import com.cnatii.mom.system.vo.query.AppAuthorizeQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 应用授权 转换器
 * </p>
 *
 * @author csy
 * @since 2023-09-17
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface AppAuthorizeMapper {

    AppAuthorizeMapper INSTANCE = Mappers.getMapper(AppAuthorizeMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link SystemAppAuthorizeAddDto }
     */
    SystemAppAuthorizeAddDto postVo2Dto(AppAuthorizePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link AppAuthorize }
     */
    AppAuthorize addDto2Entity(SystemAppAuthorizeAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link AppAuthorize }>
     */
    List<AppAuthorize> addDtoList2Entity(List<SystemAppAuthorizeAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link SystemAppAuthorizeModifyDto }
     */
    SystemAppAuthorizeModifyDto putVo2Dto(AppAuthorizePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link AppAuthorize }
     */
    AppAuthorize modifyDto2Entity(SystemAppAuthorizeModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link SystemAppAuthorizeQueryDto }
     */
    SystemAppAuthorizeQueryDto queryVo2Dto(AppAuthorizeQueryVo source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link AppAuthorizeGetVo }
     */
    AppAuthorizeGetVo entity2Vo(AppAuthorize source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link AppAuthorizeGetVo }>
     */
    List<AppAuthorizeGetVo> entityList2VoList(List<AppAuthorize> source);


    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link AppAuthorizeGetVo }>
     */
    List<AppAuthorizeGetVo> viewDtoList2Vo(List<SystemAppAuthorizeViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link SystemAppAuthorizeViewDto }>
     */
    PageInfo<SystemAppAuthorizeViewDto> entityPage2ViewPage(PageInfo<AppAuthorize> source);

    /**
     * 将状态2 dto
     *
     * @param source 来源
     * @return {@link SystemAppAuthorizeModifyDto }
     */
    SystemAppAuthorizeModifyDto putStatus2Dto(AppAuthorize source);


    SystemAppAuthorizeViewDto entity2ViewDto(AppAuthorize source);


    AppAuthorizeGetVo viewDto2Vo(SystemAppAuthorizeViewDto source);
}
