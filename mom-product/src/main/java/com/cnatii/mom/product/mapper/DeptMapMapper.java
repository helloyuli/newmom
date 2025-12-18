package com.cnatii.mom.product.mapper;

import com.cnatii.mom.product.dto.add.DeptMapAddDto;
import com.cnatii.mom.product.dto.modify.DeptMapModifyDto;
import com.cnatii.mom.product.dto.query.DeptMapQueryDto;
import com.cnatii.mom.common.product.dto.view.DeptMapViewDto;
import com.cnatii.mom.product.entity.DeptMap;
import com.cnatii.mom.product.vo.input.DeptMapPostVo;
import com.cnatii.mom.product.vo.input.DeptMapPutVo;
import com.cnatii.mom.product.vo.output.DeptMapGetVo;
import com.cnatii.mom.product.vo.query.DeptMapQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 转换器
 * </p>
 *
 * @author zhuangwj
 * @since 2023-10-25
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface DeptMapMapper {

    DeptMapMapper INSTANCE = Mappers.getMapper(DeptMapMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DeptMapAddDto }
     */
    DeptMapAddDto postVo2Dto(DeptMapPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link DeptMap }
     */
    DeptMap addDto2Entity(DeptMapAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link DeptMap }>
     */
    List<DeptMap> addDtoList2Entity(List<DeptMapAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DeptMapModifyDto }
     */
    DeptMapModifyDto putVo2Dto(DeptMapPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link DeptMap }
     */
    DeptMap modifyDto2Entity(DeptMapModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DeptMapQueryDto }
     */
    DeptMapQueryDto queryVo2Dto(DeptMapQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DeptMapViewDto }
     */
    DeptMapViewDto entity2ViewDto(DeptMap source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DeptMapViewDto }>
     */
    List<DeptMapViewDto> entityList2ViewDtoList(List<DeptMap> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link DeptMapGetVo }
     */
    DeptMapGetVo entity2Vo(DeptMap source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link DeptMapGetVo }>
     */
    List<DeptMapGetVo> entityList2VoList(List<DeptMap> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link DeptMapGetVo }
     */
    DeptMapGetVo viewDto2Vo(DeptMapViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link DeptMapGetVo }>
     */
    List<DeptMapGetVo> viewDtoList2Vo(List<DeptMapViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DeptMapViewDto }>
     */
    PageInfo<DeptMapViewDto> entityPage2ViewPage(PageInfo<DeptMap> source);
}
