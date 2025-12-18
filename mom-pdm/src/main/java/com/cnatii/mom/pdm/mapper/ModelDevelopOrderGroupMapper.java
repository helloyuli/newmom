package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.ModelDevelopOrderGroupAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelDevelopOrderGroupModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelDevelopOrderGroupQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelDevelopOrderGroupViewDto;
import com.cnatii.mom.pdm.entity.ModelDevelopOrderGroup;
import com.cnatii.mom.pdm.vo.input.ModelDevelopOrderGroupPostVo;
import com.cnatii.mom.pdm.vo.input.ModelDevelopOrderGroupPutVo;
import com.cnatii.mom.pdm.vo.output.ModelDevelopOrderGroupGetVo;
import com.cnatii.mom.pdm.vo.query.ModelDevelopOrderGroupQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 开发订单货号表 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-06-05
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelDevelopOrderGroupMapper {

    ModelDevelopOrderGroupMapper INSTANCE = Mappers.getMapper(ModelDevelopOrderGroupMapper.class);

    ModelDevelopOrderGroupAddDto postVo2Dto(ModelDevelopOrderGroupPostVo source);

    ModelDevelopOrderGroup addDto2Entity(ModelDevelopOrderGroupAddDto source);

    List<ModelDevelopOrderGroup> addDtoList2Entity(List<ModelDevelopOrderGroupAddDto> source);

    ModelDevelopOrderGroupModifyDto putVo2Dto(ModelDevelopOrderGroupPutVo source);

    ModelDevelopOrderGroup modifyDto2Entity(ModelDevelopOrderGroupModifyDto source);

    ModelDevelopOrderGroupQueryDto queryVo2Dto(ModelDevelopOrderGroupQueryVo source);

    ModelDevelopOrderGroupViewDto entity2ViewDto(ModelDevelopOrderGroup source);

    List<ModelDevelopOrderGroupViewDto> entityList2ViewDtoList(List<ModelDevelopOrderGroup> source);

    ModelDevelopOrderGroupGetVo entity2Vo(ModelDevelopOrderGroup source);

    List<ModelDevelopOrderGroupGetVo> entityList2VoList(List<ModelDevelopOrderGroup> source);

    ModelDevelopOrderGroupGetVo viewDto2Vo(ModelDevelopOrderGroupViewDto source);

    List<ModelDevelopOrderGroupGetVo> viewDtoList2Vo(List<ModelDevelopOrderGroupViewDto> source);

    PageInfo<ModelDevelopOrderGroupViewDto> entityPage2ViewPage(PageInfo<ModelDevelopOrderGroup> source);
}
