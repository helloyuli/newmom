package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.QualityCheckBadAddDto;
import com.cnatii.mom.common.hanger.dto.add.QualityCheckSizeAddDto;
import com.cnatii.mom.common.hanger.dto.view.QualityCheckSizeViewDto;
import com.cnatii.mom.hanger.entity.QualityCheckSize;
import com.cnatii.mom.hanger.vo.input.QualityCheckSizePostVo;
import com.cnatii.mom.hanger.vo.output.QualityCheckSizeGetVo;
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
 * @since 2025-06-17
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface QualityCheckSizeMapper {


    QualityCheckSizeMapper INSTANCE = Mappers.getMapper(QualityCheckSizeMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link QualityCheckSizeAddDto }
     */
    QualityCheckSizeAddDto postVo2Dto(QualityCheckSizePostVo source);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link QualityCheckBadAddDto }
     */
    List<QualityCheckSizeAddDto> postListVo2Dto(List<QualityCheckSizePostVo> source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link QualityCheckSize }
     */
    QualityCheckSize addDto2Entity(QualityCheckSizeAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link QualityCheckSize }>
     */
    List<QualityCheckSize> addDtoList2Entity(List<QualityCheckSizeAddDto> source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link QualityCheckSizeViewDto }
     */
    QualityCheckSizeViewDto entity2ViewDto(QualityCheckSize source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link QualityCheckSizeViewDto }>
     */
    List<QualityCheckSizeViewDto> entityList2ViewDtoList(List<QualityCheckSize> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link QualityCheckSizeGetVo }
     */
    QualityCheckSizeGetVo entity2Vo(QualityCheckSize source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link QualityCheckSizeGetVo }>
     */
    List<QualityCheckSizeGetVo> entityList2VoList(List<QualityCheckSize> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link QualityCheckSizeGetVo }
     */
    QualityCheckSizeGetVo viewDto2Vo(QualityCheckSizeViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link QualityCheckSizeGetVo }>
     */
    List<QualityCheckSizeGetVo> viewDtoList2Vo(List<QualityCheckSizeViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link QualityCheckSizeViewDto }>
     */
    PageInfo<QualityCheckSizeViewDto> entityPage2ViewPage(PageInfo<QualityCheckSize> source);
}
