package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ModelTemplateLendAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelTemplateLendModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelTemplateLendQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelTemplateLendViewDto;
import com.cnatii.mom.product.entity.ModelTemplateLend;
import com.cnatii.mom.product.vo.input.ModelTemplateLendPostVo;
import com.cnatii.mom.product.vo.input.ModelTemplateLendPutVo;
import com.cnatii.mom.product.vo.output.ModelTemplateLendGetVo;
import com.cnatii.mom.product.vo.query.ModelTemplateLendQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 模板管理出借记录表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelTemplateLendMapper {

    ModelTemplateLendMapper INSTANCE = Mappers.getMapper(ModelTemplateLendMapper.class);

    ModelTemplateLendAddDto postVo2Dto(ModelTemplateLendPostVo source);

    ModelTemplateLend addDto2Entity(ModelTemplateLendAddDto source);

    List<ModelTemplateLend> addDtoList2Entity(List<ModelTemplateLendAddDto> source);

    ModelTemplateLendModifyDto putVo2Dto(ModelTemplateLendPutVo source);

    ModelTemplateLend modifyDto2Entity(ModelTemplateLendModifyDto source);

    ModelTemplateLendQueryDto queryVo2Dto(ModelTemplateLendQueryVo source);

    ModelTemplateLendViewDto entity2ViewDto(ModelTemplateLend source);

    List<ModelTemplateLendViewDto> entityList2ViewDtoList(List<ModelTemplateLend> source);

    ModelTemplateLendGetVo entity2Vo(ModelTemplateLend source);

    List<ModelTemplateLendGetVo> entityList2VoList(List<ModelTemplateLend> source);

    ModelTemplateLendGetVo viewDto2Vo(ModelTemplateLendViewDto source);

    List<ModelTemplateLendGetVo> viewDtoList2Vo(List<ModelTemplateLendViewDto> source);

    PageInfo<ModelTemplateLendViewDto> entityPage2ViewPage(PageInfo<ModelTemplateLend> source);
}
