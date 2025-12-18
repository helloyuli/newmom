package com.cnatii.mom.lower.mapper;

import com.cnatii.mom.common.lower.dto.add.LowerCodePageButtonAddDto;
import com.cnatii.mom.common.lower.dto.modify.LowerCodePageButtonModifyDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodePageButtonQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodePageButtonViewDto;
import com.cnatii.mom.lower.entity.CodePageButton;
import com.cnatii.mom.lower.vo.input.LowerCodePageButtonPostVo;
import com.cnatii.mom.lower.vo.input.LowerCodePageButtonPutVo;
import com.cnatii.mom.lower.vo.output.LowerCodePageButtonGetVo;
import com.cnatii.mom.lower.vo.query.LowerCodePageButtonQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 页面按钮表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface LowerCodePageButtonMapper {

    LowerCodePageButtonMapper INSTANCE = Mappers.getMapper(LowerCodePageButtonMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link LowerCodePageButtonAddDto }
     */
    LowerCodePageButtonAddDto postVo2Dto(LowerCodePageButtonPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link CodePageButton }
     */
    CodePageButton addDto2Entity(LowerCodePageButtonAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link CodePageButton }>
     */
    List<CodePageButton> addDtoList2Entity(List<LowerCodePageButtonAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link LowerCodePageButtonModifyDto }
     */
    LowerCodePageButtonModifyDto putVo2Dto(LowerCodePageButtonPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link CodePageButton }
     */
    CodePageButton modifyDto2Entity(LowerCodePageButtonModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link LowerCodePageButtonQueryDto }
     */
    LowerCodePageButtonQueryDto queryVo2Dto(LowerCodePageButtonQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link LowerCodePageButtonViewDto }
     */
    LowerCodePageButtonViewDto entity2ViewDto(CodePageButton source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link LowerCodePageButtonGetVo }
     */
    LowerCodePageButtonGetVo entity2Vo(CodePageButton source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link LowerCodePageButtonViewDto }>
     */
    List<LowerCodePageButtonViewDto> entityList2ViewDtoList(List<CodePageButton> source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link LowerCodePageButtonGetVo }>
     */
    List<LowerCodePageButtonGetVo> entityList2VoList(List<CodePageButton> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link LowerCodePageButtonGetVo }
     */
    LowerCodePageButtonGetVo viewDto2Vo(LowerCodePageButtonViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link LowerCodePageButtonGetVo }>
     */
    List<LowerCodePageButtonGetVo> viewDtoList2Vo(List<LowerCodePageButtonViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link LowerCodePageButtonViewDto }>
     */
    PageInfo<LowerCodePageButtonViewDto> entityPage2ViewPage(PageInfo<CodePageButton> source);
}
