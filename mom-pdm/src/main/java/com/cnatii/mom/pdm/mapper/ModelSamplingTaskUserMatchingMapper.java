package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskUserMatchingAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskUserMatchingModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskUserMatchingQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskUserMatchingViewDto;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskUserMatching;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskUserMatchingPostVo;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskUserMatchingPutVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskUserMatchingGetVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskUserMatchingQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 打版任务用户匹配表 转换器
 * </p>
 *
 * @author lfh
 * @since 2025-11-10
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelSamplingTaskUserMatchingMapper {


    ModelSamplingTaskUserMatchingMapper INSTANCE = Mappers.getMapper(ModelSamplingTaskUserMatchingMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskUserMatchingAddDto }
     */
    ModelSamplingTaskUserMatchingAddDto postVo2Dto(ModelSamplingTaskUserMatchingPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskUserMatching }
     */
    ModelSamplingTaskUserMatching addDto2Entity(ModelSamplingTaskUserMatchingAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTaskUserMatching }>
     */
    List<ModelSamplingTaskUserMatching> addDtoList2Entity(List<ModelSamplingTaskUserMatchingAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskUserMatchingModifyDto }
     */
    ModelSamplingTaskUserMatchingModifyDto putVo2Dto(ModelSamplingTaskUserMatchingPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskUserMatching }
     */
    ModelSamplingTaskUserMatching modifyDto2Entity(ModelSamplingTaskUserMatchingModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskUserMatchingQueryDto }
     */
    ModelSamplingTaskUserMatchingQueryDto queryVo2Dto(ModelSamplingTaskUserMatchingQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskUserMatchingViewDto }
     */
    ModelSamplingTaskUserMatchingViewDto entity2ViewDto(ModelSamplingTaskUserMatching source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTaskUserMatchingViewDto }>
     */
    List<ModelSamplingTaskUserMatchingViewDto> entityList2ViewDtoList(List<ModelSamplingTaskUserMatching> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskUserMatchingGetVo }
     */
    ModelSamplingTaskUserMatchingGetVo entity2Vo(ModelSamplingTaskUserMatching source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTaskUserMatchingGetVo }>
     */
    List<ModelSamplingTaskUserMatchingGetVo> entityList2VoList(List<ModelSamplingTaskUserMatching> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskUserMatchingGetVo }
     */
    ModelSamplingTaskUserMatchingGetVo viewDto2Vo(ModelSamplingTaskUserMatchingViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTaskUserMatchingGetVo }>
     */
    List<ModelSamplingTaskUserMatchingGetVo> viewDtoList2Vo(List<ModelSamplingTaskUserMatchingViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelSamplingTaskUserMatchingViewDto }>
     */
    PageInfo<ModelSamplingTaskUserMatchingViewDto> entityPage2ViewPage(PageInfo<ModelSamplingTaskUserMatching> source);
}
