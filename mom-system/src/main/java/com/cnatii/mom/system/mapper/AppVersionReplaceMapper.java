package com.cnatii.mom.system.mapper;

import com.cnatii.mom.common.system.dto.add.AppVersionReplaceAddDto;
import com.cnatii.mom.common.system.dto.modify.AppVersionReplaceModifyDto;
import com.cnatii.mom.common.system.dto.query.AppVersionReplaceQueryDto;
import com.cnatii.mom.common.system.dto.view.AppVersionReplaceViewDto;
import com.cnatii.mom.system.entity.*;
import com.cnatii.mom.system.vo.input.AppVersionReplacePostVo;
import com.cnatii.mom.system.vo.input.AppVersionReplacePutVo;
import com.cnatii.mom.system.vo.output.AppVersionReplaceGetVo;
import com.cnatii.mom.system.vo.query.AppVersionReplaceQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 应用版本更新表 转换器
 * </p>
 *
 * @author hcy
 * @since 2023-10-25
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface AppVersionReplaceMapper {

    AppVersionReplaceMapper INSTANCE = Mappers.getMapper(AppVersionReplaceMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link AppVersionReplaceAddDto }
     */
    AppVersionReplaceAddDto postVo2Dto(AppVersionReplacePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link AppVersionReplace }
     */
    AppVersionReplace addDto2Entity(AppVersionReplaceAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link AppVersionReplace }>
     */
    List<AppVersionReplace> addDtoList2Entity(List<AppVersionReplaceAddDto> source);


    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link AppVersionReplace }
     */
    AppVersionReplace modifyDto2Entity(AppVersionReplaceModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link AppVersionReplaceQueryDto }
     */
    AppVersionReplaceQueryDto queryVo2Dto(AppVersionReplaceQueryVo source);


    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link AppVersionReplaceGetVo }
     */
    AppVersionReplaceGetVo entity2Vo(AppVersionReplace source);


    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link AppVersionReplaceViewDto }>
     */
    PageInfo<AppVersionReplaceViewDto> entityPage2ViewPage(PageInfo<AppVersionReplace> source);
}
