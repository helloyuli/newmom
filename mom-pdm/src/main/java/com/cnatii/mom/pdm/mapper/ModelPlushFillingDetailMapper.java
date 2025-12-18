package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.ModelPlushFillingDetailAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelPlushFillingDetailModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPlushFillingDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelPlushFillingDetailViewDto;
import com.cnatii.mom.pdm.entity.ModelPlushFillingDetail;
import com.cnatii.mom.pdm.vo.input.ModelPlushFillingDetailPostVo;
import com.cnatii.mom.pdm.vo.input.ModelPlushFillingDetailPutVo;
import com.cnatii.mom.pdm.vo.output.ModelPlushFillingDetailGetVo;
import com.cnatii.mom.pdm.vo.query.ModelPlushFillingDetailQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式详情充绒明细表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-07-03
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelPlushFillingDetailMapper {

    ModelPlushFillingDetailMapper INSTANCE = Mappers.getMapper(ModelPlushFillingDetailMapper.class);

    ModelPlushFillingDetailAddDto postVo2Dto(ModelPlushFillingDetailPostVo source);

    ModelPlushFillingDetail addDto2Entity(ModelPlushFillingDetailAddDto source);

    List<ModelPlushFillingDetail> addDtoList2Entity(List<ModelPlushFillingDetailAddDto> source);

    ModelPlushFillingDetailModifyDto putVo2Dto(ModelPlushFillingDetailPutVo source);

    ModelPlushFillingDetail modifyDto2Entity(ModelPlushFillingDetailModifyDto source);

    ModelPlushFillingDetailQueryDto queryVo2Dto(ModelPlushFillingDetailQueryVo source);

    ModelPlushFillingDetailViewDto entity2ViewDto(ModelPlushFillingDetail source);

    List<ModelPlushFillingDetailViewDto> entityList2ViewDtoList(List<ModelPlushFillingDetail> source);

    ModelPlushFillingDetailGetVo entity2Vo(ModelPlushFillingDetail source);

    List<ModelPlushFillingDetailGetVo> entityList2VoList(List<ModelPlushFillingDetail> source);

    ModelPlushFillingDetailGetVo viewDto2Vo(ModelPlushFillingDetailViewDto source);

    List<ModelPlushFillingDetailGetVo> viewDtoList2Vo(List<ModelPlushFillingDetailViewDto> source);

    PageInfo<ModelPlushFillingDetailViewDto> entityPage2ViewPage(PageInfo<ModelPlushFillingDetail> source);
}
