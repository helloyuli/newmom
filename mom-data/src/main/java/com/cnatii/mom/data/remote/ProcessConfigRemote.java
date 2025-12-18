package com.cnatii.mom.data.remote;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.data.dto.add.DataProcessLibAddDto;
import com.cnatii.mom.common.data.dto.modify.DataProcessLibModifyDto;
import com.cnatii.mom.common.data.dto.query.DataProcessLibQueryDto;
import com.cnatii.mom.common.data.dto.query.ProcessConfigQueryDto;
import com.cnatii.mom.common.data.dto.view.DataProcessLibViewDto;
import com.cnatii.mom.common.data.dto.view.ProcessConfigViewDto;
import com.cnatii.mom.data.biz.ProcessConfigBiz;
import com.cnatii.mom.data.biz.ProcessLibBiz;
import com.cnatii.mom.data.entity.ProcessConfig;
import com.cnatii.mom.data.mapper.ProcessConfigMapper;
import com.cnatii.mom.data.mapper.ProcessLibMapper;
import com.cnatii.mom.data.service.ProcessLibService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * @author Coke
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/remote/data_process_config")
@Slf4j
public class ProcessConfigRemote {

    private final ProcessConfigBiz biz;

    @PostMapping("/queryList")
    List<ProcessConfigViewDto> queryList(@RequestBody ProcessConfigQueryDto queryDto){
        List<ProcessConfig> processConfigs = biz.queryList(queryDto);
        if (CollUtil.isEmpty(processConfigs)){
            return null;
        }
        return ProcessConfigMapper.INSTANCE.entityList2ViewDtoList(processConfigs);
    }
}
