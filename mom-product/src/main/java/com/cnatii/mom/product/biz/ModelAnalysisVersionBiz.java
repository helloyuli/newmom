package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.ModelAnalysisVersion;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisVersionAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisVersionModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisVersionQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisVersionViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式分析版本表 服务类
 * </p>
 *
 * @author zyj
 * @since 2025-08-20
 */
public interface ModelAnalysisVersionBiz extends IService<ModelAnalysisVersion> {

    /**
     * 新增款式分析版本表信息
     *
     * @param addModelAnalysisVersionDto 新增款式分析版本表信息
     * @return 新增款式分析版本表信息
     */
    Boolean add(ModelAnalysisVersionAddDto addModelAnalysisVersionDto);


    /**
     * 批量新增款式分析版本表信息
     *
     * @param addModelAnalysisVersionDtoList 批量新增款式分析版本表信息
     * @return 批量新增款式分析版本表信息
     */
    Boolean batchAdd(List<ModelAnalysisVersionAddDto> addModelAnalysisVersionDtoList);


    /**
     * 更新款式分析版本表信息
     *
     * @param modifyModelAnalysisVersionDto 更新款式分析版本表信息
     * @return 更新款式分析版本表信息
     */
    Boolean update(ModelAnalysisVersionModifyDto modifyModelAnalysisVersionDto);


    /**
     * 删除款式分析版本表信息
     *
     * @param id 款式分析版本表Id
     * @return 删除款式分析版本表信息
     */
    Boolean delete(String id);


    /**
     * 根据款式分析版本表ID查询款式分析版本表信息
     *
     * @param id 款式分析版本表ID
     * @return 根据款式分析版本表ID查询款式分析版本表信息
     */
    ModelAnalysisVersion queryById(String id);


    /**
     * 根据条件查询款式分析版本表 信息
     *
     * @param queryModelAnalysisVersionDto 查询款式分析版本表dto
     * @return 款式分析版本表 信息
     */
    ModelAnalysisVersion queryByModel(ModelAnalysisVersionQueryDto queryModelAnalysisVersionDto);


    /**
     * 查询款式分析版本表列表（不分页）
     *
     * @param queryModelAnalysisVersionDto 查询款式分析版本表dto
     * @return 款式分析版本表列表
     */
    List<ModelAnalysisVersion> queryList(ModelAnalysisVersionQueryDto queryModelAnalysisVersionDto);


    /**
     * 分页查询款式分析版本表列表
     *
     * @param queryModelAnalysisVersionDto 查询款式分析版本表dto
     * @return 款式分析版本表列表
     */
    PageInfo<ModelAnalysisVersionViewDto> queryModelAnalysisVersionPage(ModelAnalysisVersionQueryDto queryModelAnalysisVersionDto);

}
