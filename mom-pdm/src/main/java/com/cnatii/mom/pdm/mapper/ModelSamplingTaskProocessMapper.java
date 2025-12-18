package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskProocessAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskProocessModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskProocessQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskProocessViewDto;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskProocess;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskProocessPostVo;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskProocessPutVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskProocessGetVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskProocessQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式打样任务流程配置表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelSamplingTaskProocessMapper {

    ModelSamplingTaskProocessMapper INSTANCE = Mappers.getMapper(ModelSamplingTaskProocessMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskProocessAddDto }
     */
    ModelSamplingTaskProocessAddDto postVo2Dto(ModelSamplingTaskProocessPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskProocess }
     */
    ModelSamplingTaskProocess addDto2Entity(ModelSamplingTaskProocessAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTaskProocess }>
     */
    List<ModelSamplingTaskProocess> addDtoList2Entity(List<ModelSamplingTaskProocessAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskProocessModifyDto }
     */
    ModelSamplingTaskProocessModifyDto putVo2Dto(ModelSamplingTaskProocessPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskProocess }
     */
    ModelSamplingTaskProocess modifyDto2Entity(ModelSamplingTaskProocessModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskProocessQueryDto }
     */
    ModelSamplingTaskProocessQueryDto queryVo2Dto(ModelSamplingTaskProocessQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskProocessViewDto }
     */
    ModelSamplingTaskProocessViewDto entity2ViewDto(ModelSamplingTaskProocess source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTaskProocessViewDto }>
     */
    List<ModelSamplingTaskProocessViewDto> entityList2ViewDtoList(List<ModelSamplingTaskProocess> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskProocessGetVo }
     */
    ModelSamplingTaskProocessGetVo entity2Vo(ModelSamplingTaskProocess source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTaskProocessGetVo }>
     */
    List<ModelSamplingTaskProocessGetVo> entityList2VoList(List<ModelSamplingTaskProocess> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskProocessGetVo }
     */
    ModelSamplingTaskProocessGetVo viewDto2Vo(ModelSamplingTaskProocessViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTaskProocessGetVo }>
     */
    List<ModelSamplingTaskProocessGetVo> viewDtoList2Vo(List<ModelSamplingTaskProocessViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelSamplingTaskProocessViewDto }>
     */
    PageInfo<ModelSamplingTaskProocessViewDto> entityPage2ViewPage(PageInfo<ModelSamplingTaskProocess> source);

    List<ModelSamplingTaskProocess> putVoList2Entity(List<ModelSamplingTaskProocessPutVo> source);

    /**
     * putVoList转换dtoList
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTaskProocessModifyDto }>
     */
    List<ModelSamplingTaskProocessModifyDto> putVoList2Dto(List<ModelSamplingTaskProocessPutVo> source);

    /**
     * modifyDtoList转换实体
     * @param source
     * @return
     */
    List<ModelSamplingTaskProocess> modifyDtoList2Entity(List<ModelSamplingTaskProocessModifyDto> source);


    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelSamplingTaskProocessViewDto }>
     */
    PageInfo<ModelSamplingTaskProocessGetVo> viewDtoPage2GetPage(PageInfo<ModelSamplingTaskProocessViewDto> source);
}
