package com.cnatii.mom.auth.domain.convert;

import com.cnatii.mom.auth.domain.vo.TenantListVo;
import com.cnatii.mom.common.system.dto.query.SystemRemoteTenantDto;
import io.github.linpeilie.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

/**
 * 租户vo转换器
 *
 * @author zhujie
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TenantVoConvert extends BaseMapper<SystemRemoteTenantDto, TenantListVo> {

}
