package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.OutlineSumAddDto;
import com.cnatii.mom.common.hanger.dto.modify.OutlineSumModifyDto;
import com.cnatii.mom.common.hanger.dto.query.OutlineSumQueryDto;
import com.cnatii.mom.common.hanger.dto.view.OutlineSumViewDto;
import com.cnatii.mom.hanger.entity.OutlineSum;
import com.cnatii.mom.hanger.vo.input.OutlineSumPostVo;
import com.cnatii.mom.hanger.vo.input.OutlineSumPutVo;
import com.cnatii.mom.hanger.vo.output.OutlineSumGetVo;
import com.cnatii.mom.hanger.vo.query.OutlineSumQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 线外报工统计表 转换器
 * </p>
 *
 * @author WangY
 * @since 2025-03-19
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface OutlineSumMapper {


    OutlineSumMapper INSTANCE = Mappers.getMapper(OutlineSumMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link OutlineSumAddDto }
     */
    OutlineSumAddDto postVo2Dto(OutlineSumPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link OutlineSum }
     */
    OutlineSum addDto2Entity(OutlineSumAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link OutlineSum }>
     */
    List<OutlineSum> addDtoList2Entity(List<OutlineSumAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link OutlineSumModifyDto }
     */
    OutlineSumModifyDto putVo2Dto(OutlineSumPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link OutlineSum }
     */
    OutlineSum modifyDto2Entity(OutlineSumModifyDto source);


    List<OutlineSum> modifyDtoList2Entity(List<OutlineSumModifyDto> source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link OutlineSumQueryDto }
     */
    OutlineSumQueryDto queryVo2Dto(OutlineSumQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link OutlineSumViewDto }
     */
    OutlineSumViewDto entity2ViewDto(OutlineSum source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link OutlineSumViewDto }>
     */
    List<OutlineSumViewDto> entityList2ViewDtoList(List<OutlineSum> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link OutlineSumGetVo }
     */
    OutlineSumGetVo entity2Vo(OutlineSum source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link OutlineSumGetVo }>
     */
    List<OutlineSumGetVo> entityList2VoList(List<OutlineSum> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link OutlineSumGetVo }
     */
    OutlineSumGetVo viewDto2Vo(OutlineSumViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link OutlineSumGetVo }>
     */
    List<OutlineSumGetVo> viewDtoList2Vo(List<OutlineSumViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link OutlineSumViewDto }>
     */
    PageInfo<OutlineSumViewDto> entityPage2ViewPage(PageInfo<OutlineSum> source);
    /**
     * 实体page转modifyDTO
     *
     * @param source 来源
     * @return {@link OutlineSumModifyDto }
     */
    OutlineSumModifyDto entity2ModifyDto(OutlineSum source);
}
