package com.cnatii.mom.report.biz;

import com.cnatii.mom.report.entity.AssessedEfficiency;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.report.dto.add.AssessedEfficiencyAddDto;
import com.cnatii.mom.common.report.dto.modify.AssessedEfficiencyModifyDto;
import com.cnatii.mom.common.report.dto.query.AssessedEfficiencyQueryDto;
import com.cnatii.mom.common.report.dto.view.AssessedEfficiencyViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 核定效率维护表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-08-22
 */
public interface AssessedEfficiencyBiz extends IService<AssessedEfficiency> {

        /**
         * 新增吊挂返修处理统计表信息
         *
         * @param addAssessedEfficiencyDto 新增吊挂返修处理统计表信息
         * @return 新增吊挂返修处理统计表信息
         */
        Boolean add(AssessedEfficiencyAddDto addAssessedEfficiencyDto);


        /**
         * 批量新增吊挂返修处理统计表信息
         *
         * @param addAssessedEfficiencyDtoList 批量新增吊挂返修处理统计表信息
         * @return 批量新增吊挂返修处理统计表信息
         */
        Boolean batchAdd(List<AssessedEfficiencyAddDto> addAssessedEfficiencyDtoList);


        /**
         * 更新吊挂返修处理统计表信息
         *
         * @param modifyAssessedEfficiencyDto 更新吊挂返修处理统计表信息
         * @return 更新吊挂返修处理统计表信息
         */
        Boolean update(AssessedEfficiencyModifyDto modifyAssessedEfficiencyDto);


        /**
         * 删除吊挂返修处理统计表信息
         *
         * @param id 吊挂返修处理统计表Id
         * @return 删除吊挂返修处理统计表信息
         */
        Boolean delete(String id);


        /**
         * 根据吊挂返修处理统计表ID查询吊挂返修处理统计表信息
         *
         * @param id 吊挂返修处理统计表ID
         * @return 根据吊挂返修处理统计表ID查询吊挂返修处理统计表信息
         */
    AssessedEfficiency queryById(String id);


        /**
         * 根据条件查询吊挂返修处理统计表 信息
         *
         * @param queryAssessedEfficiencyDto 查询吊挂返修处理统计表dto
         * @return 吊挂返修处理统计表 信息
         */
    AssessedEfficiency queryByModel(AssessedEfficiencyQueryDto queryAssessedEfficiencyDto);


        /**
         * 查询吊挂返修处理统计表列表（不分页）
         *
         * @param queryAssessedEfficiencyDto 查询吊挂返修处理统计表dto
         * @return 吊挂返修处理统计表列表
         */
        List<AssessedEfficiency> queryList(AssessedEfficiencyQueryDto queryAssessedEfficiencyDto);


        /**
         * 分页查询吊挂返修处理统计表列表
         *
         * @param queryAssessedEfficiencyDto 查询吊挂返修处理统计表dto
         * @return 吊挂返修处理统计表列表
         */
        PageInfo<AssessedEfficiencyViewDto> queryAssessedEfficiencyPage(AssessedEfficiencyQueryDto queryAssessedEfficiencyDto);

        }
