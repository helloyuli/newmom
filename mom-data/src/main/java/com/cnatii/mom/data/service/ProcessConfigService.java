package com.cnatii.mom.data.service;


import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.add.ProcessConfigAddDto;
import com.cnatii.mom.common.data.dto.modify.ProcessConfigModifyDto;
import com.cnatii.mom.common.data.dto.query.ProcessConfigQueryDto;
import com.cnatii.mom.data.entity.ProcessConfig;
import com.cnatii.mom.data.vo.output.ProcessConfigGetVo;

import java.util.List;

/**
 * <p>
 * 流程配置表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface ProcessConfigService {

    /**
     * 新增流程配置表
     * @param addDto
     * @return
     */
    Boolean add(ProcessConfigAddDto addDto);

    /**
     * 编辑
     * @param modifyDto
     * @return
     */
    Boolean update(ProcessConfigModifyDto modifyDto);

    /**
     * 分页列表
     * @param queryProcessConfigDto
     * @return
     */
    RestResult<List<ProcessConfigGetVo>> queryProcessConfigPage(ProcessConfigQueryDto queryProcessConfigDto);

    /**
     * 查询非当前流程配置表列表
     * @param queryProcessConfigDto
     * @return
     */
    List<ProcessConfig> queryNotCurrentList(ProcessConfigQueryDto queryProcessConfigDto);
}
