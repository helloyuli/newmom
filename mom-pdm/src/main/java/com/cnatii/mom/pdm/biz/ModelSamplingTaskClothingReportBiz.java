package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.ModelSamplingTaskClothingReport;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskClothingReportAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskClothingReportModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskClothingReportQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskClothingReportViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 打样管理样衣质检报工表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
public interface ModelSamplingTaskClothingReportBiz extends IService<ModelSamplingTaskClothingReport> {

    /**
     * 新增打样管理样衣质检报工表信息
     *
     * @param addModelSamplingTaskClothingReportDto 新增打样管理样衣质检报工表信息
     * @return 新增打样管理样衣质检报工表信息
     */
    Boolean add(ModelSamplingTaskClothingReportAddDto addModelSamplingTaskClothingReportDto);


    /**
     * 批量新增打样管理样衣质检报工表信息
     *
     * @param addModelSamplingTaskClothingReportDtoList 批量新增打样管理样衣质检报工表信息
     * @return 批量新增打样管理样衣质检报工表信息
     */
    Boolean batchAdd(List<ModelSamplingTaskClothingReportAddDto> addModelSamplingTaskClothingReportDtoList);


    /**
     * 更新打样管理样衣质检报工表信息
     *
     * @param modifyModelSamplingTaskClothingReportDto 更新打样管理样衣质检报工表信息
     * @return 更新打样管理样衣质检报工表信息
     */
    Boolean update(ModelSamplingTaskClothingReportModifyDto modifyModelSamplingTaskClothingReportDto);


    /**
     * 删除打样管理样衣质检报工表信息
     *
     * @param id 打样管理样衣质检报工表Id
     * @return 删除打样管理样衣质检报工表信息
     */
    Boolean delete(String id);


    /**
     * 根据打样管理样衣质检报工表ID查询打样管理样衣质检报工表信息
     *
     * @param id 打样管理样衣质检报工表ID
     * @return 根据打样管理样衣质检报工表ID查询打样管理样衣质检报工表信息
     */
    ModelSamplingTaskClothingReport queryById(String id);


    /**
     * 根据条件查询打样管理样衣质检报工表 信息
     *
     * @param queryModelSamplingTaskClothingReportDto 查询打样管理样衣质检报工表dto
     * @return 打样管理样衣质检报工表 信息
     */
    ModelSamplingTaskClothingReport queryByModel(ModelSamplingTaskClothingReportQueryDto queryModelSamplingTaskClothingReportDto);


    /**
     * 查询打样管理样衣质检报工表列表（不分页）
     *
     * @param queryModelSamplingTaskClothingReportDto 查询打样管理样衣质检报工表dto
     * @return 打样管理样衣质检报工表列表
     */
    List<ModelSamplingTaskClothingReport> queryList(ModelSamplingTaskClothingReportQueryDto queryModelSamplingTaskClothingReportDto);


    /**
     * 分页查询打样管理样衣质检报工表列表
     *
     * @param queryModelSamplingTaskClothingReportDto 查询打样管理样衣质检报工表dto
     * @return 打样管理样衣质检报工表列表
     */
    PageInfo<ModelSamplingTaskClothingReportViewDto> queryModelSamplingTaskClothingReportPage(ModelSamplingTaskClothingReportQueryDto queryModelSamplingTaskClothingReportDto);

}
