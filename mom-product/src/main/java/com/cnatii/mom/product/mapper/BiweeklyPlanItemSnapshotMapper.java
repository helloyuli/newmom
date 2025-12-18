package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.BiweeklyPlanItemSnapshotAddDto;
import com.cnatii.mom.common.product.dto.modify.BiweeklyPlanItemSnapshotModifyDto;
import com.cnatii.mom.common.product.dto.query.BiweeklyPlanItemSnapshotQueryDto;
import com.cnatii.mom.common.product.dto.view.BiweeklyPlanItemSnapshotViewDto;
import com.cnatii.mom.product.entity.BiweeklyPlanItemSnapshot;
import com.cnatii.mom.product.vo.input.BiweeklyPlanItemSnapshotPostVo;
import com.cnatii.mom.product.vo.input.BiweeklyPlanItemSnapshotPutVo;
import com.cnatii.mom.product.vo.output.BiweeklyPlanItemSnapshotGetVo;
import com.cnatii.mom.product.vo.query.BiweeklyPlanItemSnapshotQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 双周计划明细表推送副本 转换器
 * </p>
 *
 * @author lfh
 * @since 2025-03-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface BiweeklyPlanItemSnapshotMapper {

    BiweeklyPlanItemSnapshotMapper INSTANCE = Mappers.getMapper(BiweeklyPlanItemSnapshotMapper.class);

    BiweeklyPlanItemSnapshotAddDto postVo2Dto(BiweeklyPlanItemSnapshotPostVo source);

    BiweeklyPlanItemSnapshot addDto2Entity(BiweeklyPlanItemSnapshotAddDto source);

    List<BiweeklyPlanItemSnapshot> addDtoList2Entity(List<BiweeklyPlanItemSnapshotAddDto> source);

    BiweeklyPlanItemSnapshotModifyDto putVo2Dto(BiweeklyPlanItemSnapshotPutVo source);

    BiweeklyPlanItemSnapshot modifyDto2Entity(BiweeklyPlanItemSnapshotModifyDto source);

    BiweeklyPlanItemSnapshotQueryDto queryVo2Dto(BiweeklyPlanItemSnapshotQueryVo source);

    BiweeklyPlanItemSnapshotViewDto entity2ViewDto(BiweeklyPlanItemSnapshot source);

    List<BiweeklyPlanItemSnapshotViewDto> entityList2ViewDtoList(List<BiweeklyPlanItemSnapshot> source);

    BiweeklyPlanItemSnapshotGetVo entity2Vo(BiweeklyPlanItemSnapshot source);

    List<BiweeklyPlanItemSnapshotGetVo> entityList2VoList(List<BiweeklyPlanItemSnapshot> source);

    BiweeklyPlanItemSnapshotGetVo viewDto2Vo(BiweeklyPlanItemSnapshotViewDto source);

    List<BiweeklyPlanItemSnapshotGetVo> viewDtoList2Vo(List<BiweeklyPlanItemSnapshotViewDto> source);

    PageInfo<BiweeklyPlanItemSnapshotViewDto> entityPage2ViewPage(PageInfo<BiweeklyPlanItemSnapshot> source);
}
