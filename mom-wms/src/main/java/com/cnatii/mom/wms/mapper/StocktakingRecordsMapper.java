package com.cnatii.mom.wms.mapper;

import com.cnatii.mom.common.wms.dto.add.StocktakingRecordsAddDto;
import com.cnatii.mom.common.wms.dto.modify.StocktakingRecordsModifyDto;
import com.cnatii.mom.common.wms.dto.query.StocktakingRecordsQueryDto;
import com.cnatii.mom.common.wms.dto.view.StocktakingRecordsViewDto;
import com.cnatii.mom.wms.entity.StocktakingRecords;
import com.cnatii.mom.wms.vo.input.StocktakingRecordsPostVo;
import com.cnatii.mom.wms.vo.input.StocktakingRecordsPutVo;
import com.cnatii.mom.wms.vo.output.StocktakingRecordsGetVo;
import com.cnatii.mom.wms.vo.query.StocktakingRecordsQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 盘点记录 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-10-14
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface StocktakingRecordsMapper {

    StocktakingRecordsMapper INSTANCE = Mappers.getMapper(StocktakingRecordsMapper.class);

    StocktakingRecordsAddDto postVo2Dto(StocktakingRecordsPostVo source);

    StocktakingRecords addDto2Entity(StocktakingRecordsAddDto source);

    List<StocktakingRecords> addDtoList2Entity(List<StocktakingRecordsAddDto> source);

    StocktakingRecordsModifyDto putVo2Dto(StocktakingRecordsPutVo source);

    StocktakingRecords modifyDto2Entity(StocktakingRecordsModifyDto source);

    StocktakingRecordsQueryDto queryVo2Dto(StocktakingRecordsQueryVo source);

    StocktakingRecordsViewDto entity2ViewDto(StocktakingRecords source);

    List<StocktakingRecordsViewDto> entityList2ViewDtoList(List<StocktakingRecords> source);

    StocktakingRecordsGetVo entity2Vo(StocktakingRecords source);

    List<StocktakingRecordsGetVo> entityList2VoList(List<StocktakingRecords> source);

    StocktakingRecordsGetVo viewDto2Vo(StocktakingRecordsViewDto source);

    List<StocktakingRecordsGetVo> viewDtoList2Vo(List<StocktakingRecordsViewDto> source);

    PageInfo<StocktakingRecordsViewDto> entityPage2ViewPage(PageInfo<StocktakingRecords> source);
}
