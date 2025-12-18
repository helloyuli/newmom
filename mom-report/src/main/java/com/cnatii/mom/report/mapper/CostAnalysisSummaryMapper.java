package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.report.dto.add.CostAnalysisSummaryAddDto;
import com.cnatii.mom.common.report.dto.modify.CostAnalysisSummaryModifyDto;
import com.cnatii.mom.common.report.dto.query.CostAnalysisSummaryQueryDto;
import com.cnatii.mom.common.report.dto.view.CostAnalysisSummaryViewDto;
import com.cnatii.mom.report.entity.CostAnalysisSummary;
import com.cnatii.mom.report.vo.export.PoiCostAnalysisSummaryVo;
import com.cnatii.mom.report.vo.input.CostAnalysisSummaryPostVo;
import com.cnatii.mom.report.vo.input.CostAnalysisSummaryPutVo;
import com.cnatii.mom.report.vo.output.CostAnalysisSummaryGetVo;
import com.cnatii.mom.report.vo.query.CostAnalysisSummaryQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 成本分析汇总表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-11-06
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface CostAnalysisSummaryMapper {

    CostAnalysisSummaryMapper INSTANCE = Mappers.getMapper(CostAnalysisSummaryMapper.class);

    CostAnalysisSummaryAddDto postVo2Dto(CostAnalysisSummaryPostVo source);

    CostAnalysisSummary addDto2Entity(CostAnalysisSummaryAddDto source);

    List<CostAnalysisSummary> addDtoList2Entity(List<CostAnalysisSummaryAddDto> source);

    CostAnalysisSummaryModifyDto putVo2Dto(CostAnalysisSummaryPutVo source);

    CostAnalysisSummary modifyDto2Entity(CostAnalysisSummaryModifyDto source);

    CostAnalysisSummaryQueryDto queryVo2Dto(CostAnalysisSummaryQueryVo source);

    CostAnalysisSummaryViewDto entity2ViewDto(CostAnalysisSummary source);

    List<CostAnalysisSummaryViewDto> entityList2ViewDtoList(List<CostAnalysisSummary> source);

    CostAnalysisSummaryGetVo entity2Vo(CostAnalysisSummary source);

    List<CostAnalysisSummaryGetVo> entityList2VoList(List<CostAnalysisSummary> source);

    CostAnalysisSummaryGetVo viewDto2Vo(CostAnalysisSummaryViewDto source);

    List<CostAnalysisSummaryGetVo> viewDtoList2Vo(List<CostAnalysisSummaryViewDto> source);

    PageInfo<CostAnalysisSummaryViewDto> entityPage2ViewPage(PageInfo<CostAnalysisSummary> source);

    PageInfo<CostAnalysisSummaryViewDto> modelPage2ViewPage(PageInfo<ModelViewDto> source);

    List<CostAnalysisSummaryViewDto> modelList2ViewList(List<ModelViewDto> source);

    List<PoiCostAnalysisSummaryVo> viewList2PoiList(List<CostAnalysisSummaryViewDto> source);

    CostAnalysisSummaryAddDto poi2AddDto(PoiCostAnalysisSummaryVo source);
}
