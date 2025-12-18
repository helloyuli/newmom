package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.QualityTestTypeAddDto;
import com.cnatii.mom.common.crop.dto.modify.QualityTestTypeModifyDto;
import com.cnatii.mom.common.crop.dto.query.QualityTestTypeQueryDto;
import com.cnatii.mom.common.crop.dto.view.QualityTestTypeViewDto;
import com.cnatii.mom.crop.entity.QualityTestType;
import com.cnatii.mom.crop.vo.input.QualityTestTypePostVo;
import com.cnatii.mom.crop.vo.input.QualityTestTypePutVo;
import com.cnatii.mom.crop.vo.output.QualityTestTypeGetVo;
import com.cnatii.mom.crop.vo.query.QualityTestTypeQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 质检分类 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-10-13
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface QualityTestTypeMapper {

    QualityTestTypeMapper INSTANCE = Mappers.getMapper(QualityTestTypeMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link QualityTestTypeAddDto }
     */
    QualityTestTypeAddDto postVo2Dto(QualityTestTypePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link QualityTestType }
     */
    QualityTestType addDto2Entity(QualityTestTypeAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link QualityTestType }>
     */
    List<QualityTestType> addDtoList2Entity(List<QualityTestTypeAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link QualityTestTypeModifyDto }
     */
    QualityTestTypeModifyDto putVo2Dto(QualityTestTypePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link QualityTestType }
     */
    QualityTestType modifyDto2Entity(QualityTestTypeModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link QualityTestTypeQueryDto }
     */
    QualityTestTypeQueryDto queryVo2Dto(QualityTestTypeQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link QualityTestTypeViewDto }
     */
    QualityTestTypeViewDto entity2ViewDto(QualityTestType source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link QualityTestTypeViewDto }>
     */
    List<QualityTestTypeViewDto> entityList2ViewDtoList(List<QualityTestType> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link QualityTestTypeGetVo }
     */
    QualityTestTypeGetVo entity2Vo(QualityTestType source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link QualityTestTypeGetVo }>
     */
    List<QualityTestTypeGetVo> entityList2VoList(List<QualityTestType> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link QualityTestTypeGetVo }
     */
    QualityTestTypeGetVo viewDto2Vo(QualityTestTypeViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link QualityTestTypeGetVo }>
     */
    List<QualityTestTypeGetVo> viewDtoList2Vo(List<QualityTestTypeViewDto> source);

    /**
     * 实体page转viewDto page
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link QualityTestTypeViewDto }>
     */
    PageInfo<QualityTestTypeViewDto> entityPage2ViewPage(PageInfo<QualityTestType> source);
}
