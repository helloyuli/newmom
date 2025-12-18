package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ModelBomItemAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelBomItemModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelBomItemQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelBomItemViewDto;
import com.cnatii.mom.product.entity.ModelBomItem;
import com.cnatii.mom.product.vo.input.ModelBomItemPostVo;
import com.cnatii.mom.product.vo.input.ModelBomItemPutVo;
import com.cnatii.mom.product.vo.output.ModelBomItemGetVo;
import com.cnatii.mom.product.vo.query.ModelBomItemQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式BOM-关联明细 转换器
 * </p>
 *
 * @author hcy
 * @since 2023-09-19
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelBomItemMapper {

    ModelBomItemMapper INSTANCE = Mappers.getMapper(ModelBomItemMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelBomItemAddDto }
     */
    ModelBomItemAddDto postVo2Dto(ModelBomItemPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelBomItem }
     */
    ModelBomItem addDto2Entity(ModelBomItemAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelBomItem }>
     */
    List<ModelBomItem> addDtoList2Entity(List<ModelBomItemAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelBomItemModifyDto }
     */
    ModelBomItemModifyDto putVo2Dto(ModelBomItemPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelBomItem }
     */
    ModelBomItem modifyDto2Entity(ModelBomItemModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelBomItemQueryDto }
     */
    ModelBomItemQueryDto queryVo2Dto(ModelBomItemQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ModelBomItemViewDto }
     */
    ModelBomItemViewDto entity2ViewDto(ModelBomItem source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelBomItemViewDto }>
     */
    List<ModelBomItemViewDto> entityList2ViewDtoList(List<ModelBomItem> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelBomItemGetVo }
     */
    ModelBomItemGetVo entity2Vo(ModelBomItem source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelBomItemGetVo }>
     */
    List<ModelBomItemGetVo> entityList2VoList(List<ModelBomItem> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ModelBomItemGetVo }
     */
    ModelBomItemGetVo viewDto2Vo(ModelBomItemViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelBomItemGetVo }>
     */
    List<ModelBomItemGetVo> viewDtoList2Vo(List<ModelBomItemViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelBomItemViewDto }>
     */
    PageInfo<ModelBomItemViewDto> entityPage2ViewPage(PageInfo<ModelBomItem> source);

    /**
     * 修改dto-list2实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelBomItem }>
     */
    List<ModelBomItem> modifyDtoList2Entity(List<ModelBomItemModifyDto> source);

    /**
     * 修改dto2添加
     *
     * @param source 来源
     * @return {@link ModelBomItemAddDto }
     */
    ModelBomItemAddDto modifyDto2Add(ModelBomItemModifyDto source);

    ModelBomItemAddDto entity2AddDto(ModelBomItem source);
}
