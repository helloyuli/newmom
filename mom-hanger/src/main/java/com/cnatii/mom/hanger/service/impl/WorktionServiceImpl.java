package com.cnatii.mom.hanger.service.impl;

import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.data.dto.query.DataDeviceTypeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDeviceTypeViewDto;
import com.cnatii.mom.common.hanger.dto.add.HangerWorktionAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerWorktionModifyDto;
import com.cnatii.mom.hanger.api.MesApi;
import com.cnatii.mom.hanger.biz.WorktionBiz;
import com.cnatii.mom.hanger.service.WorktionService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * <p>
 * 吊挂工位管理 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-11-21
 */
@Service
public class WorktionServiceImpl implements WorktionService {
    private final WorktionBiz biz;

    @Resource
    private MesApi mesApi;

    @Autowired
    public WorktionServiceImpl(WorktionBiz biz) {
        this.biz = biz;
    }

    /**
     * 更新工位信息
     *
     * @param modifyDto HangerWorktionModifyDto对象
     * @return
     */
    @Override
    public Boolean update(HangerWorktionModifyDto modifyDto) {
        // 1.根据部门ID查询部门信息并赋值对应的工位信息
        if (StrUtil.isNotBlank(modifyDto.getDeptId())) {
            AccountDeptViewDto accountDeptViewDto = mesApi.queryDeptById(modifyDto.getDeptId());

            // 赋值对应的部门信息
            if (Optional.ofNullable(accountDeptViewDto).isPresent()) {
                modifyDto.setDeptName(accountDeptViewDto.getName());
                modifyDto.setDeptCode(accountDeptViewDto.getDeptCode());
            }
        }

        // 2.根据设备类型ID查询对应的设备信息
        if (StrUtil.isNotBlank(modifyDto.getDeviceTypeId())) {
            DataDeviceTypeViewDto deviceTypeViewDto = mesApi.queryDeviceTypeById(modifyDto.getDeviceTypeId());

            // 赋值对应的设备类型信息
            if (Optional.ofNullable(deviceTypeViewDto).isPresent()) {
                modifyDto.setDeviceTypeCode(deviceTypeViewDto.getTypeCode());
                modifyDto.setDeviceTypeName(deviceTypeViewDto.getTypeName());
            }
        }

        return biz.update(modifyDto);
    }

    /**
     * 新增吊挂工位信息
     *
     * @param addDto
     * @return
     */
    @Override
    public Boolean add(HangerWorktionAddDto addDto) {
        // 1.根据部门ID查询部门信息并赋值对应的工位信息
        if (StrUtil.isNotBlank(addDto.getDeptId())) {
            AccountDeptViewDto accountDeptViewDto = mesApi.queryDeptById(addDto.getDeptId());

            // 赋值对应的部分信息
            if (Optional.ofNullable(accountDeptViewDto).isPresent()) {
                addDto.setDeptName(accountDeptViewDto.getName());
                addDto.setDeptCode(accountDeptViewDto.getDeptCode());
            }
        }

        // 2.根据设备类型ID查询对应的设备信息
        if (StrUtil.isNotBlank(addDto.getDeviceTypeId())) {
            DataDeviceTypeViewDto deviceTypeViewDto = mesApi.queryDeviceTypeById(addDto.getDeviceTypeId());

            // 赋值对应的设备类型信息
            if (Optional.ofNullable(deviceTypeViewDto).isPresent()) {
                addDto.setDeviceTypeCode(deviceTypeViewDto.getTypeCode());
                addDto.setDeviceTypeName(deviceTypeViewDto.getTypeName());
            }
        }

        return biz.add(addDto);
    }
}
