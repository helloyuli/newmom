package com.cnatii.mom.account.biz;

import com.cnatii.mom.account.entity.RoleLog;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.account.dto.add.RoleLogAddDto;
import com.cnatii.mom.common.account.dto.modify.RoleLogModifyDto;
import com.cnatii.mom.common.account.dto.query.RoleLogQueryDto;
import com.cnatii.mom.common.account.dto.view.RoleLogViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 角色调整记录表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-03-11
 */
public interface RoleLogBiz extends IService<RoleLog> {

        /**
         * 新增角色调整记录表信息
         *
         * @param addRoleLogDto 新增角色调整记录表信息
         * @return 新增角色调整记录表信息
         */
        Boolean add(RoleLogAddDto addRoleLogDto);


        /**
         * 批量新增角色调整记录表信息
         *
         * @param addRoleLogDtoList 批量新增角色调整记录表信息
         * @return 批量新增角色调整记录表信息
         */
        Boolean batchAdd(List<RoleLogAddDto> addRoleLogDtoList);


        /**
         * 更新角色调整记录表信息
         *
         * @param modifyRoleLogDto 更新角色调整记录表信息
         * @return 更新角色调整记录表信息
         */
        Boolean update(RoleLogModifyDto modifyRoleLogDto);


        /**
         * 删除角色调整记录表信息
         *
         * @param id 角色调整记录表Id
         * @return 删除角色调整记录表信息
         */
        Boolean delete(String id);


        /**
         * 根据角色调整记录表ID查询角色调整记录表信息
         *
         * @param id 角色调整记录表ID
         * @return 根据角色调整记录表ID查询角色调整记录表信息
         */
    RoleLog queryById(String id);


        /**
         * 根据条件查询角色调整记录表 信息
         *
         * @param queryRoleLogDto 查询角色调整记录表dto
         * @return 角色调整记录表 信息
         */
    RoleLog queryByModel(RoleLogQueryDto queryRoleLogDto);


        /**
         * 查询角色调整记录表列表（不分页）
         *
         * @param queryRoleLogDto 查询角色调整记录表dto
         * @return 角色调整记录表列表
         */
        List<RoleLog> queryList(RoleLogQueryDto queryRoleLogDto);


        /**
         * 分页查询角色调整记录表列表
         *
         * @param queryRoleLogDto 查询角色调整记录表dto
         * @return 角色调整记录表列表
         */
        PageInfo<RoleLogViewDto> queryRoleLogPage(RoleLogQueryDto queryRoleLogDto);

        }
