package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.InstructBindAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructBindModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructBindQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructBindViewDto;
import com.cnatii.mom.crop.entity.InstructBind;
import com.cnatii.mom.crop.vo.input.InstructBindNewPostVo;
import com.cnatii.mom.crop.vo.input.InstructBindPostVo;
import com.cnatii.mom.crop.vo.input.InstructBindPutVo;
import com.cnatii.mom.crop.vo.output.InstructBindGetVo;
import com.cnatii.mom.crop.vo.query.InstructBindQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 裁剪拉布菲票B布种绑定记录 转换器
 * </p>
 *
 * @author fyname
 * @since 2023-12-11
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface InstructBindMapper {

    InstructBindMapper INSTANCE = Mappers.getMapper(InstructBindMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link InstructBindAddDto }
     */
    InstructBindAddDto postVo2Dto(InstructBindPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link InstructBind }
     */
    InstructBind addDto2Entity(InstructBindAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link InstructBind }>
     */
    List<InstructBind> addDtoList2Entity(List<InstructBindAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link InstructBindModifyDto }
     */
    InstructBindModifyDto putVo2Dto(InstructBindPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link InstructBind }
     */
    InstructBind modifyDto2Entity(InstructBindModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link InstructBindQueryDto }
     */
    InstructBindQueryDto queryVo2Dto(InstructBindQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link InstructBindViewDto }
     */
    InstructBindViewDto entity2ViewDto(InstructBind source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructBindViewDto }>
     */
    List<InstructBindViewDto> entityList2ViewDtoList(List<InstructBind> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link InstructBindGetVo }
     */
    InstructBindGetVo entity2Vo(InstructBind source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructBindGetVo }>
     */
    List<InstructBindGetVo> entityList2VoList(List<InstructBind> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link InstructBindGetVo }
     */
    InstructBindGetVo viewDto2Vo(InstructBindViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructBindGetVo }>
     */
    List<InstructBindGetVo> viewDtoList2Vo(List<InstructBindViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link InstructBindViewDto }>
     */
    PageInfo<InstructBindViewDto> entityPage2ViewPage(PageInfo<InstructBind> source);

    InstructBindAddDto postNewVo2Dto(InstructBindNewPostVo postInstructBindVo);

}
