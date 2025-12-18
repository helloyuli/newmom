package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.ProcessFlowLogAddDto;
import com.cnatii.mom.common.hanger.dto.modify.ProcessFlowLogModifyDto;
import com.cnatii.mom.common.hanger.dto.query.ProcessFlowLogQueryDto;
import com.cnatii.mom.common.hanger.dto.view.ProcessFlowLogViewDto;
import com.cnatii.mom.hanger.entity.ProcessFlowLog;
import com.cnatii.mom.hanger.vo.input.ProcessFlowLogPostVo;
import com.cnatii.mom.hanger.vo.input.ProcessFlowLogPutVo;
import com.cnatii.mom.hanger.vo.output.ProcessFlowLogGetVo;
import com.cnatii.mom.hanger.vo.query.ProcessFlowLogQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式工序流日志表 转换器
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ProcessFlowLogMapper {

    ProcessFlowLogMapper INSTANCE = Mappers.getMapper(ProcessFlowLogMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ProcessFlowLogAddDto }
     */
    ProcessFlowLogAddDto postVo2Dto(ProcessFlowLogPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ProcessFlowLog }
     */
    ProcessFlowLog addDto2Entity(ProcessFlowLogAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ProcessFlowLog }>
     */
    List<ProcessFlowLog> addDtoList2Entity(List<ProcessFlowLogAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ProcessFlowLogModifyDto }
     */
    ProcessFlowLogModifyDto putVo2Dto(ProcessFlowLogPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ProcessFlowLog }
     */
    ProcessFlowLog modifyDto2Entity(ProcessFlowLogModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ProcessFlowLogQueryDto }
     */
    ProcessFlowLogQueryDto queryVo2Dto(ProcessFlowLogQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ProcessFlowLogViewDto }
     */
    ProcessFlowLogViewDto entity2ViewDto(ProcessFlowLog source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProcessFlowLogViewDto }>
     */
    List<ProcessFlowLogViewDto> entityList2ViewDtoList(List<ProcessFlowLog> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ProcessFlowLogGetVo }
     */
    ProcessFlowLogGetVo entity2Vo(ProcessFlowLog source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProcessFlowLogGetVo }>
     */
    List<ProcessFlowLogGetVo> entityList2VoList(List<ProcessFlowLog> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ProcessFlowLogGetVo }
     */
    ProcessFlowLogGetVo viewDto2Vo(ProcessFlowLogViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProcessFlowLogGetVo }>
     */
    List<ProcessFlowLogGetVo> viewDtoList2Vo(List<ProcessFlowLogViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ProcessFlowLogViewDto }>
     */
    PageInfo<ProcessFlowLogViewDto> entityPage2ViewPage(PageInfo<ProcessFlowLog> source);

    /**
     * 查看vo2add dto
     *
     * @param flowLogViewDto 流日志视图dto
     * @return {@link ProcessFlowLogAddDto }
     */
    ProcessFlowLogAddDto viewVo2addDto(ProcessFlowLogViewDto flowLogViewDto);
}
