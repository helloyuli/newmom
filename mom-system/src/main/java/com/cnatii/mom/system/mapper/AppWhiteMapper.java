package com.cnatii.mom.system.mapper;

import com.cnatii.mom.common.system.dto.add.SystemAppWhiteAddDto;
import com.cnatii.mom.common.system.dto.modify.SystemAppWhiteModifyDto;
import com.cnatii.mom.common.system.dto.query.SystemAppWhiteQueryDto;
import com.cnatii.mom.common.system.dto.view.SystemAppWhiteViewDto;
import com.cnatii.mom.system.entity.AppWhite;
import com.cnatii.mom.system.vo.input.AppWhitePostVo;
import com.cnatii.mom.system.vo.input.AppWhitePutVo;
import com.cnatii.mom.system.vo.output.AppWhiteGetVo;
import com.cnatii.mom.system.vo.query.AppWhiteQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 应用接口白名单 转换器
 * </p>
 *
 * @author csy
 * @since 2023-09-20
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface AppWhiteMapper {

    AppWhiteMapper INSTANCE = Mappers.getMapper(AppWhiteMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link SystemAppWhiteAddDto }
     */
    SystemAppWhiteAddDto postVo2Dto(AppWhitePostVo source);

    /**
     * vo2后dto批
     *
     * @param sources 来源
     * @return {@link List }<{@link SystemAppWhiteAddDto }>
     */
    List<SystemAppWhiteAddDto> postVo2DtoBatch(List<AppWhitePostVo> sources);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link AppWhite }
     */
    AppWhite addDto2Entity(SystemAppWhiteAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link AppWhite }>
     */
    List<AppWhite> addDtoList2Entity(List<SystemAppWhiteAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link SystemAppWhiteModifyDto }
     */
    SystemAppWhiteModifyDto putVo2Dto(AppWhitePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link AppWhite }
     */
    AppWhite modifyDto2Entity(SystemAppWhiteModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link SystemAppWhiteQueryDto }
     */
    SystemAppWhiteQueryDto queryVo2Dto(AppWhiteQueryVo source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link AppWhiteGetVo }
     */
    AppWhiteGetVo entity2Vo(AppWhite source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link AppWhiteGetVo }>
     */
    List<AppWhiteGetVo> entityList2VoList(List<AppWhite> source);


    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link AppWhiteGetVo }>
     */
    List<AppWhiteGetVo> viewDtoList2Vo(List<SystemAppWhiteViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link SystemAppWhiteViewDto }>
     */
    PageInfo<SystemAppWhiteViewDto> entityPage2ViewPage(PageInfo<AppWhite> source);
}
