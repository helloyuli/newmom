package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.StationOrbitAddDto;
import com.cnatii.mom.common.hanger.dto.modify.StationOrbitModifyDto;
import com.cnatii.mom.common.hanger.dto.query.StationOrbitQueryDto;
import com.cnatii.mom.common.hanger.dto.view.StationOrbitViewDto;

import com.cnatii.mom.hanger.entity.StationOrbit;
import com.cnatii.mom.hanger.vo.input.StationOrbitPostVo;
import com.cnatii.mom.hanger.vo.input.StationOrbitPutVo;
import com.cnatii.mom.hanger.vo.output.StationOrbitGetVo;
import com.cnatii.mom.hanger.vo.query.StationOrbitQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 吊挂站位轨道配置 转换器
 * </p>
 *
 * @author liyang
 * @since 2023-12-12
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface StationOrbitMapper {

    StationOrbitMapper INSTANCE = Mappers.getMapper(StationOrbitMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link StationOrbitAddDto }
     */
    StationOrbitAddDto postVo2Dto(StationOrbitPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link StationOrbit }
     */
    StationOrbit addDto2Entity(StationOrbitAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link StationOrbit }>
     */
    List<StationOrbit> addDtoList2Entity(List<StationOrbitAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link StationOrbitModifyDto }
     */
    StationOrbitModifyDto putVo2Dto(StationOrbitPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link StationOrbit }
     */
    StationOrbit modifyDto2Entity(StationOrbitModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link StationOrbitQueryDto }
     */
    StationOrbitQueryDto queryVo2Dto(StationOrbitQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link StationOrbitViewDto }
     */
    StationOrbitViewDto entity2ViewDto(StationOrbit source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link StationOrbitViewDto }>
     */
    List<StationOrbitViewDto> entityList2ViewDtoList(List<StationOrbit> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link StationOrbitGetVo }
     */
    StationOrbitGetVo entity2Vo(StationOrbit source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link StationOrbitGetVo }>
     */
    List<StationOrbitGetVo> entityList2VoList(List<StationOrbit> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link StationOrbitGetVo }
     */
    StationOrbitGetVo viewDto2Vo(StationOrbitViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link StationOrbitGetVo }>
     */
    List<StationOrbitGetVo> viewDtoList2Vo(List<StationOrbitViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link StationOrbitViewDto }>
     */
    PageInfo<StationOrbitViewDto> entityPage2ViewPage(PageInfo<StationOrbit> source);

    /**
     * 实体列表2添加数据到列表
     *
     * @param source 来源
     * @return {@link List }<{@link StationOrbitAddDto }>
     */
    List<StationOrbitAddDto> entityList2AddDtoList(List<StationOrbit> source);

    /**
     * 修改dto列表2实体列表
     *
     * @param source 来源
     * @return {@link List }<{@link StationOrbit }>
     */
    List<StationOrbit> modifyDtoList2EntityList(List<StationOrbitModifyDto> source);

    /**
     * 实体列表2修改列表
     *
     * @param source 来源
     * @return {@link List }<{@link StationOrbitModifyDto }>
     */
    List<StationOrbitModifyDto> entityList2ModifyList(List<StationOrbit> source);
}
