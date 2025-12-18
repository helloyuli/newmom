package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ModelColourGroupAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelColourGroupModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.product.entity.ModelColourGroup;
import com.cnatii.mom.product.vo.input.ModelColourGroupPostVo;
import com.cnatii.mom.product.vo.input.ModelColourGroupPutVo;
import com.cnatii.mom.product.vo.output.ModelColourGroupBasicVo;
import com.cnatii.mom.product.vo.output.ModelColourGroupGetVo;
import com.cnatii.mom.product.vo.query.ModelColourGroupQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式基础信息-关联色域 转换器
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelColourGroupMapper {

    ModelColourGroupMapper INSTANCE = Mappers.getMapper(ModelColourGroupMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelColourGroupAddDto }
     */
    ModelColourGroupAddDto postVo2Dto(ModelColourGroupPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelColourGroup }
     */
    ModelColourGroup addDto2Entity(ModelColourGroupAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelColourGroup }>
     */
    List<ModelColourGroup> addDtoList2Entity(List<ModelColourGroupAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelColourGroupModifyDto }
     */
    ModelColourGroupModifyDto putVo2Dto(ModelColourGroupPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelColourGroup }
     */
    ModelColourGroup modifyDto2Entity(ModelColourGroupModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelColourGroupQueryDto }
     */
    ModelColourGroupQueryDto queryVo2Dto(ModelColourGroupQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ModelColourGroupViewDto }
     */
    ModelColourGroupViewDto entity2ViewDto(ModelColourGroup source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelColourGroupViewDto }>
     */
    List<ModelColourGroupViewDto> entityList2ViewDtoList(List<ModelColourGroup> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelColourGroupGetVo }
     */
    ModelColourGroupGetVo entity2Vo(ModelColourGroup source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelColourGroupGetVo }>
     */
    List<ModelColourGroupGetVo> entityList2VoList(List<ModelColourGroup> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ModelColourGroupGetVo }
     */
    ModelColourGroupGetVo viewDto2Vo(ModelColourGroupViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelColourGroupGetVo }>
     */
    List<ModelColourGroupGetVo> viewDtoList2Vo(List<ModelColourGroupViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelColourGroupViewDto }>
     */
    PageInfo<ModelColourGroupViewDto> entityPage2ViewPage(PageInfo<ModelColourGroup> source);

    List<ModelColourGroup> modifyDtoList2EntityList(List<ModelColourGroupModifyDto> queryDtoList);

    ModelColourGroupAddDto entity2AddDto(ModelColourGroup modelColourGroup);
}
