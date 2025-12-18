package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.PreJobAddDto;
import com.cnatii.mom.common.product.dto.modify.PreJobModifyDto;
import com.cnatii.mom.common.product.dto.query.PreJobQueryDto;
import com.cnatii.mom.common.product.dto.view.PreJobViewDto;
import com.cnatii.mom.product.entity.PreJob;
import com.cnatii.mom.product.vo.input.PreJobPostVo;
import com.cnatii.mom.product.vo.input.PreJobPutVo;
import com.cnatii.mom.product.vo.output.PreJobGetVo;
import com.cnatii.mom.product.vo.query.PreJobQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 产前任务 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-10-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface PreJobMapper {

    PreJobMapper INSTANCE = Mappers.getMapper(PreJobMapper.class);

    PreJobAddDto postVo2Dto(PreJobPostVo source);

    PreJob addDto2Entity(PreJobAddDto source);

    List<PreJob> addDtoList2Entity(List<PreJobAddDto> source);

    PreJobModifyDto putVo2Dto(PreJobPutVo source);

    PreJob modifyDto2Entity(PreJobModifyDto source);

    PreJobQueryDto queryVo2Dto(PreJobQueryVo source);

    PreJobViewDto entity2ViewDto(PreJob source);

    List<PreJobViewDto> entityList2ViewDtoList(List<PreJob> source);

    PreJobGetVo entity2Vo(PreJob source);

    List<PreJobGetVo> entityList2VoList(List<PreJob> source);

    PreJobGetVo viewDto2Vo(PreJobViewDto source);

    List<PreJobGetVo> viewDtoList2Vo(List<PreJobViewDto> source);

    PageInfo<PreJobViewDto> entityPage2ViewPage(PageInfo<PreJob> source);
}
