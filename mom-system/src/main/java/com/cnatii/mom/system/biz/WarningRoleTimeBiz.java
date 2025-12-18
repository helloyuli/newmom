package com.cnatii.mom.system.biz;

import com.cnatii.mom.system.entity.WarningRoleTime;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.system.dto.add.WarningRoleTimeAddDto;
import com.cnatii.mom.common.system.dto.modify.WarningRoleTimeModifyDto;
import com.cnatii.mom.common.system.dto.query.WarningRoleTimeQueryDto;
import com.cnatii.mom.common.system.dto.view.WarningRoleTimeViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 消息预警规则时间表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-08-05
 */
public interface WarningRoleTimeBiz extends IService<WarningRoleTime> {

        /**
         * 新增消息预警规则时间表信息
         *
         * @param addWarningRoleTimeDto 新增消息预警规则时间表信息
         * @return 新增消息预警规则时间表信息
         */
        Boolean add(WarningRoleTimeAddDto addWarningRoleTimeDto);


        /**
         * 批量新增消息预警规则时间表信息
         *
         * @param addWarningRoleTimeDtoList 批量新增消息预警规则时间表信息
         * @return 批量新增消息预警规则时间表信息
         */
        Boolean batchAdd(List<WarningRoleTimeAddDto> addWarningRoleTimeDtoList);


        /**
         * 更新消息预警规则时间表信息
         *
         * @param modifyWarningRoleTimeDto 更新消息预警规则时间表信息
         * @return 更新消息预警规则时间表信息
         */
        Boolean update(WarningRoleTimeModifyDto modifyWarningRoleTimeDto);


        /**
         * 删除消息预警规则时间表信息
         *
         * @param id 消息预警规则时间表Id
         * @return 删除消息预警规则时间表信息
         */
        Boolean delete(String id);


        /**
         * 根据消息预警规则时间表ID查询消息预警规则时间表信息
         *
         * @param id 消息预警规则时间表ID
         * @return 根据消息预警规则时间表ID查询消息预警规则时间表信息
         */
    WarningRoleTime queryById(String id);


        /**
         * 根据条件查询消息预警规则时间表 信息
         *
         * @param queryWarningRoleTimeDto 查询消息预警规则时间表dto
         * @return 消息预警规则时间表 信息
         */
    WarningRoleTime queryByModel(WarningRoleTimeQueryDto queryWarningRoleTimeDto);


        /**
         * 查询消息预警规则时间表列表（不分页）
         *
         * @param queryWarningRoleTimeDto 查询消息预警规则时间表dto
         * @return 消息预警规则时间表列表
         */
        List<WarningRoleTime> queryList(WarningRoleTimeQueryDto queryWarningRoleTimeDto);


        /**
         * 分页查询消息预警规则时间表列表
         *
         * @param queryWarningRoleTimeDto 查询消息预警规则时间表dto
         * @return 消息预警规则时间表列表
         */
        PageInfo<WarningRoleTimeViewDto> queryWarningRoleTimePage(WarningRoleTimeQueryDto queryWarningRoleTimeDto);

        }
