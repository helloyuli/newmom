package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ModelAnalysisDispatchProcessPersonAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisDispatchProcessPersonModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisDispatchProcessPersonQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisDispatchProcessPersonViewDto;
import com.cnatii.mom.product.entity.ModelAnalysisDispatchProcessPerson;
import com.cnatii.mom.product.vo.input.ModelAnalysisDispatchProcessPersonPostVo;
import com.cnatii.mom.product.vo.input.ModelAnalysisDispatchProcessPersonPutVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisDispatchProcessPersonGetVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisDispatchProcessPersonQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 工序派工员工表 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-07-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelAnalysisDispatchProcessPersonMapper {


    ModelAnalysisDispatchProcessPersonMapper INSTANCE = Mappers.getMapper(ModelAnalysisDispatchProcessPersonMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelAnalysisDispatchProcessPersonAddDto }
     */
    ModelAnalysisDispatchProcessPersonAddDto postVo2Dto(ModelAnalysisDispatchProcessPersonPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelAnalysisDispatchProcessPerson }
     */
    ModelAnalysisDispatchProcessPerson addDto2Entity(ModelAnalysisDispatchProcessPersonAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelAnalysisDispatchProcessPerson }>
     */
    List<ModelAnalysisDispatchProcessPerson> addDtoList2Entity(List<ModelAnalysisDispatchProcessPersonAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelAnalysisDispatchProcessPersonModifyDto }
     */
    ModelAnalysisDispatchProcessPersonModifyDto putVo2Dto(ModelAnalysisDispatchProcessPersonPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelAnalysisDispatchProcessPerson }
     */
    ModelAnalysisDispatchProcessPerson modifyDto2Entity(ModelAnalysisDispatchProcessPersonModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelAnalysisDispatchProcessPersonQueryDto }
     */
    ModelAnalysisDispatchProcessPersonQueryDto queryVo2Dto(ModelAnalysisDispatchProcessPersonQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link ModelAnalysisDispatchProcessPersonViewDto }
     */
    ModelAnalysisDispatchProcessPersonViewDto entity2ViewDto(ModelAnalysisDispatchProcessPerson source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelAnalysisDispatchProcessPersonViewDto }>
     */
    List<ModelAnalysisDispatchProcessPersonViewDto> entityList2ViewDtoList(List<ModelAnalysisDispatchProcessPerson> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelAnalysisDispatchProcessPersonGetVo }
     */
    ModelAnalysisDispatchProcessPersonGetVo entity2Vo(ModelAnalysisDispatchProcessPerson source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelAnalysisDispatchProcessPersonGetVo }>
     */
    List<ModelAnalysisDispatchProcessPersonGetVo> entityList2VoList(List<ModelAnalysisDispatchProcessPerson> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link ModelAnalysisDispatchProcessPersonGetVo }
     */
    ModelAnalysisDispatchProcessPersonGetVo viewDto2Vo(ModelAnalysisDispatchProcessPersonViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelAnalysisDispatchProcessPersonGetVo }>
     */
    List<ModelAnalysisDispatchProcessPersonGetVo> viewDtoList2Vo(List<ModelAnalysisDispatchProcessPersonViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelAnalysisDispatchProcessPersonViewDto }>
     */
    PageInfo<ModelAnalysisDispatchProcessPersonViewDto> entityPage2ViewPage(PageInfo<ModelAnalysisDispatchProcessPerson> source);
}
