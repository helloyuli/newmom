package com.cnatii.mom.system.biz;

import com.cnatii.mom.system.entity.WarningRole;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.system.dto.add.WarningRoleAddDto;
import com.cnatii.mom.common.system.dto.modify.WarningRoleModifyDto;
import com.cnatii.mom.common.system.dto.query.WarningRoleQueryDto;
import com.cnatii.mom.common.system.dto.view.WarningRoleViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 消息预警规则表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-08-05
 */
public interface WarningRoleBiz extends IService<WarningRole> {

        /**
         * 新增消息预警规则表信息
         *
         * @param addWarningRoleDto 新增消息预警规则表信息
         * @return 新增消息预警规则表信息
         */
        Boolean add(WarningRoleAddDto addWarningRoleDto);


        /**
         * 批量新增消息预警规则表信息
         *
         * @param addWarningRoleDtoList 批量新增消息预警规则表信息
         * @return 批量新增消息预警规则表信息
         */
        Boolean batchAdd(List<WarningRoleAddDto> addWarningRoleDtoList);


        /**
         * 更新消息预警规则表信息
         *
         * @param modifyWarningRoleDto 更新消息预警规则表信息
         * @return 更新消息预警规则表信息
         */
        Boolean update(WarningRoleModifyDto modifyWarningRoleDto);


        /**
         * 删除消息预警规则表信息
         *
         * @param id 消息预警规则表Id
         * @return 删除消息预警规则表信息
         */
        Boolean delete(String id);


        /**
         * 根据消息预警规则表ID查询消息预警规则表信息
         *
         * @param id 消息预警规则表ID
         * @return 根据消息预警规则表ID查询消息预警规则表信息
         */
    WarningRole queryById(String id);


        /**
         * 根据条件查询消息预警规则表 信息
         *
         * @param queryWarningRoleDto 查询消息预警规则表dto
         * @return 消息预警规则表 信息
         */
    WarningRole queryByModel(WarningRoleQueryDto queryWarningRoleDto);


        /**
         * 查询消息预警规则表列表（不分页）
         *
         * @param queryWarningRoleDto 查询消息预警规则表dto
         * @return 消息预警规则表列表
         */
        List<WarningRole> queryList(WarningRoleQueryDto queryWarningRoleDto);


        /**
         * 分页查询消息预警规则表列表
         *
         * @param queryWarningRoleDto 查询消息预警规则表dto
         * @return 消息预警规则表列表
         */
        PageInfo<WarningRoleViewDto> queryWarningRolePage(WarningRoleQueryDto queryWarningRoleDto);

        }
