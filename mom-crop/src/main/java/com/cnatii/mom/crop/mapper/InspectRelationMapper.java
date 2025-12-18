package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.InspectRelationAddDto;
import com.cnatii.mom.common.crop.dto.modify.InspectRelationModifyDto;
import com.cnatii.mom.common.crop.dto.query.InspectRelationQueryDto;
import com.cnatii.mom.common.crop.dto.view.InspectRelationViewDto;
import com.cnatii.mom.crop.entity.InspectRelation;
import com.cnatii.mom.crop.vo.input.InspectRelationPostVo;
import com.cnatii.mom.crop.vo.input.InspectRelationPutVo;
import com.cnatii.mom.crop.vo.output.InspectRelationGetVo;
import com.cnatii.mom.crop.vo.query.InspectRelationQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 裁剪检验关联表 转换器
 * </p>
 *
 * @author liyang
 * @since 2023-10-28
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface InspectRelationMapper {

    InspectRelationMapper INSTANCE = Mappers.getMapper(InspectRelationMapper.class);


    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link InspectRelationAddDto }
     */
    InspectRelationAddDto postVo2Dto(InspectRelationPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link InspectRelation }
     */
    InspectRelation addDto2Entity(InspectRelationAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link InspectRelation }>
     */
    List<InspectRelation> addDtoList2Entity(List<InspectRelationAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link InspectRelationModifyDto }
     */
    InspectRelationModifyDto putVo2Dto(InspectRelationPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link InspectRelation }
     */
    InspectRelation modifyDto2Entity(InspectRelationModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link InspectRelationQueryDto }
     */
    InspectRelationQueryDto queryVo2Dto(InspectRelationQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link InspectRelationViewDto }
     */
    InspectRelationViewDto entity2ViewDto(InspectRelation source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link InspectRelationViewDto }>
     */
    List<InspectRelationViewDto> entityList2ViewDtoList(List<InspectRelation> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link InspectRelationGetVo }
     */
    InspectRelationGetVo entity2Vo(InspectRelation source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InspectRelationGetVo }>
     */
    List<InspectRelationGetVo> entityList2VoList(List<InspectRelation> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link InspectRelationGetVo }
     */
    InspectRelationGetVo viewDto2Vo(InspectRelationViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InspectRelationGetVo }>
     */
    List<InspectRelationGetVo> viewDtoList2Vo(List<InspectRelationViewDto> source);

    /**
     * 实体page转viewpage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link InspectRelationViewDto }>
     */
    PageInfo<InspectRelationViewDto> entityPage2ViewPage(PageInfo<InspectRelation> source);
}
