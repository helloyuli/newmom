package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.MarkerPropBedNumAddDto;
import com.cnatii.mom.common.product.dto.modify.MarkerPropBedNumModifyDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropBedNumExtDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropBedNumQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropBedNumViewDto;
import com.cnatii.mom.product.entity.MarkerPropBedNum;
import com.cnatii.mom.product.vo.input.MarkerPropBedNumExtVo;
import com.cnatii.mom.product.vo.input.MarkerPropBedNumPostVo;
import com.cnatii.mom.product.vo.input.MarkerPropBedNumPutVo;
import com.cnatii.mom.product.vo.output.MarkerPropBedNumGetVo;
import com.cnatii.mom.product.vo.query.MarkerPropBedNumQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 唛架配比床次尺码数量表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MarkerPropBedNumMapper {

    MarkerPropBedNumMapper INSTANCE = Mappers.getMapper(MarkerPropBedNumMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link MarkerPropBedNumAddDto }
     */
    MarkerPropBedNumAddDto postVo2Dto(MarkerPropBedNumPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link MarkerPropBedNum }
     */
    MarkerPropBedNum addDto2Entity(MarkerPropBedNumAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link MarkerPropBedNum }>
     */
    List<MarkerPropBedNum> addDtoList2Entity(List<MarkerPropBedNumAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link MarkerPropBedNumModifyDto }
     */
    MarkerPropBedNumModifyDto putVo2Dto(MarkerPropBedNumPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link MarkerPropBedNum }
     */
    MarkerPropBedNum modifyDto2Entity(MarkerPropBedNumModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link MarkerPropBedNumQueryDto }
     */
    MarkerPropBedNumQueryDto queryVo2Dto(MarkerPropBedNumQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link MarkerPropBedNumViewDto }
     */
    MarkerPropBedNumViewDto entity2ViewDto(MarkerPropBedNum source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link MarkerPropBedNumViewDto }>
     */
    List<MarkerPropBedNumViewDto> entityList2ViewDtoList(List<MarkerPropBedNum> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link MarkerPropBedNumGetVo }
     */
    MarkerPropBedNumGetVo entity2Vo(MarkerPropBedNum source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MarkerPropBedNumGetVo }>
     */
    List<MarkerPropBedNumGetVo> entityList2VoList(List<MarkerPropBedNum> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link MarkerPropBedNumGetVo }
     */
    MarkerPropBedNumGetVo viewDto2Vo(MarkerPropBedNumViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MarkerPropBedNumGetVo }>
     */
    List<MarkerPropBedNumGetVo> viewDtoList2Vo(List<MarkerPropBedNumViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link MarkerPropBedNumViewDto }>
     */
    PageInfo<MarkerPropBedNumViewDto> entityPage2ViewPage(PageInfo<MarkerPropBedNum> source);


}
