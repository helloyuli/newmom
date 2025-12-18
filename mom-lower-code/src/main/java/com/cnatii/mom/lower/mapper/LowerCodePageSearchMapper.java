package com.cnatii.mom.lower.mapper;

import com.cnatii.mom.common.lower.dto.add.LowerCodePageSearchAddDto;
import com.cnatii.mom.common.lower.dto.modify.LowerCodePageSearchModifyDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodePageSearchQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodePageSearchViewDto;
import com.cnatii.mom.lower.entity.CodePageSearch;
import com.cnatii.mom.lower.vo.input.LowerCodePageSearchPostVo;
import com.cnatii.mom.lower.vo.input.LowerCodePageSearchPutVo;
import com.cnatii.mom.lower.vo.output.LowerCodePageSearchGetVo;
import com.cnatii.mom.lower.vo.query.LowerCodePageSearchQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 页面选项表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface LowerCodePageSearchMapper {

    LowerCodePageSearchMapper INSTANCE = Mappers.getMapper(LowerCodePageSearchMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link LowerCodePageSearchAddDto }
     */
    LowerCodePageSearchAddDto postVo2Dto(LowerCodePageSearchPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link CodePageSearch }
     */
    CodePageSearch addDto2Entity(LowerCodePageSearchAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link CodePageSearch }>
     */
    List<CodePageSearch> addDtoList2Entity(List<LowerCodePageSearchAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link LowerCodePageSearchModifyDto }
     */
    LowerCodePageSearchModifyDto putVo2Dto(LowerCodePageSearchPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link CodePageSearch }
     */
    CodePageSearch modifyDto2Entity(LowerCodePageSearchModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link LowerCodePageSearchQueryDto }
     */
    LowerCodePageSearchQueryDto queryVo2Dto(LowerCodePageSearchQueryVo source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link LowerCodePageSearchViewDto }>
     */
    List<LowerCodePageSearchViewDto> entityList2ViewDtoList(List<CodePageSearch> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link LowerCodePageSearchGetVo }
     */
    LowerCodePageSearchGetVo viewDto2Vo(LowerCodePageSearchViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link LowerCodePageSearchGetVo }>
     */
    List<LowerCodePageSearchGetVo> viewDtoList2Vo(List<LowerCodePageSearchViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link LowerCodePageSearchViewDto }>
     */
    PageInfo<LowerCodePageSearchViewDto> entityPage2ViewPage(PageInfo<CodePageSearch> source);
}
