package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.report.dto.add.DailyAssetVolumeAddDto;
import com.cnatii.mom.common.report.dto.modify.DailyAssetVolumeModifyDto;
import com.cnatii.mom.common.report.dto.query.DailyAssetVolumeQueryDto;
import com.cnatii.mom.common.report.dto.view.DailyAssetVolumeViewDto;
import com.cnatii.mom.report.entity.DailyAssetVolume;
import com.cnatii.mom.report.vo.export.DailyAssetVolumeExportVo;
import com.cnatii.mom.report.vo.input.DailyAssetVolumePostVo;
import com.cnatii.mom.report.vo.input.DailyAssetVolumePutVo;
import com.cnatii.mom.report.vo.output.DailyAssetTopExportVo;
import com.cnatii.mom.report.vo.output.DailyAssetVolumeGetVo;
import com.cnatii.mom.report.vo.query.DailyAssetVolumeQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 日件资产量报表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-09-13
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface DailyAssetVolumeMapper {

    DailyAssetVolumeMapper INSTANCE = Mappers.getMapper(DailyAssetVolumeMapper.class);

    DailyAssetVolumeAddDto postVo2Dto(DailyAssetVolumePostVo source);

    DailyAssetVolume addDto2Entity(DailyAssetVolumeAddDto source);

    List<DailyAssetVolume> addDtoList2Entity(List<DailyAssetVolumeAddDto> source);

    DailyAssetVolumeModifyDto putVo2Dto(DailyAssetVolumePutVo source);

    DailyAssetVolume modifyDto2Entity(DailyAssetVolumeModifyDto source);

    DailyAssetVolumeQueryDto queryVo2Dto(DailyAssetVolumeQueryVo source);

    DailyAssetVolumeViewDto entity2ViewDto(DailyAssetVolume source);

    List<DailyAssetVolumeViewDto> entityList2ViewDtoList(List<DailyAssetVolume> source);

    DailyAssetVolumeGetVo entity2Vo(DailyAssetVolume source);

    List<DailyAssetVolumeGetVo> entityList2VoList(List<DailyAssetVolume> source);

    DailyAssetVolumeGetVo viewDto2Vo(DailyAssetVolumeViewDto source);

    List<DailyAssetVolumeGetVo> viewDtoList2Vo(List<DailyAssetVolumeViewDto> source);

    PageInfo<DailyAssetVolumeViewDto> entityPage2ViewPage(PageInfo<DailyAssetVolume> source);

    List<DailyAssetVolumeExportVo> entityList2ExportList(List<DailyAssetVolume> source);

    List<DailyAssetTopExportVo> entityList2TopExportList(List<DailyAssetVolume> source);
}
