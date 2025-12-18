package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.DataUnitAddDto;
import com.cnatii.mom.common.data.dto.modify.DataUnitModifyDto;
import com.cnatii.mom.common.data.dto.query.DataUnitQueryDto;
import com.cnatii.mom.common.data.dto.view.DataUnitViewDto;
import com.cnatii.mom.data.entity.Unit;
import com.cnatii.mom.data.vo.input.UnitPostVo;
import com.cnatii.mom.data.vo.input.UnitPutVo;
import com.cnatii.mom.data.vo.output.UnitGetVo;
import com.cnatii.mom.data.vo.query.UnitQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 计量单位 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface UnitMapper {

    UnitMapper INSTANCE = Mappers.getMapper(UnitMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DataUnitAddDto }
     */
    DataUnitAddDto postVo2Dto(UnitPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link Unit }
     */
    Unit addDto2Entity(DataUnitAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link Unit }>
     */
    List<Unit> addDtoList2Entity(List<DataUnitAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DataUnitModifyDto }
     */
    DataUnitModifyDto putVo2Dto(UnitPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link Unit }
     */
    Unit modifyDto2Entity(DataUnitModifyDto source);

    /**
     * modifyDto转换addDto
     *
     * @param source 来源
     * @return {@link DataUnitAddDto }
     */
    DataUnitAddDto modifyDto2addDto(DataUnitModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataUnitQueryDto }
     */
    DataUnitQueryDto queryVo2Dto(UnitQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DataUnitViewDto }
     */
    DataUnitViewDto entity2ViewDto(Unit source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataUnitViewDto }>
     */
    List<DataUnitViewDto> entityList2ViewDtoList(List<Unit> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link UnitGetVo }
     */
    UnitGetVo entity2Vo(Unit source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link UnitGetVo }>
     */
    List<UnitGetVo> entityList2VoList(List<Unit> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link UnitGetVo }
     */
    UnitGetVo viewDto2Vo(DataUnitViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link UnitGetVo }>
     */
    List<UnitGetVo> viewDtoList2Vo(List<DataUnitViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataUnitViewDto }>
     */
    PageInfo<DataUnitViewDto> entityPage2ViewPage(PageInfo<Unit> source);
}
