package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.PreAttendeeTemplateAddDto;
import com.cnatii.mom.common.product.dto.modify.PreAttendeeTemplateModifyDto;
import com.cnatii.mom.common.product.dto.query.PreAttendeeTemplateQueryDto;
import com.cnatii.mom.common.product.dto.view.PreAttendeeTemplateViewDto;
import com.cnatii.mom.product.entity.PreAttendeeTemplate;
import com.cnatii.mom.product.vo.input.PreAttendeeTemplatePostVo;
import com.cnatii.mom.product.vo.input.PreAttendeeTemplatePutVo;
import com.cnatii.mom.product.vo.output.PreAttendeeTemplateGetVo;
import com.cnatii.mom.product.vo.query.PreAttendeeTemplateQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 产前会议-参会人员模板表 转换器
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface PreAttendeeTemplateMapper {


    PreAttendeeTemplateMapper INSTANCE = Mappers.getMapper(PreAttendeeTemplateMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link PreAttendeeTemplateAddDto }
     */
    PreAttendeeTemplateAddDto postVo2Dto(PreAttendeeTemplatePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link PreAttendeeTemplate }
     */
    PreAttendeeTemplate addDto2Entity(PreAttendeeTemplateAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link PreAttendeeTemplate }>
     */
    List<PreAttendeeTemplate> addDtoList2Entity(List<PreAttendeeTemplateAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link PreAttendeeTemplateModifyDto }
     */
    PreAttendeeTemplateModifyDto putVo2Dto(PreAttendeeTemplatePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link PreAttendeeTemplate }
     */
    PreAttendeeTemplate modifyDto2Entity(PreAttendeeTemplateModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link PreAttendeeTemplateQueryDto }
     */
    PreAttendeeTemplateQueryDto queryVo2Dto(PreAttendeeTemplateQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link PreAttendeeTemplateViewDto }
     */
    PreAttendeeTemplateViewDto entity2ViewDto(PreAttendeeTemplate source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link PreAttendeeTemplateViewDto }>
     */
    List<PreAttendeeTemplateViewDto> entityList2ViewDtoList(List<PreAttendeeTemplate> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link PreAttendeeTemplateGetVo }
     */
    PreAttendeeTemplateGetVo entity2Vo(PreAttendeeTemplate source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link PreAttendeeTemplateGetVo }>
     */
    List<PreAttendeeTemplateGetVo> entityList2VoList(List<PreAttendeeTemplate> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link PreAttendeeTemplateGetVo }
     */
    PreAttendeeTemplateGetVo viewDto2Vo(PreAttendeeTemplateViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link PreAttendeeTemplateGetVo }>
     */
    List<PreAttendeeTemplateGetVo> viewDtoList2Vo(List<PreAttendeeTemplateViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link PreAttendeeTemplateViewDto }>
     */
    PageInfo<PreAttendeeTemplateViewDto> entityPage2ViewPage(PageInfo<PreAttendeeTemplate> source);
}
