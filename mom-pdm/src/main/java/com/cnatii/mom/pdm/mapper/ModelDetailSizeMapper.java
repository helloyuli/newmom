package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.ModelDetailSizeAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelDetailSizeModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelDetailSizeQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelDetailSizeViewDto;
import com.cnatii.mom.pdm.entity.ModelDetailSize;
import com.cnatii.mom.pdm.vo.input.ModelDetailSizePostVo;
import com.cnatii.mom.pdm.vo.input.ModelDetailSizePutVo;
import com.cnatii.mom.pdm.vo.output.ModelDetailSizeGetVo;
import com.cnatii.mom.pdm.vo.query.ModelDetailSizeQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式细码表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelDetailSizeMapper {

    ModelDetailSizeMapper INSTANCE = Mappers.getMapper(ModelDetailSizeMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelDetailSizeAddDto }
     */
    ModelDetailSizeAddDto postVo2Dto(ModelDetailSizePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelDetailSize }
     */
    ModelDetailSize addDto2Entity(ModelDetailSizeAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelDetailSize }>
     */
    List<ModelDetailSize> addDtoList2Entity(List<ModelDetailSizeAddDto> source);

    List<ModelDetailSize> viewDtoList2Entity(List<ModelDetailSizeViewDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelDetailSizeModifyDto }
     */
    ModelDetailSizeModifyDto putVo2Dto(ModelDetailSizePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelDetailSize }
     */
    ModelDetailSize modifyDto2Entity(ModelDetailSizeModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelDetailSizeQueryDto }
     */
    ModelDetailSizeQueryDto queryVo2Dto(ModelDetailSizeQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ModelDetailSizeViewDto }
     */
    ModelDetailSizeViewDto entity2ViewDto(ModelDetailSize source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelDetailSizeViewDto }>
     */
    List<ModelDetailSizeViewDto> entityList2ViewDtoList(List<ModelDetailSize> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelDetailSizeGetVo }
     */
    ModelDetailSizeGetVo entity2Vo(ModelDetailSize source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelDetailSizeGetVo }>
     */
    List<ModelDetailSizeGetVo> entityList2VoList(List<ModelDetailSize> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ModelDetailSizeGetVo }
     */
    ModelDetailSizeGetVo viewDto2Vo(ModelDetailSizeViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelDetailSizeGetVo }>
     */
    List<ModelDetailSizeGetVo> viewDtoList2Vo(List<ModelDetailSizeViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelDetailSizeViewDto }>
     */
    PageInfo<ModelDetailSizeViewDto> entityPage2ViewPage(PageInfo<ModelDetailSize> source);
}
