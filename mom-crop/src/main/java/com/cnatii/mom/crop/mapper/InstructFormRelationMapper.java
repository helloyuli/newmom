package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.InstructFormRelationAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormRelationModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormRelationQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormRelationViewDto;
import com.cnatii.mom.crop.entity.InstructFormRelation;
import com.cnatii.mom.crop.vo.input.InstructFormRelationPostVo;
import com.cnatii.mom.crop.vo.input.InstructFormRelationPutVo;
import com.cnatii.mom.crop.vo.output.InstructFormRelationGetVo;
import com.cnatii.mom.crop.vo.query.InstructFormRelationQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 裁剪床次报工记录表 转换器
 * </p>
 *
 * @author liyang
 * @since 2023-10-30
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface InstructFormRelationMapper {

    InstructFormRelationMapper INSTANCE = Mappers.getMapper(InstructFormRelationMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link InstructFormRelationAddDto }
     */
    InstructFormRelationAddDto postVo2Dto(InstructFormRelationPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link InstructFormRelation }
     */
    InstructFormRelation addDto2Entity(InstructFormRelationAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormRelation }>
     */
    List<InstructFormRelation> addDtoList2Entity(List<InstructFormRelationAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link InstructFormRelationModifyDto }
     */
    InstructFormRelationModifyDto putVo2Dto(InstructFormRelationPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link InstructFormRelation }
     */
    InstructFormRelation modifyDto2Entity(InstructFormRelationModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link InstructFormRelationQueryDto }
     */
    InstructFormRelationQueryDto queryVo2Dto(InstructFormRelationQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link InstructFormRelationViewDto }
     */
    InstructFormRelationViewDto entity2ViewDto(InstructFormRelation source);

    /**
     * 实体列表转换viewDto
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormRelationViewDto }>
     */
    List<InstructFormRelationViewDto> entityList2ViewDtoList(List<InstructFormRelation> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link InstructFormRelationGetVo }
     */
    InstructFormRelationGetVo entity2Vo(InstructFormRelation source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormRelationGetVo }>
     */
    List<InstructFormRelationGetVo> entityList2VoList(List<InstructFormRelation> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link InstructFormRelationGetVo }
     */
    InstructFormRelationGetVo viewDto2Vo(InstructFormRelationViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormRelationGetVo }>
     */
    List<InstructFormRelationGetVo> viewDtoList2Vo(List<InstructFormRelationViewDto> source);

    /**
     * 实体page转换viewDto page
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link InstructFormRelationViewDto }>
     */
    PageInfo<InstructFormRelationViewDto> entityPage2ViewPage(PageInfo<InstructFormRelation> source);
}
