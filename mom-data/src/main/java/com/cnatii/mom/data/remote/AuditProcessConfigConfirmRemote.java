package com.cnatii.mom.data.remote;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.data.dto.add.AuditProcessConfigConfirmAddDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessAppointQueryDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessConfigConfirmQueryDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessConfigQueryDto;
import com.cnatii.mom.common.data.dto.view.AuditProcessConfigConfirmViewDto;
import com.cnatii.mom.common.data.dto.view.AuditProcessConfigViewDto;
import com.cnatii.mom.data.biz.AuditProcessAppointBiz;
import com.cnatii.mom.data.biz.AuditProcessConfigBiz;
import com.cnatii.mom.data.biz.AuditProcessConfigConfirmBiz;
import com.cnatii.mom.data.entity.AuditProcessAppoint;
import com.cnatii.mom.data.entity.AuditProcessConfig;
import com.cnatii.mom.data.entity.AuditProcessConfigConfirm;
import com.cnatii.mom.data.mapper.AuditProcessConfigConfirmMapper;
import com.cnatii.mom.data.mapper.AuditProcessConfigMapper;
import com.cnatii.mom.data.service.AuditProcessConfigConfirmService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 设备表 前端控制器
 * </p>
 *
 * @author csy
 * @since 2023-09-07
 */
@RestController
@RequestMapping("/remote/data_audit_process_config_confirm")
public class AuditProcessConfigConfirmRemote {


    private final AuditProcessConfigConfirmBiz configConfirmBiz;
    private final AuditProcessConfigConfirmService configConfirmService;
    private final AuditProcessConfigBiz configBiz;

    @Resource
    private AuditProcessAppointBiz appointBiz;

    @Autowired
    public AuditProcessConfigConfirmRemote(AuditProcessConfigConfirmBiz configConfirmBiz, AuditProcessConfigConfirmService configConfirmService, AuditProcessConfigBiz configBiz) {
        this.configConfirmBiz = configConfirmBiz;
        this.configConfirmService = configConfirmService;
        this.configBiz = configBiz;
    }

    @PostMapping("/queryList")
    public List<AuditProcessConfigConfirmViewDto> queryList(@RequestBody AuditProcessConfigConfirmQueryDto queryDto){
        List<AuditProcessConfigConfirm> configConfirms = configConfirmBiz.queryList(queryDto);
        if (CollUtil.isEmpty(configConfirms)){
            return null;
        }
        return AuditProcessConfigConfirmMapper.INSTANCE.entityList2ViewDtoList(configConfirms);
    }

    @PostMapping("/saveGetNextStep")
    public String saveGetNextStep(@RequestBody AuditProcessConfigConfirmAddDto addDto){
        return configConfirmService.saveGetNextStep(addDto);
    }


    @PostMapping("/queryAuditProcessList")
    public String queryAuditProcessList(@RequestBody AuditProcessConfigConfirmQueryDto queryDto){

        return configConfirmService.queryAuditProcessList(queryDto);
    }


    /**
     *  获取下一步审核节点
     *
     * @param addDto 新增dto
     * @return {@link AuditProcessConfigConfirmViewDto }
     */
    @PostMapping("/saveGetNexProcessNodes")
    public AuditProcessConfigConfirmViewDto saveGetNexProcessNodes(@RequestBody AuditProcessConfigConfirmAddDto addDto){
        return configConfirmService.saveGetNexProcessNodes(addDto);

    }


    /**
     *  删除流程
     *
     * @param id  id
     */
    @DeleteMapping("/deleteProcess{id}")
    public void deleteProcess(@PathVariable String id){
        // 查询对应的指定列表
        List<AuditProcessConfigConfirm> processConfigConfirms = configConfirmBiz.queryList(AuditProcessConfigConfirmQueryDto
                .builder().correlationId(id).build());
        if (CollUtil.isNotEmpty(processConfigConfirms)) {
            configConfirmBiz.removeBatchByIds(processConfigConfirms);
        }

        List<AuditProcessAppoint> auditProcessAppoints = appointBiz.queryList(AuditProcessAppointQueryDto
                .builder().correlationId(id).build());
        if (CollUtil.isNotEmpty(auditProcessAppoints)) {
            appointBiz.removeBatchByIds(auditProcessAppoints);
        }
    }
}