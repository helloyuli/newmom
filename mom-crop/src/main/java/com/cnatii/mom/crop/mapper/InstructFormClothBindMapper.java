package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.InstructFormClothBindAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormClothBindModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormClothBindQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormClothBindViewDto;
import com.cnatii.mom.crop.entity.InstructFormClothBind;
import com.cnatii.mom.crop.vo.input.InstructFormClothBindPostVo;
import com.cnatii.mom.crop.vo.input.InstructFormClothBindPutVo;
import com.cnatii.mom.crop.vo.output.InstructFormClothBindGetVo;
import com.cnatii.mom.crop.vo.query.InstructFormClothBindQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 菲票打印卷包绑定表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-03-23
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface InstructFormClothBindMapper {

    InstructFormClothBindMapper INSTANCE = Mappers.getMapper(InstructFormClothBindMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link InstructFormClothBindAddDto }
     */
    InstructFormClothBindAddDto postVo2Dto(InstructFormClothBindPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link InstructFormClothBind }
     */
    InstructFormClothBind addDto2Entity(InstructFormClothBindAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormClothBind }>
     */
    List<InstructFormClothBind> addDtoList2Entity(List<InstructFormClothBindAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link InstructFormClothBindModifyDto }
     */
    InstructFormClothBindModifyDto putVo2Dto(InstructFormClothBindPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link InstructFormClothBind }
     */
    InstructFormClothBind modifyDto2Entity(InstructFormClothBindModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link InstructFormClothBindQueryDto }
     */
    InstructFormClothBindQueryDto queryVo2Dto(InstructFormClothBindQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link InstructFormClothBindViewDto }
     */
    InstructFormClothBindViewDto entity2ViewDto(InstructFormClothBind source);

    /**
     * 实体列表转换viewDto
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormClothBindViewDto }>
     */
    List<InstructFormClothBindViewDto> entityList2ViewDtoList(List<InstructFormClothBind> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link InstructFormClothBindGetVo }
     */
    InstructFormClothBindGetVo entity2Vo(InstructFormClothBind source);

    /**
     * 实体列表转换vo
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormClothBindGetVo }>
     */
    List<InstructFormClothBindGetVo> entityList2VoList(List<InstructFormClothBind> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link InstructFormClothBindGetVo }
     */
    InstructFormClothBindGetVo viewDto2Vo(InstructFormClothBindViewDto source);

    /**
     * viewDto列表转换vo
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormClothBindGetVo }>
     */
    List<InstructFormClothBindGetVo> viewDtoList2Vo(List<InstructFormClothBindViewDto> source);

    /**
     * entityPage转换viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link InstructFormClothBindViewDto }>
     */
    PageInfo<InstructFormClothBindViewDto> entityPage2ViewPage(PageInfo<InstructFormClothBind> source);

    /**
     * postListVo转换ListDto
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormClothBindAddDto }>
     */
    List<InstructFormClothBindAddDto> postListVo2ListDto(List<InstructFormClothBindPostVo> source);
}
