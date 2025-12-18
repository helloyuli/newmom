package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ModelTemplateAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelTemplateBatchAuditDto;
import com.cnatii.mom.common.product.dto.modify.ModelTemplateModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelTemplateQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelTemplateReportQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelTemplateViewDto;
import com.cnatii.mom.product.entity.ModelTemplate;
import com.cnatii.mom.product.vo.input.ModelTemplateBatchAuditVo;
import com.cnatii.mom.product.vo.input.ModelTemplatePostVo;
import com.cnatii.mom.product.vo.input.ModelTemplatePutVo;
import com.cnatii.mom.product.vo.output.EasyPoiTemplateVo;
import com.cnatii.mom.product.vo.output.ModelTemplateGetVo;
import com.cnatii.mom.product.vo.output.ModelTemplateTaGetVo;
import com.cnatii.mom.product.vo.query.ModelTemplateQueryVo;
import com.cnatii.mom.product.vo.query.ModelTemplateReportQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 模板管理主表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelTemplateMapper {

    ModelTemplateMapper INSTANCE = Mappers.getMapper(ModelTemplateMapper.class);

    ModelTemplateAddDto postVo2Dto(ModelTemplatePostVo source);

    ModelTemplate addDto2Entity(ModelTemplateAddDto source);

    List<ModelTemplate> addDtoList2Entity(List<ModelTemplateAddDto> source);

    ModelTemplateModifyDto putVo2Dto(ModelTemplatePutVo source);

    ModelTemplate modifyDto2Entity(ModelTemplateModifyDto source);

    ModelTemplateQueryDto queryVo2Dto(ModelTemplateQueryVo source);

    ModelTemplateViewDto entity2ViewDto(ModelTemplate source);

    List<ModelTemplateViewDto> entityList2ViewDtoList(List<ModelTemplate> source);

    ModelTemplateGetVo entity2Vo(ModelTemplate source);

    List<ModelTemplateGetVo> entityList2VoList(List<ModelTemplate> source);

    ModelTemplateGetVo viewDto2Vo(ModelTemplateViewDto source);

    List<ModelTemplateGetVo> viewDtoList2Vo(List<ModelTemplateViewDto> source);

    PageInfo<ModelTemplateViewDto> entityPage2ViewPage(PageInfo<ModelTemplate> source);

    List<EasyPoiTemplateVo> viewDtoList2EasyPoiList(List<ModelTemplateViewDto> source);

    List<ModelTemplateTaGetVo> taViewDtoList2Vo(List<ModelTemplateViewDto> list);

    ModelTemplateBatchAuditDto batchAuditVo2Dto(ModelTemplateBatchAuditVo auditVo);

    ModelTemplateReportQueryDto reportQueryVo2Dto(ModelTemplateReportQueryVo queryVo);
}
