package com.cnatii.mom.data.controller;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.system.Channel;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.data.biz.ProcessConfigBiz;
import com.cnatii.mom.common.data.dto.add.ProcessConfigAddDto;
import com.cnatii.mom.common.data.dto.modify.ProcessConfigModifyDto;
import com.cnatii.mom.common.data.dto.query.ProcessConfigQueryDto;
import com.cnatii.mom.common.data.dto.view.ProcessConfigViewDto;
import com.cnatii.mom.data.entity.ProcessConfig;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.mapper.ProcessConfigMapper;
import com.cnatii.mom.data.service.ProcessConfigService;
import com.cnatii.mom.data.vo.input.ProcessConfigPostVo;
import com.cnatii.mom.data.vo.input.ProcessConfigPutVo;
import com.cnatii.mom.data.vo.output.ProcessConfigGetVo;
import com.cnatii.mom.data.vo.query.ProcessConfigQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 流程配置表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/process-config")
@Tag(name = "流程配置表")
public class ProcessConfigController {

    private final ProcessConfigBiz biz;
    private final ProcessConfigService service;

    @Autowired(required = false)
    public ProcessConfigController(ProcessConfigBiz biz, ProcessConfigService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成流程配置表
     *
     * @param postProcessConfigVo 生成流程配置表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增流程配置表")
    public RestResult<String> add(@RequestBody @Valid ProcessConfigPostVo postProcessConfigVo) {

        // 1、新增处理
        ProcessConfigAddDto addDto = ProcessConfigMapper.INSTANCE.postVo2Dto(postProcessConfigVo);
//        addDto.setDefaultResponsibilityPersonId(String.join(",", postProcessConfigVo.getResponsibilityPersonIdList()));

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新流程配置表
     *
     * @param putProcessConfigVo 更新流程配置表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新流程配置表")
    public RestResult<String> update(@RequestBody @Valid ProcessConfigPutVo putProcessConfigVo) {

        // 1、更新处理
        ProcessConfigModifyDto modifyDto = ProcessConfigMapper.INSTANCE.putVo2Dto(putProcessConfigVo);
//        modifyDto.setDefaultResponsibilityPersonId(String.join(",", putProcessConfigVo.getResponsibilityPersonIdList()));
        if (CollUtil.isNotEmpty(putProcessConfigVo.getReminderMethodList())){
            modifyDto.setReminderMethod(JSON.toJSONString(putProcessConfigVo.getReminderMethodList()));
        }
        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }



    @PostMapping("/disable")
    @Operation(summary = "删除流程配置表")
    public RestResult<String> disable(@RequestBody ObjectNode objectNode) {

        boolean has = objectNode.has("id");
        if (!has){
            throw new ServiceException("主键为传");
        }
        String id = objectNode.get("id").asText();
        ProcessConfigModifyDto modifyDto = ProcessConfigModifyDto.builder()
                .id(id)
                .disableStatus(Boolean.TRUE)
                .updateTime(LocalDateTime.now())
                .updateName(LoginHelper.getUsername())
                .updater(LoginHelper.getUserId())
                .build();

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }



    /**
     * 分页查询流程配置表列表
     *
     * @param queryProcessConfigVo 查询流程配置表vo
     * @return 流程配置表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询流程配置表列表")
    public RestResult<List<ProcessConfigGetVo>> queryPage(@RequestBody @Valid ProcessConfigQueryVo queryProcessConfigVo) {

        //1、信息转换处理
        ProcessConfigQueryDto queryProcessConfigDto = ProcessConfigMapper.INSTANCE.queryVo2Dto(queryProcessConfigVo);
        queryProcessConfigDto.setDisableStatus(Boolean.FALSE);
        return service.queryProcessConfigPage(queryProcessConfigDto);

    }


    /**
     * 查询流程配置表列表（不分页）
     *
     * @param queryProcessConfigVo 查询流程配置表vo
     * @return 流程配置表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询流程配置表列表")
    public RestResult<List<ProcessConfigGetVo>> queryList(@RequestBody @Valid ProcessConfigQueryVo queryProcessConfigVo) {

        //1、信息转换处理
        ProcessConfigQueryDto queryProcessConfigDto = ProcessConfigMapper.INSTANCE.queryVo2Dto(queryProcessConfigVo);

        //2、查询处理
        List<ProcessConfig> viewDtoList = biz.queryList(queryProcessConfigDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ProcessConfigGetVo> getVoList = ProcessConfigMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询流程配置表详情
     *
     * @param id 流程配置表ID
     * @return 流程配置表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据流程配置表ID查询流程配置表详情")
    public RestResult<ProcessConfigGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        ProcessConfig viewProcessConfigDto = biz.queryById(id);
        if (viewProcessConfigDto == null) {
            return RestResult.success(null);
        }

        ProcessConfigGetVo getProcessConfigVo = ProcessConfigMapper.INSTANCE.entity2Vo(viewProcessConfigDto);

        //提醒方式穿换一下给前端
        if (StrUtil.isNotBlank(getProcessConfigVo.getReminderMethod())){
            getProcessConfigVo.setReminderMethodList(JSON.parseArray(getProcessConfigVo.getReminderMethod(), String.class));
            String reminderMethod = getProcessConfigVo.getReminderMethodList().stream().map(m -> Channel.getNameByCode(Integer.valueOf(m))).collect(Collectors.joining(","));
            getProcessConfigVo.setReminderMethod(reminderMethod);
        }
        getProcessConfigVo.setResponsibilityPersonIdList(Arrays.asList(viewProcessConfigDto.getDefaultResponsibilityPersonId().split(",")));
        return RestResult.success(getProcessConfigVo);
    }


    @PostMapping("/queryNotCurrentList")
    @Operation(summary = "查询打样非当前流程配置数据")
    public RestResult<List<ProcessConfigGetVo>> queryNotCurrentList(@RequestBody @Valid ProcessConfigQueryVo queryProcessConfigVo) {

        //1、信息转换处理
        ProcessConfigQueryDto queryProcessConfigDto = ProcessConfigMapper.INSTANCE.queryVo2Dto(queryProcessConfigVo);

        if (StrUtil.isNotBlank(queryProcessConfigDto.getId())){
            queryProcessConfigDto.setDataProcessConfigId(queryProcessConfigDto.getId());
            queryProcessConfigDto.setId(null);
        }
        //2、查询处理
        List<ProcessConfig> viewDtoList = service.queryNotCurrentList(queryProcessConfigDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ProcessConfigGetVo> getVoList = ProcessConfigMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }

}
