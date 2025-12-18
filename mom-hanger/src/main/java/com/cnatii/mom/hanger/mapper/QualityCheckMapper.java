package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.QualityCheckAddDto;
import com.cnatii.mom.common.hanger.dto.modify.QualityCheckModifyDto;
import com.cnatii.mom.common.hanger.dto.query.QualityCheckQueryDto;
import com.cnatii.mom.common.hanger.dto.view.QualityCheckViewDto;
import com.cnatii.mom.hanger.entity.QualityCheck;
import com.cnatii.mom.hanger.vo.input.QualityCheckPostVo;
import com.cnatii.mom.hanger.vo.input.QualityCheckPutVo;
import com.cnatii.mom.hanger.vo.output.QualityCheckDetailVo;
import com.cnatii.mom.hanger.vo.output.QualityCheckGetVo;
import com.cnatii.mom.hanger.vo.query.QualityCheckQueryVo;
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
public interface QualityCheckMapper {


    QualityCheckMapper INSTANCE = Mappers.getMapper(QualityCheckMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link QualityCheckAddDto }
     */
    QualityCheckAddDto postVo2Dto(QualityCheckPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link QualityCheck }
     */
    QualityCheck addDto2Entity(QualityCheckAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link QualityCheck }>
     */
    List<QualityCheck> addDtoList2Entity(List<QualityCheckAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link QualityCheckModifyDto }
     */
    QualityCheckModifyDto putVo2Dto(QualityCheckPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link QualityCheck }
     */
    QualityCheck modifyDto2Entity(QualityCheckModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link QualityCheckQueryDto }
     */
    QualityCheckQueryDto queryVo2Dto(QualityCheckQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link QualityCheckViewDto }
     */
    QualityCheckViewDto entity2ViewDto(QualityCheck source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link QualityCheckViewDto }>
     */
    List<QualityCheckViewDto> entityList2ViewDtoList(List<QualityCheck> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link QualityCheckGetVo }
     */
    QualityCheckGetVo entity2Vo(QualityCheck source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link QualityCheckGetVo }
     */
    QualityCheckDetailVo entity2DetailVo(QualityCheck source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link QualityCheckGetVo }>
     */
    List<QualityCheckGetVo> entityList2VoList(List<QualityCheck> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link QualityCheckGetVo }
     */
    QualityCheckGetVo viewDto2Vo(QualityCheckViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link QualityCheckGetVo }>
     */
    List<QualityCheckGetVo> viewDtoList2Vo(List<QualityCheckViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link QualityCheckViewDto }>
     */
    PageInfo<QualityCheckViewDto> entityPage2ViewPage(PageInfo<QualityCheck> source);
}
