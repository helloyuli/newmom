package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.PatchManageAddDto;
import com.cnatii.mom.common.product.dto.modify.PatchManageModifyDto;
import com.cnatii.mom.common.product.dto.query.PatchManageQueryDto;
import com.cnatii.mom.common.product.dto.view.PatchManageViewDto;
import com.cnatii.mom.product.entity.PatchManage;
import com.cnatii.mom.product.vo.input.PatchManagePostVo;
import com.cnatii.mom.product.vo.input.PatchManagePutVo;
import com.cnatii.mom.product.vo.output.PatchManageGetVo;
import com.cnatii.mom.product.vo.query.PatchManageQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 补片管理表 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-09-13
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface PatchManageMapper {

    PatchManageMapper INSTANCE = Mappers.getMapper(PatchManageMapper.class);

    PatchManageAddDto postVo2Dto(PatchManagePostVo source);

    PatchManage addDto2Entity(PatchManageAddDto source);

    List<PatchManage> addDtoList2Entity(List<PatchManageAddDto> source);

    PatchManageModifyDto putVo2Dto(PatchManagePutVo source);

    PatchManage modifyDto2Entity(PatchManageModifyDto source);

    PatchManageQueryDto queryVo2Dto(PatchManageQueryVo source);

    PatchManageViewDto entity2ViewDto(PatchManage source);

    List<PatchManageViewDto> entityList2ViewDtoList(List<PatchManage> source);

    PatchManageGetVo entity2Vo(PatchManage source);

    List<PatchManageGetVo> entityList2VoList(List<PatchManage> source);

    PatchManageGetVo viewDto2Vo(PatchManageViewDto source);

    List<PatchManageGetVo> viewDtoList2Vo(List<PatchManageViewDto> source);

    PageInfo<PatchManageViewDto> entityPage2ViewPage(PageInfo<PatchManage> source);
}
