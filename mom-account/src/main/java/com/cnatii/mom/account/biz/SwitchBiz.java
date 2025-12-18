package com.cnatii.mom.account.biz;

import com.cnatii.mom.account.entity.Switch;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.account.dto.add.SwitchAddDto;
import com.cnatii.mom.common.account.dto.modify.SwitchModifyDto;
import com.cnatii.mom.common.account.dto.query.SwitchQueryDto;
import com.cnatii.mom.common.account.dto.view.SwitchViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 功能开关表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-03-12
 */
public interface SwitchBiz extends IService<Switch> {

        /**
         * 新增功能开关表信息
         *
         * @param addSwitchDto 新增功能开关表信息
         * @return 新增功能开关表信息
         */
        Boolean add(SwitchAddDto addSwitchDto);


        /**
         * 批量新增功能开关表信息
         *
         * @param addSwitchDtoList 批量新增功能开关表信息
         * @return 批量新增功能开关表信息
         */
        Boolean batchAdd(List<SwitchAddDto> addSwitchDtoList);


        /**
         * 更新功能开关表信息
         *
         * @param modifySwitchDto 更新功能开关表信息
         * @return 更新功能开关表信息
         */
        Boolean update(SwitchModifyDto modifySwitchDto);


        /**
         * 删除功能开关表信息
         *
         * @param id 功能开关表Id
         * @return 删除功能开关表信息
         */
        Boolean delete(String id);


        /**
         * 根据功能开关表ID查询功能开关表信息
         *
         * @param id 功能开关表ID
         * @return 根据功能开关表ID查询功能开关表信息
         */
    Switch queryById(String id);


        /**
         * 根据条件查询功能开关表 信息
         *
         * @param querySwitchDto 查询功能开关表dto
         * @return 功能开关表 信息
         */
    Switch queryByModel(SwitchQueryDto querySwitchDto);


        /**
         * 查询功能开关表列表（不分页）
         *
         * @param querySwitchDto 查询功能开关表dto
         * @return 功能开关表列表
         */
        List<Switch> queryList(SwitchQueryDto querySwitchDto);


        /**
         * 分页查询功能开关表列表
         *
         * @param querySwitchDto 查询功能开关表dto
         * @return 功能开关表列表
         */
        PageInfo<SwitchViewDto> querySwitchPage(SwitchQueryDto querySwitchDto);

        }
