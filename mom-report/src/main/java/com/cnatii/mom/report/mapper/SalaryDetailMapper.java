package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.report.dto.add.SalaryDetailAddDto;
import com.cnatii.mom.common.report.dto.modify.SalaryDetailModifyDto;
import com.cnatii.mom.common.report.dto.query.SalaryDetailQueryDto;
import com.cnatii.mom.common.report.dto.view.SalaryDetailViewDto;
import com.cnatii.mom.report.entity.SalaryDetail;
import com.cnatii.mom.report.vo.input.SalaryDetailPostVo;
import com.cnatii.mom.report.vo.input.SalaryDetailPutVo;
import com.cnatii.mom.report.vo.input.poi.EasyPoiSalaryDetailVo;
import com.cnatii.mom.report.vo.output.SalaryDetailGetVo;
import com.cnatii.mom.report.vo.query.SalaryDetailQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 财务工资表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SalaryDetailMapper {

    SalaryDetailMapper INSTANCE = Mappers.getMapper(SalaryDetailMapper.class);

    SalaryDetailAddDto postVo2Dto(SalaryDetailPostVo source);

    SalaryDetail addDto2Entity(SalaryDetailAddDto source);

    List<SalaryDetail> addDtoList2Entity(List<SalaryDetailAddDto> source);

    SalaryDetailModifyDto putVo2Dto(SalaryDetailPutVo source);

    SalaryDetail modifyDto2Entity(SalaryDetailModifyDto source);

    SalaryDetailQueryDto queryVo2Dto(SalaryDetailQueryVo source);

    SalaryDetailViewDto entity2ViewDto(SalaryDetail source);

    List<SalaryDetailViewDto> entityList2ViewDtoList(List<SalaryDetail> source);

    SalaryDetailGetVo entity2Vo(SalaryDetail source);

    List<SalaryDetailGetVo> entityList2VoList(List<SalaryDetail> source);

    SalaryDetailGetVo viewDto2Vo(SalaryDetailViewDto source);

    List<SalaryDetailGetVo> viewDtoList2Vo(List<SalaryDetailViewDto> source);

    PageInfo<SalaryDetailViewDto> entityPage2ViewPage(PageInfo<SalaryDetail> source);

    List<SalaryDetailAddDto> easyPoiList2AddList(List<EasyPoiSalaryDetailVo> source);

    List<EasyPoiSalaryDetailVo> entityList2EasyPoiList(List<SalaryDetail> source);

}
