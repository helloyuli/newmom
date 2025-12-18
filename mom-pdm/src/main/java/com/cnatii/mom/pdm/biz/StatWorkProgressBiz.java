package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.StatWorkProgress;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.StatWorkProgressAddDto;
import com.cnatii.mom.common.pdm.dto.modify.StatWorkProgressModifyDto;
import com.cnatii.mom.common.pdm.dto.query.StatWorkProgressQueryDto;
import com.cnatii.mom.common.pdm.dto.view.StatWorkProgressViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 工作进度统计中间表 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
public interface StatWorkProgressBiz extends IService<StatWorkProgress> {

        /**
         * 新增工作进度统计中间表信息
         *
         * @param addStatWorkProgressDto 新增工作进度统计中间表信息
         * @return 新增工作进度统计中间表信息
         */
        Boolean add(StatWorkProgressAddDto addStatWorkProgressDto);


        /**
         * 批量新增工作进度统计中间表信息
         *
         * @param addStatWorkProgressDtoList 批量新增工作进度统计中间表信息
         * @return 批量新增工作进度统计中间表信息
         */
        Boolean batchAdd(List<StatWorkProgressAddDto> addStatWorkProgressDtoList);


        /**
         * 更新工作进度统计中间表信息
         *
         * @param modifyStatWorkProgressDto 更新工作进度统计中间表信息
         * @return 更新工作进度统计中间表信息
         */
        Boolean update(StatWorkProgressModifyDto modifyStatWorkProgressDto);


        /**
         * 删除工作进度统计中间表信息
         *
         * @param id 工作进度统计中间表Id
         * @return 删除工作进度统计中间表信息
         */
        Boolean delete(String id);


        /**
         * 根据工作进度统计中间表ID查询工作进度统计中间表信息
         *
         * @param id 工作进度统计中间表ID
         * @return 根据工作进度统计中间表ID查询工作进度统计中间表信息
         */
    StatWorkProgress queryById(String id);


        /**
         * 根据条件查询工作进度统计中间表 信息
         *
         * @param queryStatWorkProgressDto 查询工作进度统计中间表dto
         * @return 工作进度统计中间表 信息
         */
    StatWorkProgress queryByModel(StatWorkProgressQueryDto queryStatWorkProgressDto);


        /**
         * 查询工作进度统计中间表列表（不分页）
         *
         * @param queryStatWorkProgressDto 查询工作进度统计中间表dto
         * @return 工作进度统计中间表列表
         */
        List<StatWorkProgress> queryList(StatWorkProgressQueryDto queryStatWorkProgressDto);


        /**
         * 分页查询工作进度统计中间表列表
         *
         * @param queryStatWorkProgressDto 查询工作进度统计中间表dto
         * @return 工作进度统计中间表列表
         */
        PageInfo<StatWorkProgressViewDto> queryStatWorkProgressPage(StatWorkProgressQueryDto queryStatWorkProgressDto);

        }
