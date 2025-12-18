package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ModelTemplateDetailAddDto;
import com.cnatii.mom.common.product.dto.add.ModelTemplateLendDetailAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelTemplateLendDetailModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelTemplateLendDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelTemplateLendDetailViewDto;
import com.cnatii.mom.product.entity.ModelTemplateLendDetail;
import com.cnatii.mom.product.vo.input.ModelTemplateLendDetailPostVo;
import com.cnatii.mom.product.vo.input.ModelTemplateLendDetailPutVo;
import com.cnatii.mom.product.vo.output.ModelTemplateLendDetailGetVo;
import com.cnatii.mom.product.vo.query.ModelTemplateLendDetailQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 模板管理出借记录详情表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelTemplateLendDetailMapper {

    ModelTemplateLendDetailMapper INSTANCE = Mappers.getMapper(ModelTemplateLendDetailMapper.class);

    ModelTemplateLendDetailAddDto postVo2Dto(ModelTemplateLendDetailPostVo source);

    ModelTemplateLendDetail addDto2Entity(ModelTemplateLendDetailAddDto source);

    List<ModelTemplateLendDetail> addDtoList2Entity(List<ModelTemplateLendDetailAddDto> source);

    ModelTemplateLendDetailModifyDto putVo2Dto(ModelTemplateLendDetailPutVo source);

    ModelTemplateLendDetail modifyDto2Entity(ModelTemplateLendDetailModifyDto source);

    ModelTemplateLendDetailQueryDto queryVo2Dto(ModelTemplateLendDetailQueryVo source);

    ModelTemplateLendDetailViewDto entity2ViewDto(ModelTemplateLendDetail source);

    List<ModelTemplateLendDetailViewDto> entityList2ViewDtoList(List<ModelTemplateLendDetail> source);

    ModelTemplateLendDetailGetVo entity2Vo(ModelTemplateLendDetail source);

    List<ModelTemplateLendDetailGetVo> entityList2VoList(List<ModelTemplateLendDetail> source);

    ModelTemplateLendDetailGetVo viewDto2Vo(ModelTemplateLendDetailViewDto source);

    List<ModelTemplateLendDetailGetVo> viewDtoList2Vo(List<ModelTemplateLendDetailViewDto> source);

    PageInfo<ModelTemplateLendDetailViewDto> entityPage2ViewPage(PageInfo<ModelTemplateLendDetail> source);

    ModelTemplateLendDetailAddDto detailAdd2LendDetailAddDto(ModelTemplateDetailAddDto source);
}
