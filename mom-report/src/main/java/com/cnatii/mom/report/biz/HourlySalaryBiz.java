package com.cnatii.mom.report.biz;

import com.cnatii.mom.report.entity.HourlySalary;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.report.dto.add.HourlySalaryAddDto;
import com.cnatii.mom.common.report.dto.modify.HourlySalaryModifyDto;
import com.cnatii.mom.common.report.dto.query.HourlySalaryQueryDto;
import com.cnatii.mom.common.report.dto.view.HourlySalaryViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 计时工资表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
public interface HourlySalaryBiz extends IService<HourlySalary> {

        /**
         * 新增计时工资表信息
         *
         * @param addHourlySalaryDto 新增计时工资表信息
         * @return 新增计时工资表信息
         */
        Boolean add(HourlySalaryAddDto addHourlySalaryDto);


        /**
         * 批量新增计时工资表信息
         *
         * @param addHourlySalaryDtoList 批量新增计时工资表信息
         * @return 批量新增计时工资表信息
         */
        Boolean batchAdd(List<HourlySalaryAddDto> addHourlySalaryDtoList);


        /**
         * 更新计时工资表信息
         *
         * @param modifyHourlySalaryDto 更新计时工资表信息
         * @return 更新计时工资表信息
         */
        Boolean update(HourlySalaryModifyDto modifyHourlySalaryDto);


        /**
         * 删除计时工资表信息
         *
         * @param id 计时工资表Id
         * @return 删除计时工资表信息
         */
        Boolean delete(String id);


        /**
         * 根据计时工资表ID查询计时工资表信息
         *
         * @param id 计时工资表ID
         * @return 根据计时工资表ID查询计时工资表信息
         */
    HourlySalary queryById(String id);


        /**
         * 根据条件查询计时工资表 信息
         *
         * @param queryHourlySalaryDto 查询计时工资表dto
         * @return 计时工资表 信息
         */
    HourlySalary queryByModel(HourlySalaryQueryDto queryHourlySalaryDto);


        /**
         * 查询计时工资表列表（不分页）
         *
         * @param queryHourlySalaryDto 查询计时工资表dto
         * @return 计时工资表列表
         */
        List<HourlySalary> queryList(HourlySalaryQueryDto queryHourlySalaryDto);


        /**
         * 分页查询计时工资表列表
         *
         * @param queryHourlySalaryDto 查询计时工资表dto
         * @return 计时工资表列表
         */
        PageInfo<HourlySalaryViewDto> queryHourlySalaryPage(HourlySalaryQueryDto queryHourlySalaryDto);

        }
