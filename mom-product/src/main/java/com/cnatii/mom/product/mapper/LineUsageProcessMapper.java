package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.LineUsageProcessAddDto;
import com.cnatii.mom.common.product.dto.modify.LineUsageProcessModifyDto;
import com.cnatii.mom.common.product.dto.query.LineUsageProcessQueryDto;
import com.cnatii.mom.common.product.dto.view.LineUsageProcessViewDto;
import com.cnatii.mom.product.entity.LineUsageProcess;
import com.cnatii.mom.product.vo.input.LineUsageProcessPostVo;
import com.cnatii.mom.product.vo.input.LineUsageProcessPutVo;
import com.cnatii.mom.product.vo.output.LineUsageProcessGetVo;
import com.cnatii.mom.product.vo.query.LineUsageProcessQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 线用量工序表 转换器
 * </p>
 *
 * @author hucj
 * @since 2025-11-06
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface LineUsageProcessMapper {


    LineUsageProcessMapper INSTANCE = Mappers.getMapper(LineUsageProcessMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link LineUsageProcessAddDto }
     */
    LineUsageProcessAddDto postVo2Dto(LineUsageProcessPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link LineUsageProcess }
     */
    LineUsageProcess addDto2Entity(LineUsageProcessAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link LineUsageProcess }>
     */
    List<LineUsageProcess> addDtoList2Entity(List<LineUsageProcessAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link LineUsageProcessModifyDto }
     */
    LineUsageProcessModifyDto putVo2Dto(LineUsageProcessPutVo source);

    /**
     * putDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link LineUsageProcess }>
     */
    List<LineUsageProcessModifyDto> putVo2Dto(List<LineUsageProcessPutVo> source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link LineUsageProcess }
     */
    LineUsageProcess modifyDto2Entity(LineUsageProcessModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link LineUsageProcessQueryDto }
     */
    LineUsageProcessQueryDto queryVo2Dto(LineUsageProcessQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link LineUsageProcessViewDto }
     */
    LineUsageProcessViewDto entity2ViewDto(LineUsageProcess source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link LineUsageProcessViewDto }>
     */
    List<LineUsageProcessViewDto> entityList2ViewDtoList(List<LineUsageProcess> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link LineUsageProcessGetVo }
     */
    LineUsageProcessGetVo entity2Vo(LineUsageProcess source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link LineUsageProcessGetVo }>
     */
    List<LineUsageProcessGetVo> entityList2VoList(List<LineUsageProcess> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link LineUsageProcessGetVo }
     */
    LineUsageProcessGetVo viewDto2Vo(LineUsageProcessViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link LineUsageProcessGetVo }>
     */
    List<LineUsageProcessGetVo> viewDtoList2Vo(List<LineUsageProcessViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link LineUsageProcessViewDto }>
     */
    PageInfo<LineUsageProcessViewDto> entityPage2ViewPage(PageInfo<LineUsageProcess> source);
}
