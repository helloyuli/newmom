package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ModelAnalysisOperateAuditAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisOperateAuditModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisOperateAuditQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisOperateAuditViewDto;
import com.cnatii.mom.product.entity.ModelAnalysisOperateAudit;
import com.cnatii.mom.product.vo.input.ModelAnalysisOperateAuditPostVo;
import com.cnatii.mom.product.vo.input.ModelAnalysisOperateAuditPutVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisOperateAuditGetVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisOperateAuditQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 转换器
 * </p>
 *
 * @author WangY
 * @since 2025-04-15
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelAnalysisOperateAuditMapper {

    ModelAnalysisOperateAuditMapper INSTANCE = Mappers.getMapper(ModelAnalysisOperateAuditMapper.class);

    ModelAnalysisOperateAuditAddDto postVo2Dto(ModelAnalysisOperateAuditPostVo source);

    ModelAnalysisOperateAudit addDto2Entity(ModelAnalysisOperateAuditAddDto source);

    List<ModelAnalysisOperateAudit> addDtoList2Entity(List<ModelAnalysisOperateAuditAddDto> source);

    ModelAnalysisOperateAuditModifyDto putVo2Dto(ModelAnalysisOperateAuditPutVo source);

    ModelAnalysisOperateAudit modifyDto2Entity(ModelAnalysisOperateAuditModifyDto source);

    ModelAnalysisOperateAuditQueryDto queryVo2Dto(ModelAnalysisOperateAuditQueryVo source);

    ModelAnalysisOperateAuditViewDto entity2ViewDto(ModelAnalysisOperateAudit source);

    List<ModelAnalysisOperateAuditViewDto> entityList2ViewDtoList(List<ModelAnalysisOperateAudit> source);

    ModelAnalysisOperateAuditGetVo entity2Vo(ModelAnalysisOperateAudit source);

    List<ModelAnalysisOperateAuditGetVo> entityList2VoList(List<ModelAnalysisOperateAudit> source);

    ModelAnalysisOperateAuditGetVo viewDto2Vo(ModelAnalysisOperateAuditViewDto source);

    List<ModelAnalysisOperateAuditGetVo> viewDtoList2Vo(List<ModelAnalysisOperateAuditViewDto> source);

    PageInfo<ModelAnalysisOperateAuditViewDto> entityPage2ViewPage(PageInfo<ModelAnalysisOperateAudit> source);

    @Mappings({
            @Mapping(target = "auditPerson", ignore = true),
            @Mapping(target = "auditPersonName", ignore = true),
            @Mapping(target = "auditTime", ignore = true)
    })
    List<ModelAnalysisOperateAuditAddDto> entityList2AddDtoList(List<ModelAnalysisOperateAudit> source);
}
