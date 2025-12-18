package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ModelWorkshopAllocationAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelWorkshopAllocationModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelWorkshopAllocationQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkshopAllocationViewDto;
import com.cnatii.mom.product.entity.ModelWorkshopAllocation;
import com.cnatii.mom.product.vo.input.ModelWorkshopAllocationPostVo;
import com.cnatii.mom.product.vo.input.ModelWorkshopAllocationPutVo;
import com.cnatii.mom.product.vo.output.ModelWorkshopAllocationGetVo;
import com.cnatii.mom.product.vo.query.ModelWorkshopAllocationQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式-加工方案-工段分配表 转换器
 * </p>
 *
 * @author hcy
 * @since 2023-12-07
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelWorkshopAllocationMapper {

    ModelWorkshopAllocationMapper INSTANCE = Mappers.getMapper(ModelWorkshopAllocationMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelWorkshopAllocationAddDto }
     */
    ModelWorkshopAllocationAddDto postVo2Dto(ModelWorkshopAllocationPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelWorkshopAllocation }
     */
    ModelWorkshopAllocation addDto2Entity(ModelWorkshopAllocationAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelWorkshopAllocation }>
     */
    List<ModelWorkshopAllocation> addDtoList2Entity(List<ModelWorkshopAllocationAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelWorkshopAllocationModifyDto }
     */
    ModelWorkshopAllocationModifyDto putVo2Dto(ModelWorkshopAllocationPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelWorkshopAllocation }
     */
    ModelWorkshopAllocation modifyDto2Entity(ModelWorkshopAllocationModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelWorkshopAllocationQueryDto }
     */
    ModelWorkshopAllocationQueryDto queryVo2Dto(ModelWorkshopAllocationQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ModelWorkshopAllocationViewDto }
     */
    ModelWorkshopAllocationViewDto entity2ViewDto(ModelWorkshopAllocation source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelWorkshopAllocationViewDto }>
     */
    List<ModelWorkshopAllocationViewDto> entityList2ViewDtoList(List<ModelWorkshopAllocation> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelWorkshopAllocationGetVo }
     */
    ModelWorkshopAllocationGetVo entity2Vo(ModelWorkshopAllocation source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelWorkshopAllocationGetVo }>
     */
    List<ModelWorkshopAllocationGetVo> entityList2VoList(List<ModelWorkshopAllocation> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ModelWorkshopAllocationGetVo }
     */
    ModelWorkshopAllocationGetVo viewDto2Vo(ModelWorkshopAllocationViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelWorkshopAllocationGetVo }>
     */
    List<ModelWorkshopAllocationGetVo> viewDtoList2Vo(List<ModelWorkshopAllocationViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelWorkshopAllocationViewDto }>
     */
    PageInfo<ModelWorkshopAllocationViewDto> entityPage2ViewPage(PageInfo<ModelWorkshopAllocation> source);
}
