package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.ProcessConfigAddDto;
import com.cnatii.mom.common.data.dto.modify.ProcessConfigModifyDto;
import com.cnatii.mom.common.data.dto.query.ProcessConfigQueryDto;
import com.cnatii.mom.common.data.dto.view.ProcessConfigViewDto;
import com.cnatii.mom.data.entity.ProcessConfig;
import com.cnatii.mom.data.vo.input.ProcessConfigPostVo;
import com.cnatii.mom.data.vo.input.ProcessConfigPutVo;
import com.cnatii.mom.data.vo.output.ProcessConfigGetVo;
import com.cnatii.mom.data.vo.query.ProcessConfigQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 流程配置表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ProcessConfigMapper {

    ProcessConfigMapper INSTANCE = Mappers.getMapper(ProcessConfigMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ProcessConfigAddDto }
     */
    ProcessConfigAddDto postVo2Dto(ProcessConfigPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ProcessConfig }
     */
    ProcessConfig addDto2Entity(ProcessConfigAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ProcessConfig }>
     */
    List<ProcessConfig> addDtoList2Entity(List<ProcessConfigAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ProcessConfigModifyDto }
     */
    ProcessConfigModifyDto putVo2Dto(ProcessConfigPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ProcessConfig }
     */
    ProcessConfig modifyDto2Entity(ProcessConfigModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ProcessConfigQueryDto }
     */
    ProcessConfigQueryDto queryVo2Dto(ProcessConfigQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ProcessConfigViewDto }
     */
    ProcessConfigViewDto entity2ViewDto(ProcessConfig source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProcessConfigViewDto }>
     */
    List<ProcessConfigViewDto> entityList2ViewDtoList(List<ProcessConfig> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ProcessConfigGetVo }
     */
    ProcessConfigGetVo entity2Vo(ProcessConfig source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProcessConfigGetVo }>
     */
    List<ProcessConfigGetVo> entityList2VoList(List<ProcessConfig> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ProcessConfigGetVo }
     */
    ProcessConfigGetVo viewDto2Vo(ProcessConfigViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProcessConfigGetVo }>
     */
    List<ProcessConfigGetVo> viewDtoList2Vo(List<ProcessConfigViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ProcessConfigViewDto }>
     */
    PageInfo<ProcessConfigViewDto> entityPage2ViewPage(PageInfo<ProcessConfig> source);
}
