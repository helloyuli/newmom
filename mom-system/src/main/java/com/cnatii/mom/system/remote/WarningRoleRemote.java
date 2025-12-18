package com.cnatii.mom.system.remote;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.system.dto.modify.WarningRoleModifyDto;
import com.cnatii.mom.common.system.dto.query.WarningRoleQueryDto;
import com.cnatii.mom.common.system.dto.view.WarningRoleViewDto;
import com.cnatii.mom.system.biz.WarningRoleBiz;
import com.cnatii.mom.system.entity.WarningRole;
import com.cnatii.mom.system.service.WarningRoleService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

/**
 * 预警规则
 *
 * @author WangY
 * @date 2024/08/06
 */
@RestController
@RequestMapping("/remote/system_warning_role")
public class WarningRoleRemote {

    @Resource
    private WarningRoleService service;


    @Resource
    private WarningRoleBiz roleBiz;

    /**
     * 按规则代码查询目标数据
     *
     * @param queryDto 查询dto
     * @return {@link WarningRoleViewDto }
     */
    @PostMapping("/queryByRoleCode")
    public WarningRoleViewDto queryByRoleCode(@RequestBody WarningRoleQueryDto queryDto){
        return service.queryByRoleCode(queryDto.getRoleCode());
    }

    /**
     * 更新上次警告时间
     *
     * @param modifyDto 修改数据
     */
    @PostMapping("/updateLastWarningTime")
    public void updateLastWarningTime(@RequestBody WarningRoleModifyDto modifyDto){
        roleBiz.update(new LambdaUpdateWrapper<WarningRole>()
                .set(WarningRole::getLastWarningTime, LocalDateTime.now())
                .eq(WarningRole::getId, modifyDto.getId()));
    }
}
