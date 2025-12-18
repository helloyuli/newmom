package com.cnatii.mom.account.mapper;

import com.cnatii.mom.common.account.dto.add.TenantAuthorizeAddDto;
import com.cnatii.mom.common.account.dto.query.TenantAuthorizeQueryDto;
import com.cnatii.mom.common.account.dto.view.TenantAuthorizeViewDto;
import com.cnatii.mom.account.entity.TenantAuthorize;
import com.cnatii.mom.account.vo.input.TenantAuthorizePostVo;
import com.cnatii.mom.account.vo.output.TenantAuthorizeGetVo;
import com.cnatii.mom.account.vo.query.TenantAuthorizeQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 转换器
 * </p>
 *
 * @author zhuangwj
 * @since 2024-10-30
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface TenantAuthorizeMapper {

    TenantAuthorizeMapper INSTANCE = Mappers.getMapper(TenantAuthorizeMapper.class);

    TenantAuthorizeAddDto postVo2Dto(TenantAuthorizePostVo source);

    TenantAuthorize addDto2Entity(TenantAuthorizeAddDto source);

    List<TenantAuthorize> addDtoList2Entity(List<TenantAuthorizeAddDto> source);

    TenantAuthorizeQueryDto queryVo2Dto(TenantAuthorizeQueryVo source);

    TenantAuthorizeViewDto entity2ViewDto(TenantAuthorize source);

    List<TenantAuthorizeViewDto> entityList2ViewDtoList(List<TenantAuthorize> source);

    TenantAuthorizeGetVo entity2Vo(TenantAuthorize source);

    List<TenantAuthorizeGetVo> entityList2VoList(List<TenantAuthorize> source);

    TenantAuthorizeGetVo viewDto2Vo(TenantAuthorizeViewDto source);

    List<TenantAuthorizeGetVo> viewDtoList2Vo(List<TenantAuthorizeViewDto> source);

    PageInfo<TenantAuthorizeViewDto> entityPage2ViewPage(PageInfo<TenantAuthorize> source);
}
