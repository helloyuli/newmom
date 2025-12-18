package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ModelAnalysisWagesArticleNoAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisWagesArticleNoModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisWagesArticleNoQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisWagesArticleNoViewDto;
import com.cnatii.mom.product.entity.ModelAnalysisWagesArticleNo;
import com.cnatii.mom.product.vo.input.ModelAnalysisWagesArticleNoPostVo;
import com.cnatii.mom.product.vo.input.ModelAnalysisWagesArticleNoPutVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisWagesArticleNoGetVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisWagesArticleNoQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 工序工价提交货号记录表 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-06-19
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelAnalysisWagesArticleNoMapper {

    ModelAnalysisWagesArticleNoMapper INSTANCE = Mappers.getMapper(ModelAnalysisWagesArticleNoMapper.class);

    ModelAnalysisWagesArticleNoAddDto postVo2Dto(ModelAnalysisWagesArticleNoPostVo source);

    ModelAnalysisWagesArticleNo addDto2Entity(ModelAnalysisWagesArticleNoAddDto source);

    List<ModelAnalysisWagesArticleNo> addDtoList2Entity(List<ModelAnalysisWagesArticleNoAddDto> source);

    ModelAnalysisWagesArticleNoModifyDto putVo2Dto(ModelAnalysisWagesArticleNoPutVo source);

    ModelAnalysisWagesArticleNo modifyDto2Entity(ModelAnalysisWagesArticleNoModifyDto source);

    ModelAnalysisWagesArticleNoQueryDto queryVo2Dto(ModelAnalysisWagesArticleNoQueryVo source);

    ModelAnalysisWagesArticleNoViewDto entity2ViewDto(ModelAnalysisWagesArticleNo source);

    List<ModelAnalysisWagesArticleNoViewDto> entityList2ViewDtoList(List<ModelAnalysisWagesArticleNo> source);

    ModelAnalysisWagesArticleNoGetVo entity2Vo(ModelAnalysisWagesArticleNo source);

    List<ModelAnalysisWagesArticleNoGetVo> entityList2VoList(List<ModelAnalysisWagesArticleNo> source);

    ModelAnalysisWagesArticleNoGetVo viewDto2Vo(ModelAnalysisWagesArticleNoViewDto source);

    List<ModelAnalysisWagesArticleNoGetVo> viewDtoList2Vo(List<ModelAnalysisWagesArticleNoViewDto> source);

    PageInfo<ModelAnalysisWagesArticleNoViewDto> entityPage2ViewPage(PageInfo<ModelAnalysisWagesArticleNo> source);
}
