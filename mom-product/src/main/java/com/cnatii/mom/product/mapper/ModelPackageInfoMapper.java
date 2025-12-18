package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ModelPackageInfoAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelPackageInfoModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelPackageInfoQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelPackageInfoViewDto;
import com.cnatii.mom.product.entity.ModelPackageInfo;
import com.cnatii.mom.product.vo.input.ModelPackageInfoPostVo;
import com.cnatii.mom.product.vo.input.ModelPackageInfoPutVo;
import com.cnatii.mom.product.vo.output.ModelPackageInfoGetVo;
import com.cnatii.mom.product.vo.query.ModelPackageInfoQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式包装表 转换器
 * </p>
 *
 * @author WangY
 * @since 2025-01-07
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelPackageInfoMapper {

        ModelPackageInfoMapper INSTANCE = Mappers.getMapper(ModelPackageInfoMapper.class);

        ModelPackageInfoAddDto postVo2Dto(ModelPackageInfoPostVo source);

    ModelPackageInfo addDto2Entity(ModelPackageInfoAddDto source);

    List<ModelPackageInfo> addDtoList2Entity(List<ModelPackageInfoAddDto> source);

        ModelPackageInfoModifyDto putVo2Dto(ModelPackageInfoPutVo source);
    ModelPackageInfo modifyDto2Entity(ModelPackageInfoModifyDto source);

        ModelPackageInfoQueryDto queryVo2Dto(ModelPackageInfoQueryVo source);

        ModelPackageInfoViewDto entity2ViewDto(ModelPackageInfo source);

    List<ModelPackageInfoViewDto> entityList2ViewDtoList(List<ModelPackageInfo> source);

        ModelPackageInfoGetVo entity2Vo(ModelPackageInfo source);

    List<ModelPackageInfoGetVo> entityList2VoList(List<ModelPackageInfo> source);

        ModelPackageInfoGetVo viewDto2Vo(ModelPackageInfoViewDto source);

    List<ModelPackageInfoGetVo> viewDtoList2Vo(List<ModelPackageInfoViewDto> source);

    PageInfo<ModelPackageInfoViewDto> entityPage2ViewPage(PageInfo<ModelPackageInfo> source);
}
