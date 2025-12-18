package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.QualityCheckBadAddDto;
import com.cnatii.mom.common.hanger.dto.view.QualityCheckBadViewDto;
import com.cnatii.mom.hanger.entity.QualityCheckBad;
import com.cnatii.mom.hanger.vo.input.QualityCheckBadPostVo;
import com.cnatii.mom.hanger.vo.output.QualityCheckBadGetVo;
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
public interface QualityCheckBadMapper {


    QualityCheckBadMapper INSTANCE = Mappers.getMapper(QualityCheckBadMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link QualityCheckBadAddDto }
     */
    QualityCheckBadAddDto postVo2Dto(QualityCheckBadPostVo source);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link QualityCheckBadAddDto }
     */
    List<QualityCheckBadAddDto> postListVo2Dto(List<QualityCheckBadPostVo> source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link QualityCheckBad }
     */
    QualityCheckBad addDto2Entity(QualityCheckBadAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link QualityCheckBad }>
     */
    List<QualityCheckBad> addDtoList2Entity(List<QualityCheckBadAddDto> source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link QualityCheckBadViewDto }
     */
    QualityCheckBadViewDto entity2ViewDto(QualityCheckBad source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link QualityCheckBadViewDto }>
     */
    List<QualityCheckBadViewDto> entityList2ViewDtoList(List<QualityCheckBad> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link QualityCheckBadGetVo }
     */
    QualityCheckBadGetVo entity2Vo(QualityCheckBad source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link QualityCheckBadGetVo }>
     */
    List<QualityCheckBadGetVo> entityList2VoList(List<QualityCheckBad> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link QualityCheckBadGetVo }
     */
    QualityCheckBadGetVo viewDto2Vo(QualityCheckBadViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link QualityCheckBadGetVo }>
     */
    List<QualityCheckBadGetVo> viewDtoList2Vo(List<QualityCheckBadViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link QualityCheckBadViewDto }>
     */
    PageInfo<QualityCheckBadViewDto> entityPage2ViewPage(PageInfo<QualityCheckBad> source);
}
