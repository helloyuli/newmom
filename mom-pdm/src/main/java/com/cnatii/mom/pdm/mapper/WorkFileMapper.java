package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.WorkFileAddDto;
import com.cnatii.mom.common.pdm.dto.modify.WorkFileModifyDto;
import com.cnatii.mom.common.pdm.dto.query.WorkFileQueryDto;
import com.cnatii.mom.common.pdm.dto.view.WorkFileViewDto;
import com.cnatii.mom.pdm.entity.WorkFile;
import com.cnatii.mom.pdm.vo.input.WorkFilePostVo;
import com.cnatii.mom.pdm.vo.input.WorkFilePutVo;
import com.cnatii.mom.pdm.vo.output.WorkFileGetVo;
import com.cnatii.mom.pdm.vo.query.WorkFileQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 生产文件库 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-06-26
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface WorkFileMapper {

        WorkFileMapper INSTANCE = Mappers.getMapper(WorkFileMapper.class);

        WorkFileAddDto postVo2Dto(WorkFilePostVo source);

    WorkFile addDto2Entity(WorkFileAddDto source);

    List<WorkFile> addDtoList2Entity(List<WorkFileAddDto> source);

        WorkFileModifyDto putVo2Dto(WorkFilePutVo source);
    WorkFile modifyDto2Entity(WorkFileModifyDto source);

        WorkFileQueryDto queryVo2Dto(WorkFileQueryVo source);

        WorkFileViewDto entity2ViewDto(WorkFile source);

    List<WorkFileViewDto> entityList2ViewDtoList(List<WorkFile> source);

        WorkFileGetVo entity2Vo(WorkFile source);

    List<WorkFileGetVo> entityList2VoList(List<WorkFile> source);

        WorkFileGetVo viewDto2Vo(WorkFileViewDto source);

    List<WorkFileGetVo> viewDtoList2Vo(List<WorkFileViewDto> source);

    PageInfo<WorkFileViewDto> entityPage2ViewPage(PageInfo<WorkFile> source);
}
