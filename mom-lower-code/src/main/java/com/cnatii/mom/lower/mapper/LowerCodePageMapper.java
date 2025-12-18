package com.cnatii.mom.lower.mapper;

import com.cnatii.mom.common.lower.dto.add.LowerCodePageAddDto;
import com.cnatii.mom.common.lower.dto.modify.LowerCodePageModifyDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodePageQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodePageViewDto;
import com.cnatii.mom.lower.entity.CodePage;
import com.cnatii.mom.lower.vo.input.LowerCodePagePostVo;
import com.cnatii.mom.lower.vo.input.LowerCodePagePutVo;
import com.cnatii.mom.lower.vo.output.LowerCodePageGetVo;
import com.cnatii.mom.lower.vo.query.LowerCodePageQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 页面表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface LowerCodePageMapper {

    LowerCodePageMapper INSTANCE = Mappers.getMapper(LowerCodePageMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link LowerCodePageAddDto }
     */
    LowerCodePageAddDto postVo2Dto(LowerCodePagePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link CodePage }
     */
    CodePage addDto2Entity(LowerCodePageAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link CodePage }>
     */
    List<CodePage> addDtoList2Entity(List<LowerCodePageAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link LowerCodePageModifyDto }
     */
    LowerCodePageModifyDto putVo2Dto(LowerCodePagePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link CodePage }
     */
    CodePage modifyDto2Entity(LowerCodePageModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link LowerCodePageQueryDto }
     */
    LowerCodePageQueryDto queryVo2Dto(LowerCodePageQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link LowerCodePageViewDto }
     */
    LowerCodePageViewDto entity2ViewDto(CodePage source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link LowerCodePageViewDto }>
     */
    List<LowerCodePageViewDto> entityList2ViewDtoList(List<CodePage> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link LowerCodePageGetVo }
     */
    LowerCodePageGetVo viewDto2Vo(LowerCodePageViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link LowerCodePageGetVo }>
     */
    List<LowerCodePageGetVo> viewDtoList2Vo(List<LowerCodePageViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link LowerCodePageViewDto }>
     */
    PageInfo<LowerCodePageViewDto> entityPage2ViewPage(PageInfo<CodePage> source);
}
