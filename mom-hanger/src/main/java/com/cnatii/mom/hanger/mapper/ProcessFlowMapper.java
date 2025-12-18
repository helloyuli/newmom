package com.cnatii.mom.hanger.mapper;


import com.cnatii.mom.common.hanger.dto.add.ProcessFlowAddDto;
import com.cnatii.mom.common.hanger.dto.add.ProcessFlowDeleteSyncDto;
import com.cnatii.mom.common.hanger.dto.add.ProcessFlowSyncAddDto;
import com.cnatii.mom.common.hanger.dto.modify.ProcessFlowModifyDto;
import com.cnatii.mom.common.hanger.dto.query.ProcessFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.view.ModelProcessSortDeleteLineViewDto;
import com.cnatii.mom.common.hanger.dto.view.ProcessFlowShowViewDto;
import com.cnatii.mom.common.hanger.dto.view.ProcessFlowToAddDto;
import com.cnatii.mom.common.hanger.dto.view.ProcessFlowViewDto;
import com.cnatii.mom.hanger.entity.ProcessFlow;
import com.cnatii.mom.hanger.vo.input.*;
import com.cnatii.mom.hanger.vo.output.ProcessFlowGetVo;
import com.cnatii.mom.hanger.vo.output.ProcessFlowShowGetVo;
import com.cnatii.mom.hanger.vo.query.ProcessFlowQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式信息-款式工序流 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-11-24
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ProcessFlowMapper {

    ProcessFlowMapper INSTANCE = Mappers.getMapper(ProcessFlowMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ProcessFlowAddDto }
     */
    ProcessFlowAddDto postVo2Dto(ProcessFlowPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ProcessFlow }
     */
    ProcessFlow addDto2Entity(ProcessFlowAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ProcessFlow }>
     */
    List<ProcessFlow> addDtoList2Entity(List<ProcessFlowAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ProcessFlowModifyDto }
     */
    ProcessFlowModifyDto putVo2Dto(ProcessFlowPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ProcessFlow }
     */
    ProcessFlow modifyDto2Entity(ProcessFlowModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ProcessFlowQueryDto }
     */
    ProcessFlowQueryDto queryVo2Dto(ProcessFlowQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ProcessFlowViewDto }
     */
    ProcessFlowViewDto entity2ViewDto(ProcessFlow source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProcessFlowViewDto }>
     */
    List<ProcessFlowViewDto> entityList2ViewDtoList(List<ProcessFlow> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ProcessFlowGetVo }
     */
    ProcessFlowGetVo entity2Vo(ProcessFlow source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProcessFlowGetVo }>
     */
    List<ProcessFlowGetVo> entityList2VoList(List<ProcessFlow> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ProcessFlowGetVo }
     */
    ProcessFlowGetVo viewDto2Vo(ProcessFlowViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProcessFlowGetVo }>
     */
    List<ProcessFlowGetVo> viewDtoList2Vo(List<ProcessFlowViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ProcessFlowViewDto }>
     */
    PageInfo<ProcessFlowViewDto> entityPage2ViewPage(PageInfo<ProcessFlow> source);

    /**
     * 显示视图2显示vo
     *
     * @param source 来源
     * @return {@link List }<{@link ProcessFlowShowGetVo }>
     */
    List<ProcessFlowShowGetVo> showView2ShowVo(List<ProcessFlowShowViewDto> source);

    /**
     * 线路至vo2 dto
     *
     * @param source 来源
     * @return {@link ProcessFlowToAddDto }
     */
    ProcessFlowToAddDto lineToVo2Dto(ProcessFlowToPostVo source);

    /**
     * 删除vo2 dto
     *
     * @param source 来源
     * @return {@link ModelProcessSortDeleteLineViewDto }
     */
    ModelProcessSortDeleteLineViewDto deleteVo2Dto(ModelProcessSortDeleteLinePostVo source);

    /**
     * 查看dto列表2实体列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProcessFlow }>
     */
    List<ProcessFlow> viewDtoList2EntityList(List<ProcessFlowViewDto> source);

}
