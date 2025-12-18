package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.InstructSpreaderDetailClothAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructSpreaderDetailClothModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructSpreaderDetailClothQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructSpreaderDetailClothViewDto;
import com.cnatii.mom.crop.entity.InstructSpreaderDetailCloth;
import com.cnatii.mom.crop.vo.input.InstructSpreaderDetailClothPostVo;
import com.cnatii.mom.crop.vo.input.InstructSpreaderDetailClothPutVo;
import com.cnatii.mom.crop.vo.output.InstructSpreaderDetailClothGetVo;
import com.cnatii.mom.crop.vo.query.InstructSpreaderDetailClothQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 拉布记录卷包明细表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-01-25
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface InstructSpreaderDetailClothMapper {

    InstructSpreaderDetailClothMapper INSTANCE = Mappers.getMapper(InstructSpreaderDetailClothMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link InstructSpreaderDetailClothAddDto }
     */
    InstructSpreaderDetailClothAddDto postVo2Dto(InstructSpreaderDetailClothPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link InstructSpreaderDetailCloth }
     */
    InstructSpreaderDetailCloth addDto2Entity(InstructSpreaderDetailClothAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link InstructSpreaderDetailCloth }>
     */
    List<InstructSpreaderDetailCloth> addDtoList2Entity(List<InstructSpreaderDetailClothAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link InstructSpreaderDetailClothModifyDto }
     */
    InstructSpreaderDetailClothModifyDto putVo2Dto(InstructSpreaderDetailClothPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link InstructSpreaderDetailCloth }
     */
    InstructSpreaderDetailCloth modifyDto2Entity(InstructSpreaderDetailClothModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link InstructSpreaderDetailClothQueryDto }
     */
    InstructSpreaderDetailClothQueryDto queryVo2Dto(InstructSpreaderDetailClothQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link InstructSpreaderDetailClothViewDto }
     */
    InstructSpreaderDetailClothViewDto entity2ViewDto(InstructSpreaderDetailCloth source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructSpreaderDetailClothViewDto }>
     */
    List<InstructSpreaderDetailClothViewDto> entityList2ViewDtoList(List<InstructSpreaderDetailCloth> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link InstructSpreaderDetailClothGetVo }
     */
    InstructSpreaderDetailClothGetVo entity2Vo(InstructSpreaderDetailCloth source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructSpreaderDetailClothGetVo }>
     */
    List<InstructSpreaderDetailClothGetVo> entityList2VoList(List<InstructSpreaderDetailCloth> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link InstructSpreaderDetailClothGetVo }
     */
    InstructSpreaderDetailClothGetVo viewDto2Vo(InstructSpreaderDetailClothViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructSpreaderDetailClothGetVo }>
     */
    List<InstructSpreaderDetailClothGetVo> viewDtoList2Vo(List<InstructSpreaderDetailClothViewDto> source);

    /**
     * 实体page转换viewpage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link InstructSpreaderDetailClothViewDto }>
     */
    PageInfo<InstructSpreaderDetailClothViewDto> entityPage2ViewPage(PageInfo<InstructSpreaderDetailCloth> source);

    /**
     * postVo列表转换dto列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructSpreaderDetailClothAddDto }>
     */
    List<InstructSpreaderDetailClothAddDto> postListVo2ListDto(List<InstructSpreaderDetailClothPostVo> source);
}
