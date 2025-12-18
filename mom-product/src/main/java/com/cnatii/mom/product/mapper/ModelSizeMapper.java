package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ModelSizeAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelSizeModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelSizeQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelSizeViewDto;
import com.cnatii.mom.product.entity.ModelSize;
import com.cnatii.mom.product.vo.input.ModelSizePostVo;
import com.cnatii.mom.product.vo.input.ModelSizePutVo;
import com.cnatii.mom.product.vo.output.ModelSizeGetVo;
import com.cnatii.mom.product.vo.query.ModelSizeQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式基础信息-关联尺码 转换器
 * </p>
 *
 * @author hcy
 * @since 2023-09-26
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelSizeMapper {

    ModelSizeMapper INSTANCE = Mappers.getMapper(ModelSizeMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelSizeAddDto }
     */
    ModelSizeAddDto postVo2Dto(ModelSizePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelSize }
     */
    ModelSize addDto2Entity(ModelSizeAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSize }>
     */
    List<ModelSize> addDtoList2Entity(List<ModelSizeAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelSizeModifyDto }
     */
    ModelSizeModifyDto putVo2Dto(ModelSizePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelSize }
     */
    ModelSize modifyDto2Entity(ModelSizeModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelSizeQueryDto }
     */
    ModelSizeQueryDto queryVo2Dto(ModelSizeQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ModelSizeViewDto }
     */
    ModelSizeViewDto entity2ViewDto(ModelSize source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSizeViewDto }>
     */
    List<ModelSizeViewDto> entityList2ViewDtoList(List<ModelSize> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelSizeGetVo }
     */
    ModelSizeGetVo entity2Vo(ModelSize source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSizeGetVo }>
     */
    List<ModelSizeGetVo> entityList2VoList(List<ModelSize> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ModelSizeGetVo }
     */
    ModelSizeGetVo viewDto2Vo(ModelSizeViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSizeGetVo }>
     */
    List<ModelSizeGetVo> viewDtoList2Vo(List<ModelSizeViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelSizeViewDto }>
     */
    PageInfo<ModelSizeViewDto> entityPage2ViewPage(PageInfo<ModelSize> source);

    /**
     * 修改dto2添加dto
     *
     * @param modelSizeModifyDto 模型大小修改dto
     * @return {@link ModelSizeAddDto }
     */
    ModelSizeAddDto modifyDto2AddDto(ModelSizeModifyDto modelSizeModifyDto);

    /**
     * modifyDto转换实体列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSize }>
     */
    List<ModelSize> modifyDto2EntityList(List<ModelSizeModifyDto> source);

    ModelSizeAddDto entity2AddDto(ModelSize source);
}
