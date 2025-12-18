package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.BiweeklyPlanDateSnapshotAddDto;
import com.cnatii.mom.common.product.dto.modify.BiweeklyPlanDateSnapshotModifyDto;
import com.cnatii.mom.common.product.dto.query.BiweeklyPlanDateSnapshotQueryDto;
import com.cnatii.mom.common.product.dto.view.BiweeklyPlanDateSnapshotViewDto;
import com.cnatii.mom.product.entity.BiweeklyPlanDateSnapshot;
import com.cnatii.mom.product.vo.input.BiweeklyPlanDateSnapshotPostVo;
import com.cnatii.mom.product.vo.input.BiweeklyPlanDateSnapshotPutVo;
import com.cnatii.mom.product.vo.output.BiweeklyPlanDateSnapshotGetVo;
import com.cnatii.mom.product.vo.query.BiweeklyPlanDateSnapshotQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 双周计划日期关联表推送副本 转换器
 * </p>
 *
 * @author lfh
 * @since 2025-03-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface BiweeklyPlanDateSnapshotMapper {

    BiweeklyPlanDateSnapshotMapper INSTANCE = Mappers.getMapper(BiweeklyPlanDateSnapshotMapper.class);

    BiweeklyPlanDateSnapshotAddDto postVo2Dto(BiweeklyPlanDateSnapshotPostVo source);

    BiweeklyPlanDateSnapshot addDto2Entity(BiweeklyPlanDateSnapshotAddDto source);

    List<BiweeklyPlanDateSnapshot> addDtoList2Entity(List<BiweeklyPlanDateSnapshotAddDto> source);

    BiweeklyPlanDateSnapshotModifyDto putVo2Dto(BiweeklyPlanDateSnapshotPutVo source);

    BiweeklyPlanDateSnapshot modifyDto2Entity(BiweeklyPlanDateSnapshotModifyDto source);

    BiweeklyPlanDateSnapshotQueryDto queryVo2Dto(BiweeklyPlanDateSnapshotQueryVo source);

    BiweeklyPlanDateSnapshotViewDto entity2ViewDto(BiweeklyPlanDateSnapshot source);

    List<BiweeklyPlanDateSnapshotViewDto> entityList2ViewDtoList(List<BiweeklyPlanDateSnapshot> source);

    BiweeklyPlanDateSnapshotGetVo entity2Vo(BiweeklyPlanDateSnapshot source);

    List<BiweeklyPlanDateSnapshotGetVo> entityList2VoList(List<BiweeklyPlanDateSnapshot> source);

    BiweeklyPlanDateSnapshotGetVo viewDto2Vo(BiweeklyPlanDateSnapshotViewDto source);

    List<BiweeklyPlanDateSnapshotGetVo> viewDtoList2Vo(List<BiweeklyPlanDateSnapshotViewDto> source);

    PageInfo<BiweeklyPlanDateSnapshotViewDto> entityPage2ViewPage(PageInfo<BiweeklyPlanDateSnapshot> source);
}
