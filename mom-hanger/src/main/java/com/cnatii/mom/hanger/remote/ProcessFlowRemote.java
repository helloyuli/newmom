package com.cnatii.mom.hanger.remote;

import com.cnatii.mom.common.hanger.dto.add.ProcessFlowDeleteSyncDto;
import com.cnatii.mom.common.hanger.dto.add.ProcessFlowSyncAddDto;
import com.cnatii.mom.hanger.service.ProcessFlowService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 款式工序流同步
 *
 * @author WangY
 * @date 2023/12/19
 */
@RestController
@Slf4j
@RequestMapping("/remote/hangerProcessFlow")
public class ProcessFlowRemote {


    private final ProcessFlowService service;

    @Autowired
    public ProcessFlowRemote(ProcessFlowService service) {
        this.service = service;
    }


    /**
     * 款式工序增加的时候同步到款式工序流
     *
     * @param processFlowSyncAddDto 进程流同步添加dto
     * @return {@link Boolean}
     */
    @PostMapping("/syncProcess")
    @Operation(summary = "同步工序")
    public Boolean syncProcess(@RequestBody ProcessFlowSyncAddDto processFlowSyncAddDto){
        return service.syncProcess(processFlowSyncAddDto);

    }

    /**
     * 款式工序删除同步接口
     *
     * @param deleteSyncDto 删除同步dto
     * @return {@link Boolean}
     */
    @PostMapping("/deleteSyncProcess")
    @Operation(summary = "款式工序删除同步")
    public Boolean deleteSyncProcess(@RequestBody ProcessFlowDeleteSyncDto deleteSyncDto){
        return service.deleteSyncProcess(deleteSyncDto);
    }

    /**
     * 分阶段同步工序
     *
     * @param processFlowSyncAddDto 进程流同步添加dto
     * @return {@link Boolean}
     */
    @PostMapping("/stageSyncProcess")
    @Operation(summary = "阶段同步工序")
    public Boolean stageSyncProcess(@RequestBody ProcessFlowSyncAddDto processFlowSyncAddDto){
        return service.stageSyncProcess(processFlowSyncAddDto);
    }

}
