package com.cnatii.mom.report.biz;

import com.cnatii.mom.report.entity.IndividualTaxDeductions;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.report.dto.add.IndividualTaxDeductionsAddDto;
import com.cnatii.mom.common.report.dto.modify.IndividualTaxDeductionsModifyDto;
import com.cnatii.mom.common.report.dto.query.IndividualTaxDeductionsQueryDto;
import com.cnatii.mom.common.report.dto.view.IndividualTaxDeductionsViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 个税附加专项扣除表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
public interface IndividualTaxDeductionsBiz extends IService<IndividualTaxDeductions> {

        /**
         * 新增个税附加专项扣除表信息
         *
         * @param addIndividualTaxDeductionsDto 新增个税附加专项扣除表信息
         * @return 新增个税附加专项扣除表信息
         */
        Boolean add(IndividualTaxDeductionsAddDto addIndividualTaxDeductionsDto);


        /**
         * 批量新增个税附加专项扣除表信息
         *
         * @param addIndividualTaxDeductionsDtoList 批量新增个税附加专项扣除表信息
         * @return 批量新增个税附加专项扣除表信息
         */
        Boolean batchAdd(List<IndividualTaxDeductionsAddDto> addIndividualTaxDeductionsDtoList);


        /**
         * 更新个税附加专项扣除表信息
         *
         * @param modifyIndividualTaxDeductionsDto 更新个税附加专项扣除表信息
         * @return 更新个税附加专项扣除表信息
         */
        Boolean update(IndividualTaxDeductionsModifyDto modifyIndividualTaxDeductionsDto);


        /**
         * 删除个税附加专项扣除表信息
         *
         * @param id 个税附加专项扣除表Id
         * @return 删除个税附加专项扣除表信息
         */
        Boolean delete(String id);


        /**
         * 根据个税附加专项扣除表ID查询个税附加专项扣除表信息
         *
         * @param id 个税附加专项扣除表ID
         * @return 根据个税附加专项扣除表ID查询个税附加专项扣除表信息
         */
    IndividualTaxDeductions queryById(String id);


        /**
         * 根据条件查询个税附加专项扣除表 信息
         *
         * @param queryIndividualTaxDeductionsDto 查询个税附加专项扣除表dto
         * @return 个税附加专项扣除表 信息
         */
    IndividualTaxDeductions queryByModel(IndividualTaxDeductionsQueryDto queryIndividualTaxDeductionsDto);


        /**
         * 查询个税附加专项扣除表列表（不分页）
         *
         * @param queryIndividualTaxDeductionsDto 查询个税附加专项扣除表dto
         * @return 个税附加专项扣除表列表
         */
        List<IndividualTaxDeductions> queryList(IndividualTaxDeductionsQueryDto queryIndividualTaxDeductionsDto);


        /**
         * 分页查询个税附加专项扣除表列表
         *
         * @param queryIndividualTaxDeductionsDto 查询个税附加专项扣除表dto
         * @return 个税附加专项扣除表列表
         */
        PageInfo<IndividualTaxDeductionsViewDto> queryIndividualTaxDeductionsPage(IndividualTaxDeductionsQueryDto queryIndividualTaxDeductionsDto);

        }
