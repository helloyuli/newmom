package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.DataProcessLevelAddDto;
import com.cnatii.mom.common.data.dto.modify.DataProcessLevelModifyDto;
import com.cnatii.mom.common.data.dto.query.DataProcessLevelQueryDto;
import com.cnatii.mom.common.data.dto.view.DataProcessLevelViewDto;
import com.cnatii.mom.data.entity.ProcessLevel;
import com.cnatii.mom.data.vo.input.ProcessLevelPostVo;
import com.cnatii.mom.data.vo.input.ProcessLevelPutVo;
import com.cnatii.mom.data.vo.output.ProcessLevelGetVo;
import com.cnatii.mom.data.vo.query.ProcessLevelQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 工序等级 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ProcessLevelMapper {

    ProcessLevelMapper INSTANCE = Mappers.getMapper(ProcessLevelMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DataProcessLevelAddDto }
     */
    DataProcessLevelAddDto postVo2Dto(ProcessLevelPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ProcessLevel }
     */
    ProcessLevel addDto2Entity(DataProcessLevelAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ProcessLevel }>
     */
    List<ProcessLevel> addDtoList2Entity(List<DataProcessLevelAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DataProcessLevelModifyDto }
     */
    DataProcessLevelModifyDto putVo2Dto(ProcessLevelPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ProcessLevel }
     */
    ProcessLevel modifyDto2Entity(DataProcessLevelModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataProcessLevelQueryDto }
     */
    DataProcessLevelQueryDto queryVo2Dto(ProcessLevelQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DataProcessLevelViewDto }
     */
    DataProcessLevelViewDto entity2ViewDto(ProcessLevel source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataProcessLevelViewDto }>
     */
    List<DataProcessLevelViewDto> entityList2ViewDtoList(List<ProcessLevel> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ProcessLevelGetVo }
     */
    ProcessLevelGetVo entity2Vo(ProcessLevel source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProcessLevelGetVo }>
     */
    List<ProcessLevelGetVo> entityList2VoList(List<ProcessLevel> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ProcessLevelGetVo }
     */
    ProcessLevelGetVo viewDto2Vo(DataProcessLevelViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProcessLevelGetVo }>
     */
    List<ProcessLevelGetVo> viewDtoList2Vo(List<DataProcessLevelViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataProcessLevelViewDto }>
     */
    PageInfo<DataProcessLevelViewDto> entityPage2ViewPage(PageInfo<ProcessLevel> source);
}
