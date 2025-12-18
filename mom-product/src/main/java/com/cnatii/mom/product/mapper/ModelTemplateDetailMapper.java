package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ModelTemplateDetailAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelTemplateDetailModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelTemplateDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelTemplateDetailViewDto;
import com.cnatii.mom.product.entity.ModelTemplateDetail;
import com.cnatii.mom.product.vo.input.ModelTemplateDetailPostVo;
import com.cnatii.mom.product.vo.input.ModelTemplateDetailPutVo;
import com.cnatii.mom.product.vo.output.EasyPoiTemplateDetailVo;
import com.cnatii.mom.product.vo.output.ModelTemplateDetailGetVo;
import com.cnatii.mom.product.vo.query.ModelTemplateDetailQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 模板管理明细表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelTemplateDetailMapper {

    ModelTemplateDetailMapper INSTANCE = Mappers.getMapper(ModelTemplateDetailMapper.class);

    ModelTemplateDetailAddDto postVo2Dto(ModelTemplateDetailPostVo source);

    ModelTemplateDetail addDto2Entity(ModelTemplateDetailAddDto source);

    List<ModelTemplateDetail> addDtoList2Entity(List<ModelTemplateDetailAddDto> source);

    List<ModelTemplateDetailModifyDto> addDtoList2ModifyDtoList(List<ModelTemplateDetailAddDto> source);

    ModelTemplateDetailModifyDto putVo2Dto(ModelTemplateDetailPutVo source);

    ModelTemplateDetail modifyDto2Entity(ModelTemplateDetailModifyDto source);

    ModelTemplateDetailQueryDto queryVo2Dto(ModelTemplateDetailQueryVo source);

    ModelTemplateDetailViewDto entity2ViewDto(ModelTemplateDetail source);

    List<ModelTemplateDetailViewDto> entityList2ViewDtoList(List<ModelTemplateDetail> source);

    ModelTemplateDetailGetVo entity2Vo(ModelTemplateDetail source);

    List<ModelTemplateDetailGetVo> entityList2VoList(List<ModelTemplateDetail> source);

    ModelTemplateDetailGetVo viewDto2Vo(ModelTemplateDetailViewDto source);

    List<ModelTemplateDetailGetVo> viewDtoList2Vo(List<ModelTemplateDetailViewDto> source);

    PageInfo<ModelTemplateDetailViewDto> entityPage2ViewPage(PageInfo<ModelTemplateDetail> source);

    List<ModelTemplateDetailAddDto> addDtoList2AddDtoList(List<ModelTemplateDetailModifyDto> detailList);

    List<ModelTemplateDetail> modifyDtoList2Entity(List<ModelTemplateDetailModifyDto> detailList);

    List<EasyPoiTemplateDetailVo> viewDtoList2EasyPoiList(List<ModelTemplateDetailViewDto> source);
}
