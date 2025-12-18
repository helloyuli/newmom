package com.cnatii.mom.system.remote;

import com.cnatii.mom.common.system.dto.query.SystemFunctionQueryDto;
import com.cnatii.mom.common.system.dto.sync.SystemFunctionSyncDto;
import com.cnatii.mom.common.system.dto.view.SystemFunctionViewDto;
import com.cnatii.mom.system.biz.SystemFunctionBiz;
import com.cnatii.mom.system.entity.SystemFunction;
import com.cnatii.mom.system.mapper.SystemFunctionMapper;
import com.cnatii.mom.system.service.SystemFunctionMenuMapService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 系统功能
 *
 * @author zhuangwj
 * @date 2023/12/23
 */
@RestController
@Slf4j
@RequestMapping("/remote/systemFunction")
public class SystemFunctionRemote {

    @Resource
    private SystemFunctionMenuMapService mapService;

    @Resource
    private SystemFunctionBiz functionBiz;

    /**
     * 查询系统功能
     */
    @PostMapping("/queryList")
    List<SystemFunctionViewDto> queryList(@RequestBody SystemFunctionQueryDto queryDto) {
        return SystemFunctionMapper.INSTANCE.entityList2ViewDtoList(functionBiz.queryList(queryDto));
    }

    /**
     * 根据条件查询系统功能
     *
     * @param queryDto 查询条件
     * @return 系统功能信息
     */
    @PostMapping("/queryByModel")
    SystemFunctionViewDto queryByModel(@RequestBody SystemFunctionQueryDto queryDto) {
        SystemFunction function = functionBiz.queryByModel(queryDto);
        if (function == null) {
            return null;
        }
        return SystemFunctionMapper.INSTANCE.entity2ViewDto(function);
    }

    /**
     * 同步系统功能和系统功能菜单映射
     *
     * @param syncDto 同步数据
     */
    @PostMapping("/sync")
    void syncSystemFunctions(@RequestBody SystemFunctionSyncDto syncDto) {
        mapService.syncSystemFunctions(syncDto);
    }
}
