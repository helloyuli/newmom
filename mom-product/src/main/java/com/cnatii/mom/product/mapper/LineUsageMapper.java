package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.LineUsageAddDto;
import com.cnatii.mom.common.product.dto.modify.LineUsageModifyDto;
import com.cnatii.mom.common.product.dto.query.LineUsageQueryDto;
import com.cnatii.mom.common.product.dto.view.LineUsageViewDto;
import com.cnatii.mom.product.entity.LineUsage;
import com.cnatii.mom.product.vo.input.LineUsagePostVo;
import com.cnatii.mom.product.vo.input.LineUsagePutVo;
import com.cnatii.mom.product.vo.output.LineUsageGetVo;
import com.cnatii.mom.product.vo.query.LineUsageQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 线用量 转换器
 * </p>
 *
 * @author hucj
 * @since 2025-11-06
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface LineUsageMapper {


        LineUsageMapper INSTANCE = Mappers.getMapper(LineUsageMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link LineUsageAddDto }
     */
        LineUsageAddDto postVo2Dto(LineUsagePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link LineUsage }
     */
        LineUsage addDto2Entity(LineUsageAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link LineUsage }>
     */
    List<LineUsage> addDtoList2Entity(List<LineUsageAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link LineUsageModifyDto }
     */
        LineUsageModifyDto putVo2Dto(LineUsagePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link LineUsage }
     */
        LineUsage modifyDto2Entity(LineUsageModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link LineUsageQueryDto }
     */
        LineUsageQueryDto queryVo2Dto(LineUsageQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link LineUsageViewDto }
     */
        LineUsageViewDto entity2ViewDto(LineUsage source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link LineUsageViewDto }>
     */
    List<LineUsageViewDto> entityList2ViewDtoList(List<LineUsage> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link LineUsageGetVo }
     */
        LineUsageGetVo entity2Vo(LineUsage source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link LineUsageGetVo }>
     */
    List<LineUsageGetVo> entityList2VoList(List<LineUsage> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link LineUsageGetVo }
     */
        LineUsageGetVo viewDto2Vo(LineUsageViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link LineUsageGetVo }>
     */
    List<LineUsageGetVo> viewDtoList2Vo(List<LineUsageViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link LineUsageViewDto }>
     */
    PageInfo<LineUsageViewDto> entityPage2ViewPage(PageInfo<LineUsage> source);
}
