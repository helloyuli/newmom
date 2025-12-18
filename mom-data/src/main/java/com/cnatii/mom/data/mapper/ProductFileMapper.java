package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.DataProductFileAddDto;
import com.cnatii.mom.common.data.dto.modify.DataProductFileModifyDto;
import com.cnatii.mom.common.data.dto.query.DataProductFileQueryDto;
import com.cnatii.mom.common.data.dto.view.DataProductFileViewDto;
import com.cnatii.mom.data.entity.ProductFile;
import com.cnatii.mom.data.vo.input.ProductFilePostVo;
import com.cnatii.mom.data.vo.input.ProductFilePutVo;
import com.cnatii.mom.data.vo.output.ProductFileGetVo;
import com.cnatii.mom.data.vo.query.ProductFileQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 文件库 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ProductFileMapper {

    ProductFileMapper INSTANCE = Mappers.getMapper(ProductFileMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DataProductFileAddDto }
     */
    DataProductFileAddDto postVo2Dto(ProductFilePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ProductFile }
     */
    ProductFile addDto2Entity(DataProductFileAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ProductFile }>
     */
    List<ProductFile> addDtoList2Entity(List<DataProductFileAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DataProductFileModifyDto }
     */
    DataProductFileModifyDto putVo2Dto(ProductFilePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ProductFile }
     */
    ProductFile modifyDto2Entity(DataProductFileModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataProductFileQueryDto }
     */
    DataProductFileQueryDto queryVo2Dto(ProductFileQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DataProductFileViewDto }
     */
    DataProductFileViewDto entity2ViewDto(ProductFile source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataProductFileViewDto }>
     */
    List<DataProductFileViewDto> entityList2ViewDtoList(List<ProductFile> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ProductFileGetVo }
     */
    ProductFileGetVo entity2Vo(ProductFile source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProductFileGetVo }>
     */
    List<ProductFileGetVo> entityList2VoList(List<ProductFile> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ProductFileGetVo }
     */
    ProductFileGetVo viewDto2Vo(DataProductFileViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProductFileGetVo }>
     */
    List<ProductFileGetVo> viewDtoList2Vo(List<DataProductFileViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataProductFileViewDto }>
     */
    PageInfo<DataProductFileViewDto> entityPage2ViewPage(PageInfo<ProductFile> source);
}
