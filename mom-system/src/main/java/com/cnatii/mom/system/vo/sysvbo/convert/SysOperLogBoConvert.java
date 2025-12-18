package com.cnatii.mom.system.vo.sysvbo.convert;

import com.cnatii.mom.common.system.dto.query.SystemRemoteOperLogDto;
import com.cnatii.mom.system.vo.sysvbo.bo.SysOperLogBo;
import io.github.linpeilie.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

/**
 * 操作日志转换器
 *
 * @author zhujie
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SysOperLogBoConvert extends BaseMapper<SystemRemoteOperLogDto, SysOperLogBo> {

    /**
     * RemoteOperLogBoToSysOperLogBo
     *
     * @param systemRemoteOperLogDto 待转换对象
     * @return 转换后对象
     */
    @Mapping(target = "businessTypes", ignore = true)
    SysOperLogBo convert(SystemRemoteOperLogDto systemRemoteOperLogDto);
}
