package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.ModelSizeGroupAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSizeGroupModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSizeGroupQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSizeGroupViewDto;
import com.cnatii.mom.pdm.entity.ModelSizeGroup;
import com.cnatii.mom.pdm.vo.input.ModelSizeGroupPostVo;
import com.cnatii.mom.pdm.vo.input.ModelSizeGroupPutVo;
import com.cnatii.mom.pdm.vo.output.ModelSizeGroupGetVo;
import com.cnatii.mom.pdm.vo.query.ModelSizeGroupQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式尺寸表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelSizeGroupMapper {

    ModelSizeGroupMapper INSTANCE = Mappers.getMapper(ModelSizeGroupMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelSizeGroupAddDto }
     */
    ModelSizeGroupAddDto postVo2Dto(ModelSizeGroupPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelSizeGroup }
     */
    ModelSizeGroup addDto2Entity(ModelSizeGroupAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSizeGroup }>
     */
    List<ModelSizeGroup> addDtoList2Entity(List<ModelSizeGroupAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelSizeGroupModifyDto }
     */
    ModelSizeGroupModifyDto putVo2Dto(ModelSizeGroupPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelSizeGroup }
     */
    ModelSizeGroup modifyDto2Entity(ModelSizeGroupModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelSizeGroupQueryDto }
     */
    ModelSizeGroupQueryDto queryVo2Dto(ModelSizeGroupQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ModelSizeGroupViewDto }
     */
    ModelSizeGroupViewDto entity2ViewDto(ModelSizeGroup source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSizeGroupViewDto }>
     */
    List<ModelSizeGroupViewDto> entityList2ViewDtoList(List<ModelSizeGroup> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelSizeGroupGetVo }
     */
    ModelSizeGroupGetVo entity2Vo(ModelSizeGroup source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSizeGroupGetVo }>
     */
    List<ModelSizeGroupGetVo> entityList2VoList(List<ModelSizeGroup> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ModelSizeGroupGetVo }
     */
    ModelSizeGroupGetVo viewDto2Vo(ModelSizeGroupViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSizeGroupGetVo }>
     */
    List<ModelSizeGroupGetVo> viewDtoList2Vo(List<ModelSizeGroupViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelSizeGroupViewDto }>
     */
    PageInfo<ModelSizeGroupViewDto> entityPage2ViewPage(PageInfo<ModelSizeGroup> source);
}
