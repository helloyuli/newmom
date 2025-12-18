package com.cnatii.mom.system.mapper;

import com.cnatii.mom.common.system.dto.add.WorkFileAddDto;
import com.cnatii.mom.common.system.dto.modify.WorkFileModifyDto;
import com.cnatii.mom.common.system.dto.query.WorkFileQueryDto;
import com.cnatii.mom.common.system.dto.view.WorkFileViewDto;
import com.cnatii.mom.system.entity.WorkFile;
import com.cnatii.mom.system.vo.input.WorkFilePostVo;
import com.cnatii.mom.system.vo.input.WorkFilePutVo;
import com.cnatii.mom.system.vo.output.WorkFileGetVo;
import com.cnatii.mom.system.vo.query.WorkFileQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 公共文件库 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-07-04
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
