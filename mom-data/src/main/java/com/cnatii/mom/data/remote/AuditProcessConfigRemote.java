package com.cnatii.mom.data.remote;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.dto.query.AuditProcessAppointQueryDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessConfigConfirmQueryDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessConfigQueryDto;
import com.cnatii.mom.common.data.dto.query.DataDeviceQueryDto;
import com.cnatii.mom.common.data.dto.view.AuditProcessConfigViewDto;
import com.cnatii.mom.common.data.dto.view.DataDeviceViewDto;
import com.cnatii.mom.data.biz.AuditProcessAppointBiz;
import com.cnatii.mom.data.biz.AuditProcessConfigBiz;
import com.cnatii.mom.data.biz.DeviceBiz;
import com.cnatii.mom.data.entity.AuditProcessAppoint;
import com.cnatii.mom.data.entity.AuditProcessConfig;
import com.cnatii.mom.data.entity.Device;
import com.cnatii.mom.data.mapper.AuditProcessConfigMapper;
import com.cnatii.mom.data.mapper.DeviceMapper;
import com.cnatii.mom.data.service.DeviceService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

/**
 * <p>
 * 设备表 前端控制器
 * </p>
 *
 * @author csy
 * @since 2023-09-07
 */
@RestController
@RequestMapping("/remote/data_audit_process_config")
public class AuditProcessConfigRemote {

    private final AuditProcessConfigBiz biz;

    @Resource
    private AuditProcessAppointBiz appointBiz;

    @Autowired
    public AuditProcessConfigRemote(AuditProcessConfigBiz biz) {
        this.biz = biz;
    }

    @PostMapping("/queryAuditProcessConfigList")
    public List<AuditProcessConfigViewDto> queryAuditProcessConfigList(@RequestBody AuditProcessConfigQueryDto queryAuditProcessConfigDto){

        List<AuditProcessConfig> auditProcessConfigs = biz.queryList(queryAuditProcessConfigDto);

        if (CollUtil.isEmpty(auditProcessConfigs)){
            return null;
        }
        return AuditProcessConfigMapper.INSTANCE.entityList2ViewDtoList(auditProcessConfigs);
    }


    /**
     * 获取第一个审批人列表
     *
     * @param queryDto 查询dto
     * @return {@link String }
     */
    @PostMapping("/queryGetFirstStep")
    public AuditProcessConfigViewDto queryGetFirstStep(@RequestBody AuditProcessConfigQueryDto queryDto){
        // 查询对应的配置表
        AuditProcessConfigQueryDto configQueryDto = AuditProcessConfigQueryDto
                .builder()
                .processType(queryDto.getProcessType()).auditFlag(true).build();
        configQueryDto.setSortColumn("+sort");
        List<AuditProcessConfig> auditProcessConfigs = biz.queryList(configQueryDto);
        if (CollUtil.isEmpty(auditProcessConfigs)) {
            return null;
        }

        AuditProcessConfig processConfig = auditProcessConfigs.get(0);

        // 判断是否是指定人员状态，如果是，则返回指定人员，否则返回配置指定表
        if (!processConfig.getAppointStatus()) {
            // 查询对应的指定配置表
            AuditProcessAppointQueryDto appointQueryDto = AuditProcessAppointQueryDto
                    .builder()
                    .processType(queryDto.getProcessType())
                    .correlationId(queryDto.getCorrelationId())
                    .auditProcessConfigId(processConfig.getId())
                    .build();
            AuditProcessAppoint auditProcessAppoint = appointBiz.queryByModel(appointQueryDto);
            if (Optional.ofNullable(auditProcessAppoint).isEmpty()) {
                return null;
            }
            AuditProcessConfigViewDto auditProcessConfigViewDto = new AuditProcessConfigViewDto();
            auditProcessConfigViewDto.setId(processConfig.getId());
            auditProcessConfigViewDto.setAppointUserId(auditProcessAppoint.getAuditUserId());
            auditProcessConfigViewDto.setAppointUserName(auditProcessAppoint.getAuditUserName());
            return auditProcessConfigViewDto;

        }
        return AuditProcessConfigMapper.INSTANCE.entity2ViewDto(processConfig);

    }
}
