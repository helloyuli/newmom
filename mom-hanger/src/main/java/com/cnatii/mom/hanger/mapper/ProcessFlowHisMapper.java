package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.ProcessFlowHisAddDto;
import com.cnatii.mom.common.hanger.dto.modify.ProcessFlowHisModifyDto;
import com.cnatii.mom.common.hanger.dto.query.ProcessFlowHisQueryDto;
import com.cnatii.mom.common.hanger.dto.view.ProcessFlowHisViewDto;
import com.cnatii.mom.hanger.entity.ProcessFlow;
import com.cnatii.mom.hanger.entity.ProcessFlowHis;
import com.cnatii.mom.hanger.vo.input.ProcessFlowHisPostVo;
import com.cnatii.mom.hanger.vo.input.ProcessFlowHisPutVo;
import com.cnatii.mom.hanger.vo.output.ProcessFlowHisGetVo;
import com.cnatii.mom.hanger.vo.query.ProcessFlowHisQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式工序流-历史表 转换器
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ProcessFlowHisMapper {

    ProcessFlowHisMapper INSTANCE = Mappers.getMapper(ProcessFlowHisMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ProcessFlowHisAddDto }
     */
    ProcessFlowHisAddDto postVo2Dto(ProcessFlowHisPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ProcessFlowHis }
     */
    ProcessFlowHis addDto2Entity(ProcessFlowHisAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ProcessFlowHis }>
     */
    List<ProcessFlowHis> addDtoList2Entity(List<ProcessFlowHisAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ProcessFlowHisModifyDto }
     */
    ProcessFlowHisModifyDto putVo2Dto(ProcessFlowHisPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ProcessFlowHis }
     */
    ProcessFlowHis modifyDto2Entity(ProcessFlowHisModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ProcessFlowHisQueryDto }
     */
    ProcessFlowHisQueryDto queryVo2Dto(ProcessFlowHisQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ProcessFlowHisViewDto }
     */
    ProcessFlowHisViewDto entity2ViewDto(ProcessFlowHis source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProcessFlowHisViewDto }>
     */
    List<ProcessFlowHisViewDto> entityList2ViewDtoList(List<ProcessFlowHis> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ProcessFlowHisGetVo }
     */
    ProcessFlowHisGetVo entity2Vo(ProcessFlowHis source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProcessFlowHisGetVo }>
     */
    List<ProcessFlowHisGetVo> entityList2VoList(List<ProcessFlowHis> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ProcessFlowHisGetVo }
     */
    ProcessFlowHisGetVo viewDto2Vo(ProcessFlowHisViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProcessFlowHisGetVo }>
     */
    List<ProcessFlowHisGetVo> viewDtoList2Vo(List<ProcessFlowHisViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ProcessFlowHisViewDto }>
     */
    PageInfo<ProcessFlowHisViewDto> entityPage2ViewPage(PageInfo<ProcessFlowHis> source);

    /**
     * 流实体2添加数据到
     *
     * @param source 来源
     * @return {@link ProcessFlowHisAddDto }
     */
    ProcessFlowHisAddDto flowEntity2AddDto(ProcessFlow source);
}
