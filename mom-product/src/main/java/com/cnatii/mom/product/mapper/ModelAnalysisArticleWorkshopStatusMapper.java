package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ModelAnalysisArticleWorkshopStatusAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisArticleWorkshopStatusModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisArticleWorkshopStatusQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisArticleWorkshopStatusViewDto;
import com.cnatii.mom.product.entity.ModelAnalysisArticleWorkshopStatus;
import com.cnatii.mom.product.vo.input.ModelAnalysisArticleWorkshopStatusPostVo;
import com.cnatii.mom.product.vo.input.ModelAnalysisArticleWorkshopStatusPutVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisArticleWorkshopStatusGetVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisArticleWorkshopStatusQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 工价创建货号工段状态表 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-06-03
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelAnalysisArticleWorkshopStatusMapper {

    ModelAnalysisArticleWorkshopStatusMapper INSTANCE = Mappers.getMapper(ModelAnalysisArticleWorkshopStatusMapper.class);

    ModelAnalysisArticleWorkshopStatusAddDto postVo2Dto(ModelAnalysisArticleWorkshopStatusPostVo source);

    ModelAnalysisArticleWorkshopStatus addDto2Entity(ModelAnalysisArticleWorkshopStatusAddDto source);

    List<ModelAnalysisArticleWorkshopStatus> addDtoList2Entity(List<ModelAnalysisArticleWorkshopStatusAddDto> source);

    ModelAnalysisArticleWorkshopStatusModifyDto putVo2Dto(ModelAnalysisArticleWorkshopStatusPutVo source);

    ModelAnalysisArticleWorkshopStatus modifyDto2Entity(ModelAnalysisArticleWorkshopStatusModifyDto source);

    ModelAnalysisArticleWorkshopStatusQueryDto queryVo2Dto(ModelAnalysisArticleWorkshopStatusQueryVo source);

    ModelAnalysisArticleWorkshopStatusViewDto entity2ViewDto(ModelAnalysisArticleWorkshopStatus source);

    List<ModelAnalysisArticleWorkshopStatusViewDto> entityList2ViewDtoList(List<ModelAnalysisArticleWorkshopStatus> source);

    ModelAnalysisArticleWorkshopStatusGetVo entity2Vo(ModelAnalysisArticleWorkshopStatus source);

    List<ModelAnalysisArticleWorkshopStatusGetVo> entityList2VoList(List<ModelAnalysisArticleWorkshopStatus> source);

    ModelAnalysisArticleWorkshopStatusGetVo viewDto2Vo(ModelAnalysisArticleWorkshopStatusViewDto source);

    List<ModelAnalysisArticleWorkshopStatusGetVo> viewDtoList2Vo(List<ModelAnalysisArticleWorkshopStatusViewDto> source);

    PageInfo<ModelAnalysisArticleWorkshopStatusViewDto> entityPage2ViewPage(PageInfo<ModelAnalysisArticleWorkshopStatus> source);
}
