package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.MatingDeliverAddDto;
import com.cnatii.mom.common.crop.dto.modify.MatingDeliverModifyDto;
import com.cnatii.mom.common.crop.dto.query.MatingDeliverQueryDto;
import com.cnatii.mom.common.crop.dto.view.MatingDeliverViewDto;
import com.cnatii.mom.crop.entity.MatingDeliver;
import com.cnatii.mom.crop.vo.input.MatingDeliverPostVo;
import com.cnatii.mom.crop.vo.input.MatingDeliverPutVo;
import com.cnatii.mom.crop.vo.output.MatingDeliverGetVo;
import com.cnatii.mom.crop.vo.query.MatingDeliverQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 配套交接表 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-07-18
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MatingDeliverMapper {


    MatingDeliverMapper INSTANCE = Mappers.getMapper(MatingDeliverMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link MatingDeliverAddDto }
     */
    MatingDeliverAddDto postVo2Dto(MatingDeliverPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link MatingDeliver }
     */
    MatingDeliver addDto2Entity(MatingDeliverAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link MatingDeliver }>
     */
    List<MatingDeliver> addDtoList2Entity(List<MatingDeliverAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link MatingDeliverModifyDto }
     */
    MatingDeliverModifyDto putVo2Dto(MatingDeliverPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link MatingDeliver }
     */
    MatingDeliver modifyDto2Entity(MatingDeliverModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link MatingDeliverQueryDto }
     */
    MatingDeliverQueryDto queryVo2Dto(MatingDeliverQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link MatingDeliverViewDto }
     */
    MatingDeliverViewDto entity2ViewDto(MatingDeliver source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link MatingDeliverViewDto }>
     */
    List<MatingDeliverViewDto> entityList2ViewDtoList(List<MatingDeliver> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link MatingDeliverGetVo }
     */
    MatingDeliverGetVo entity2Vo(MatingDeliver source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MatingDeliverGetVo }>
     */
    List<MatingDeliverGetVo> entityList2VoList(List<MatingDeliver> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link MatingDeliverGetVo }
     */
    MatingDeliverGetVo viewDto2Vo(MatingDeliverViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MatingDeliverGetVo }>
     */
    List<MatingDeliverGetVo> viewDtoList2Vo(List<MatingDeliverViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link MatingDeliverViewDto }>
     */
    PageInfo<MatingDeliverViewDto> entityPage2ViewPage(PageInfo<MatingDeliver> source);
}
