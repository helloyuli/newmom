package com.cnatii.mom.hanger.mapper;


import com.cnatii.mom.common.hanger.dto.add.OverhaulAddDto;
import com.cnatii.mom.common.hanger.dto.modify.OverhaulModifyDto;
import com.cnatii.mom.common.hanger.dto.query.OverhaulQueryDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulViewDto;
import com.cnatii.mom.hanger.entity.Overhaul;
import com.cnatii.mom.hanger.vo.input.OverhaulPostVo;
import com.cnatii.mom.hanger.vo.input.OverhaulPutVo;
import com.cnatii.mom.hanger.vo.output.OverhaulGetVo;
import com.cnatii.mom.hanger.vo.query.OverhaulQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 吊挂检修表 转换器
 * </p>
 *
 * @author csy
 * @since 2023-12-04
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface OverhaulMapper {

    OverhaulMapper INSTANCE = Mappers.getMapper(OverhaulMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link OverhaulAddDto }
     */
    OverhaulAddDto postVo2Dto(OverhaulPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link Overhaul }
     */
    Overhaul addDto2Entity(OverhaulAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link Overhaul }>
     */
    List<Overhaul> addDtoList2Entity(List<OverhaulAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link OverhaulModifyDto }
     */
    OverhaulModifyDto putVo2Dto(OverhaulPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link Overhaul }
     */
    Overhaul modifyDto2Entity(OverhaulModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link OverhaulQueryDto }
     */
    OverhaulQueryDto queryVo2Dto(OverhaulQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link OverhaulViewDto }
     */
    OverhaulViewDto entity2ViewDto(Overhaul source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link OverhaulViewDto }>
     */
    List<OverhaulViewDto> entityList2ViewDtoList(List<Overhaul> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link OverhaulGetVo }
     */
    OverhaulGetVo entity2Vo(Overhaul source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link OverhaulGetVo }>
     */
    List<OverhaulGetVo> entityList2VoList(List<Overhaul> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link OverhaulGetVo }
     */
    OverhaulGetVo viewDto2Vo(OverhaulViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link OverhaulGetVo }>
     */
    List<OverhaulGetVo> viewDtoList2Vo(List<OverhaulViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link OverhaulViewDto }>
     */
    PageInfo<OverhaulViewDto> entityPage2ViewPage(PageInfo<Overhaul> source);
}
