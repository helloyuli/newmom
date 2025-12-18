package com.cnatii.mom.data.remote;

import com.cnatii.mom.common.data.dto.query.DataProcessLevelQueryDto;
import com.cnatii.mom.common.data.dto.view.DataProcessLevelViewDto;
import com.cnatii.mom.data.biz.ProcessLevelBiz;
import com.cnatii.mom.data.entity.ProcessLevel;
import com.cnatii.mom.data.mapper.ProcessLevelMapper;
import com.cnatii.mom.data.service.ProcessLevelService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 进程级远程
 *
 * @author zfkkyjy
 * @date 2024/02/18
 */
@RestController
@RequestMapping("/remote/processLevel")
@Slf4j
public class ProcessLevelRemote {

    @Resource
    private ProcessLevelService processLevelService;

    @Resource
    private ProcessLevelBiz processLevelBiz;

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link DataProcessLevelViewDto }>
     */
    @PostMapping("/queryList")
    public List<DataProcessLevelViewDto> queryList(DataProcessLevelQueryDto queryDto){
        return processLevelService.queryList(queryDto);
    }

    /**
     * 查询模型
     *
     * @param queryDto 查询dto
     * @return {@link DataProcessLevelViewDto }
     */
    @PostMapping("/queryModel")
    public DataProcessLevelViewDto queryModel(@RequestBody DataProcessLevelQueryDto queryDto){
        ProcessLevel processLevel = processLevelBiz.queryByModel(queryDto);
        return ProcessLevelMapper.INSTANCE.entity2ViewDto(processLevel);
    }

    /**
     * 根据主键查询对应的数据
     *
     * @param id 身份证件
     * @return {@link DataProcessLevelViewDto }
     */
    @GetMapping("/queryById/{id}")
    public DataProcessLevelViewDto queryById(@PathVariable("id")String id){
        ProcessLevel processLevel = processLevelBiz.queryById(id);
        return ProcessLevelMapper.INSTANCE.entity2ViewDto(processLevel);
    }

}
