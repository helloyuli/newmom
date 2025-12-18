package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.ModelConfirmAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelConfirmModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelConfirmQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelConfirmViewDto;
import com.cnatii.mom.pdm.entity.ModelConfirm;
import com.cnatii.mom.pdm.vo.input.ModelConfirmPostVo;
import com.cnatii.mom.pdm.vo.input.ModelConfirmPutVo;
import com.cnatii.mom.pdm.vo.output.ModelConfirmGetVo;
import com.cnatii.mom.pdm.vo.query.ModelConfirmQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式确认状态 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-06-27
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelConfirmMapper {

    ModelConfirmMapper INSTANCE = Mappers.getMapper(ModelConfirmMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelConfirmAddDto }
     */
    ModelConfirmAddDto postVo2Dto(ModelConfirmPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelConfirm }
     */
    ModelConfirm addDto2Entity(ModelConfirmAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelConfirm }>
     */
    List<ModelConfirm> addDtoList2Entity(List<ModelConfirmAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelConfirmModifyDto }
     */
    ModelConfirmModifyDto putVo2Dto(ModelConfirmPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelConfirm }
     */
    ModelConfirm modifyDto2Entity(ModelConfirmModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelConfirmQueryDto }
     */
    ModelConfirmQueryDto queryVo2Dto(ModelConfirmQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ModelConfirmViewDto }
     */
    ModelConfirmViewDto entity2ViewDto(ModelConfirm source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelConfirmViewDto }>
     */
    List<ModelConfirmViewDto> entityList2ViewDtoList(List<ModelConfirm> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelConfirmGetVo }
     */
    ModelConfirmGetVo entity2Vo(ModelConfirm source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelConfirmGetVo }>
     */
    List<ModelConfirmGetVo> entityList2VoList(List<ModelConfirm> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ModelConfirmGetVo }
     */
    ModelConfirmGetVo viewDto2Vo(ModelConfirmViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelConfirmGetVo }>
     */
    List<ModelConfirmGetVo> viewDtoList2Vo(List<ModelConfirmViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelConfirmViewDto }>
     */
    PageInfo<ModelConfirmViewDto> entityPage2ViewPage(PageInfo<ModelConfirm> source);
}
