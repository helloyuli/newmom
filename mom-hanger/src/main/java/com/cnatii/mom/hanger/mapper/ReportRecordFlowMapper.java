package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.ReportRecordFlowAddDto;
import com.cnatii.mom.common.hanger.dto.modify.ReportRecordFlowModifyDto;
import com.cnatii.mom.common.hanger.dto.query.ReportRecordFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.view.ReportRecordFlowViewDto;
import com.cnatii.mom.hanger.entity.ReportRecordFlow;
import com.cnatii.mom.hanger.vo.input.ReportRecordFlowPostVo;
import com.cnatii.mom.hanger.vo.input.ReportRecordFlowPutVo;
import com.cnatii.mom.hanger.vo.input.ReportRecordFlowTotalPostVo;
import com.cnatii.mom.hanger.vo.output.ReportRecordFlowGetVo;
import com.cnatii.mom.hanger.vo.query.ReportRecordFlowQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 线外单件流报工表 转换器
 * </p>
 *
 * @author WangY
 * @since 2025-03-19
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ReportRecordFlowMapper {


    ReportRecordFlowMapper INSTANCE = Mappers.getMapper(ReportRecordFlowMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ReportRecordFlowAddDto }
     */
    ReportRecordFlowAddDto postVo2Dto(ReportRecordFlowPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ReportRecordFlow }
     */
    ReportRecordFlow addDto2Entity(ReportRecordFlowAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ReportRecordFlow }>
     */
    List<ReportRecordFlow> addDtoList2Entity(List<ReportRecordFlowAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ReportRecordFlowModifyDto }
     */
    ReportRecordFlowModifyDto putVo2Dto(ReportRecordFlowPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ReportRecordFlow }
     */
    ReportRecordFlow modifyDto2Entity(ReportRecordFlowModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ReportRecordFlowQueryDto }
     */
    ReportRecordFlowQueryDto queryVo2Dto(ReportRecordFlowQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link ReportRecordFlowViewDto }
     */
    ReportRecordFlowViewDto entity2ViewDto(ReportRecordFlow source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ReportRecordFlowViewDto }>
     */
    List<ReportRecordFlowViewDto> entityList2ViewDtoList(List<ReportRecordFlow> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ReportRecordFlowGetVo }
     */
    ReportRecordFlowGetVo entity2Vo(ReportRecordFlow source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ReportRecordFlowGetVo }>
     */
    List<ReportRecordFlowGetVo> entityList2VoList(List<ReportRecordFlow> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link ReportRecordFlowGetVo }
     */
    ReportRecordFlowGetVo viewDto2Vo(ReportRecordFlowViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ReportRecordFlowGetVo }>
     */
    List<ReportRecordFlowGetVo> viewDtoList2Vo(List<ReportRecordFlowViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ReportRecordFlowViewDto }>
     */
    PageInfo<ReportRecordFlowViewDto> entityPage2ViewPage(PageInfo<ReportRecordFlow> source);
    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ReportRecordFlowGetVo }>
     */
    List<ReportRecordFlowGetVo> entityDtoList2Vo(List<ReportRecordFlow> source);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ReportRecordFlowAddDto }
     */
    ReportRecordFlowAddDto postVoDto(ReportRecordFlowTotalPostVo source);
}
