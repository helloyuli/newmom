package com.cnatii.mom.report.biz;

import com.cnatii.mom.report.entity.EmployeeAwardPenalty;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.report.dto.add.EmployeeAwardPenaltyAddDto;
import com.cnatii.mom.common.report.dto.modify.EmployeeAwardPenaltyModifyDto;
import com.cnatii.mom.common.report.dto.query.EmployeeAwardPenaltyQueryDto;
import com.cnatii.mom.common.report.dto.view.EmployeeAwardPenaltyViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 员工奖罚表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
public interface EmployeeAwardPenaltyBiz extends IService<EmployeeAwardPenalty> {

        /**
         * 新增员工奖罚表信息
         *
         * @param addEmployeeAwardPenaltyDto 新增员工奖罚表信息
         * @return 新增员工奖罚表信息
         */
        Boolean add(EmployeeAwardPenaltyAddDto addEmployeeAwardPenaltyDto);


        /**
         * 批量新增员工奖罚表信息
         *
         * @param addEmployeeAwardPenaltyDtoList 批量新增员工奖罚表信息
         * @return 批量新增员工奖罚表信息
         */
        Boolean batchAdd(List<EmployeeAwardPenaltyAddDto> addEmployeeAwardPenaltyDtoList);


        /**
         * 更新员工奖罚表信息
         *
         * @param modifyEmployeeAwardPenaltyDto 更新员工奖罚表信息
         * @return 更新员工奖罚表信息
         */
        Boolean update(EmployeeAwardPenaltyModifyDto modifyEmployeeAwardPenaltyDto);


        /**
         * 删除员工奖罚表信息
         *
         * @param id 员工奖罚表Id
         * @return 删除员工奖罚表信息
         */
        Boolean delete(String id);


        /**
         * 根据员工奖罚表ID查询员工奖罚表信息
         *
         * @param id 员工奖罚表ID
         * @return 根据员工奖罚表ID查询员工奖罚表信息
         */
    EmployeeAwardPenalty queryById(String id);


        /**
         * 根据条件查询员工奖罚表 信息
         *
         * @param queryEmployeeAwardPenaltyDto 查询员工奖罚表dto
         * @return 员工奖罚表 信息
         */
    EmployeeAwardPenalty queryByModel(EmployeeAwardPenaltyQueryDto queryEmployeeAwardPenaltyDto);


        /**
         * 查询员工奖罚表列表（不分页）
         *
         * @param queryEmployeeAwardPenaltyDto 查询员工奖罚表dto
         * @return 员工奖罚表列表
         */
        List<EmployeeAwardPenalty> queryList(EmployeeAwardPenaltyQueryDto queryEmployeeAwardPenaltyDto);


        /**
         * 分页查询员工奖罚表列表
         *
         * @param queryEmployeeAwardPenaltyDto 查询员工奖罚表dto
         * @return 员工奖罚表列表
         */
        PageInfo<EmployeeAwardPenaltyViewDto> queryEmployeeAwardPenaltyPage(EmployeeAwardPenaltyQueryDto queryEmployeeAwardPenaltyDto);

        }
