package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.OnePieceFlowAddDto;
import com.cnatii.mom.common.crop.dto.modify.OnePieceFlowModifyDto;
import com.cnatii.mom.common.crop.dto.query.OnePieceFlowQueryDto;
import com.cnatii.mom.common.crop.dto.view.OnePieceFlowViewDto;
import com.cnatii.mom.crop.entity.OnePieceFlow;
import com.cnatii.mom.crop.vo.input.OnePieceFlowPostVo;
import com.cnatii.mom.crop.vo.input.OnePieceFlowPutVo;
import com.cnatii.mom.crop.vo.output.OnePieceFlowGetVo;
import com.cnatii.mom.crop.vo.query.OnePieceFlowQueryVo;
import com.github.pagehelper.PageInfo;
import org.elasticsearch.common.recycler.Recycler;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 单件流 转换器
 * </p>
 *
 * @author fyname
 * @since 2023-10-17
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface OnePieceFlowMapper {

    OnePieceFlowMapper INSTANCE = Mappers.getMapper(OnePieceFlowMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link OnePieceFlowAddDto }
     */
    OnePieceFlowAddDto postVo2Dto(OnePieceFlowPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link OnePieceFlow }
     */
    OnePieceFlow addDto2Entity(OnePieceFlowAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link OnePieceFlow }>
     */
    List<OnePieceFlow> addDtoList2Entity(List<OnePieceFlowAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link OnePieceFlowModifyDto }
     */
    OnePieceFlowModifyDto putVo2Dto(OnePieceFlowPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link OnePieceFlow }
     */
    OnePieceFlow modifyDto2Entity(OnePieceFlowModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link OnePieceFlowQueryDto }
     */
    OnePieceFlowQueryDto queryVo2Dto(OnePieceFlowQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link OnePieceFlowViewDto }
     */
    OnePieceFlowViewDto entity2ViewDto(OnePieceFlow source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link OnePieceFlowViewDto }>
     */
    List<OnePieceFlowViewDto> entityList2ViewDtoList(List<OnePieceFlow> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link OnePieceFlowGetVo }
     */
    OnePieceFlowGetVo entity2Vo(OnePieceFlow source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link OnePieceFlowGetVo }>
     */
    List<OnePieceFlowGetVo> entityList2VoList(List<OnePieceFlow> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link OnePieceFlowGetVo }
     */
    OnePieceFlowGetVo viewDto2Vo(OnePieceFlowViewDto source);

    /**
     * viewDto列表转vo
     *
     * @param source 来源
     * @return {@link List }<{@link OnePieceFlowGetVo }>
     */
    List<OnePieceFlowGetVo> viewDtoList2Vo(List<OnePieceFlowViewDto> source);

    /**
     * 实体page转viewDto page
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link OnePieceFlowViewDto }>
     */
    PageInfo<OnePieceFlowViewDto> entityPage2ViewPage(PageInfo<OnePieceFlow> source);
}
