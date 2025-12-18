package com.cnatii.mom.data.service;

import com.cnatii.mom.common.data.dto.add.AuditProcessAppointAddDto;
import com.cnatii.mom.common.data.dto.modify.AuditProcessAppointModifyDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessAppointQueryDto;
import com.cnatii.mom.common.data.dto.view.AuditProcessAppointViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 审核流程配置指定表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-07-24
 */
public interface AuditProcessAppointService {

    /**
     * 生成审核流程配置指定表
     *
     * @param processAppointAddDtoList 流程配置指定表添加参数
     * @return {@link Boolean }
     */
    Boolean batchAdd(List<AuditProcessAppointAddDto> processAppointAddDtoList);
}
