package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.DataBrandAddDto;
import com.cnatii.mom.common.data.dto.modify.DataBrandModifyDto;
import com.cnatii.mom.common.data.dto.query.DataBrandQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBrandViewDto;
import com.cnatii.mom.data.entity.Brand;
import com.cnatii.mom.data.vo.input.BrandPostVo;
import com.cnatii.mom.data.vo.input.BrandPutVo;
import com.cnatii.mom.data.vo.output.BrandGetVo;
import com.cnatii.mom.data.vo.query.BrandQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 品牌表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface BrandMapper {

    BrandMapper INSTANCE = Mappers.getMapper(BrandMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DataBrandAddDto }
     */
    DataBrandAddDto postVo2Dto(BrandPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link Brand }
     */
    Brand addDto2Entity(DataBrandAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link Brand }>
     */
    List<Brand> addDtoList2Entity(List<DataBrandAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DataBrandModifyDto }
     */
    DataBrandModifyDto putVo2Dto(BrandPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link Brand }
     */
    Brand modifyDto2Entity(DataBrandModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataBrandQueryDto }
     */
    DataBrandQueryDto queryVo2Dto(BrandQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DataBrandViewDto }
     */
    DataBrandViewDto entity2ViewDto(Brand source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataBrandViewDto }>
     */
    List<DataBrandViewDto> entityList2ViewDtoList(List<Brand> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link BrandGetVo }
     */
    BrandGetVo entity2Vo(Brand source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link BrandGetVo }>
     */
    List<BrandGetVo> entityList2VoList(List<Brand> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link BrandGetVo }
     */
    BrandGetVo viewDto2Vo(DataBrandViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link BrandGetVo }>
     */
    List<BrandGetVo> viewDtoList2Vo(List<DataBrandViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataBrandViewDto }>
     */
    PageInfo<DataBrandViewDto> entityPage2ViewPage(PageInfo<Brand> source);
}
