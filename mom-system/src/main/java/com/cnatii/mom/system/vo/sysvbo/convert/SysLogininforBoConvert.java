package com.cnatii.mom.system.vo.sysvbo.convert;

import com.cnatii.mom.common.system.dto.query.SystemRemoteLogininforDto;
import com.cnatii.mom.system.vo.sysvbo.bo.SysLogininforBo;
import io.github.linpeilie.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

/**
 * 登录日志转换器
 *
 * @author zhujie
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SysLogininforBoConvert extends BaseMapper<SystemRemoteLogininforDto, SysLogininforBo> {

}
