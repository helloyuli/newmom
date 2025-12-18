package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ModelAnalysisArticleAuditHisAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisArticleAuditHisModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisArticleAuditHisQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisArticleAuditHisViewDto;
import com.cnatii.mom.product.entity.ModelAnalysisArticleAuditHis;
import com.cnatii.mom.product.vo.input.ModelAnalysisArticleAuditHisPostVo;
import com.cnatii.mom.product.vo.input.ModelAnalysisArticleAuditHisPutVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisArticleAuditHisGetVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisArticleAuditHisQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 工价审核记录表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-10-25
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelAnalysisArticleAuditHisMapper {

    ModelAnalysisArticleAuditHisMapper INSTANCE = Mappers.getMapper(ModelAnalysisArticleAuditHisMapper.class);

    ModelAnalysisArticleAuditHisAddDto postVo2Dto(ModelAnalysisArticleAuditHisPostVo source);

    ModelAnalysisArticleAuditHis addDto2Entity(ModelAnalysisArticleAuditHisAddDto source);

    List<ModelAnalysisArticleAuditHis> addDtoList2Entity(List<ModelAnalysisArticleAuditHisAddDto> source);

    ModelAnalysisArticleAuditHisModifyDto putVo2Dto(ModelAnalysisArticleAuditHisPutVo source);

    ModelAnalysisArticleAuditHis modifyDto2Entity(ModelAnalysisArticleAuditHisModifyDto source);

    ModelAnalysisArticleAuditHisQueryDto queryVo2Dto(ModelAnalysisArticleAuditHisQueryVo source);

    ModelAnalysisArticleAuditHisViewDto entity2ViewDto(ModelAnalysisArticleAuditHis source);

    List<ModelAnalysisArticleAuditHisViewDto> entityList2ViewDtoList(List<ModelAnalysisArticleAuditHis> source);

    ModelAnalysisArticleAuditHisGetVo entity2Vo(ModelAnalysisArticleAuditHis source);

    List<ModelAnalysisArticleAuditHisGetVo> entityList2VoList(List<ModelAnalysisArticleAuditHis> source);

    ModelAnalysisArticleAuditHisGetVo viewDto2Vo(ModelAnalysisArticleAuditHisViewDto source);

    List<ModelAnalysisArticleAuditHisGetVo> viewDtoList2Vo(List<ModelAnalysisArticleAuditHisViewDto> source);

    PageInfo<ModelAnalysisArticleAuditHisViewDto> entityPage2ViewPage(PageInfo<ModelAnalysisArticleAuditHis> source);
}
