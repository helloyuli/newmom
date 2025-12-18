package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ReportRecordCropWorkshopAuditAddDto;
import com.cnatii.mom.common.product.dto.modify.ReportRecordCropWorkshopAuditModifyDto;
import com.cnatii.mom.common.product.dto.query.ReportRecordCropWorkshopAuditQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordCropWorkshopAuditViewDto;
import com.cnatii.mom.product.entity.ReportRecordCropWorkshopAudit;
import com.cnatii.mom.product.vo.input.ReportRecordCropWorkshopAuditPostVo;
import com.cnatii.mom.product.vo.input.ReportRecordCropWorkshopAuditPutVo;
import com.cnatii.mom.product.vo.output.ReportRecordCropWorkshopAuditGetVo;
import com.cnatii.mom.product.vo.query.ReportRecordCropWorkshopAuditQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 配套报工审核表 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-05-27
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ReportRecordCropWorkshopAuditMapper {

    ReportRecordCropWorkshopAuditMapper INSTANCE = Mappers.getMapper(ReportRecordCropWorkshopAuditMapper.class);

    ReportRecordCropWorkshopAuditAddDto postVo2Dto(ReportRecordCropWorkshopAuditPostVo source);

    ReportRecordCropWorkshopAudit addDto2Entity(ReportRecordCropWorkshopAuditAddDto source);

    List<ReportRecordCropWorkshopAudit> addDtoList2Entity(List<ReportRecordCropWorkshopAuditAddDto> source);

    ReportRecordCropWorkshopAuditModifyDto putVo2Dto(ReportRecordCropWorkshopAuditPutVo source);

    ReportRecordCropWorkshopAudit modifyDto2Entity(ReportRecordCropWorkshopAuditModifyDto source);
    List<ReportRecordCropWorkshopAudit> modifyDtoList2EntityList(List<ReportRecordCropWorkshopAuditModifyDto> source);

    ReportRecordCropWorkshopAuditQueryDto queryVo2Dto(ReportRecordCropWorkshopAuditQueryVo source);

    ReportRecordCropWorkshopAuditViewDto entity2ViewDto(ReportRecordCropWorkshopAudit source);

    List<ReportRecordCropWorkshopAuditViewDto> entityList2ViewDtoList(List<ReportRecordCropWorkshopAudit> source);

    ReportRecordCropWorkshopAuditGetVo entity2Vo(ReportRecordCropWorkshopAudit source);

    List<ReportRecordCropWorkshopAuditGetVo> entityList2VoList(List<ReportRecordCropWorkshopAudit> source);

    ReportRecordCropWorkshopAuditGetVo viewDto2Vo(ReportRecordCropWorkshopAuditViewDto source);

    List<ReportRecordCropWorkshopAuditGetVo> viewDtoList2Vo(List<ReportRecordCropWorkshopAuditViewDto> source);

    PageInfo<ReportRecordCropWorkshopAuditViewDto> entityPage2ViewPage(PageInfo<ReportRecordCropWorkshopAudit> source);
}
