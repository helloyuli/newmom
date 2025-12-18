package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.InstructSettingCropMergeAddDto;
import com.cnatii.mom.common.product.dto.modify.InstructSettingCropMergeModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructSettingCropMergeQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructSettingCropMergeViewDto;
import com.cnatii.mom.product.entity.InstructSettingCropMerge;
import com.cnatii.mom.product.vo.input.InstructSettingCropMergePostVo;
import com.cnatii.mom.product.vo.input.InstructSettingCropMergePutVo;
import com.cnatii.mom.product.vo.output.InstructSettingCropMergeGetVo;
import com.cnatii.mom.product.vo.query.InstructSettingCropMergeQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 工作指令单裁剪信息合并表 转换器
 * </p>
 *
 * @author lfh
 * @since 2025-06-05
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface InstructSettingCropMergeMapper {

    InstructSettingCropMergeMapper INSTANCE = Mappers.getMapper(InstructSettingCropMergeMapper.class);

    InstructSettingCropMergeAddDto postVo2Dto(InstructSettingCropMergePostVo source);

    InstructSettingCropMerge addDto2Entity(InstructSettingCropMergeAddDto source);

    List<InstructSettingCropMerge> addDtoList2Entity(List<InstructSettingCropMergeAddDto> source);

    InstructSettingCropMergeModifyDto putVo2Dto(InstructSettingCropMergePutVo source);

    InstructSettingCropMerge modifyDto2Entity(InstructSettingCropMergeModifyDto source);

    InstructSettingCropMergeQueryDto queryVo2Dto(InstructSettingCropMergeQueryVo source);

    InstructSettingCropMergeViewDto entity2ViewDto(InstructSettingCropMerge source);

    List<InstructSettingCropMergeViewDto> entityList2ViewDtoList(List<InstructSettingCropMerge> source);

    InstructSettingCropMergeGetVo entity2Vo(InstructSettingCropMerge source);

    List<InstructSettingCropMergeGetVo> entityList2VoList(List<InstructSettingCropMerge> source);

    InstructSettingCropMergeGetVo viewDto2Vo(InstructSettingCropMergeViewDto source);

    List<InstructSettingCropMergeGetVo> viewDtoList2Vo(List<InstructSettingCropMergeViewDto> source);

    PageInfo<InstructSettingCropMergeViewDto> entityPage2ViewPage(PageInfo<InstructSettingCropMerge> source);
}
