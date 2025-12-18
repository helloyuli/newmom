package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisProcessAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisProcessModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessSimpleQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisProcessViewDto;
import com.cnatii.mom.product.entity.ModelAnalysisProcess;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式工序法分析工序表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
public interface ModelAnalysisProcessBiz extends IService<ModelAnalysisProcess> {

    /**
     * 新增款式工序法分析工序表信息
     *
     * @param addModelAnalysisProcessDto 新增款式工序法分析工序表信息
     * @return 新增款式工序法分析工序表信息
     */
    Boolean add(ModelAnalysisProcessAddDto addModelAnalysisProcessDto);


    /**
     * 批量新增款式工序法分析工序表信息
     *
     * @param addModelAnalysisProcessDtoList 批量新增款式工序法分析工序表信息
     * @return 批量新增款式工序法分析工序表信息
     */
    Boolean batchAdd(List<ModelAnalysisProcessAddDto> addModelAnalysisProcessDtoList);


    /**
     * 更新款式工序法分析工序表信息
     *
     * @param modifyModelAnalysisProcessDto 更新款式工序法分析工序表信息
     * @return 更新款式工序法分析工序表信息
     */
    Boolean update(ModelAnalysisProcessModifyDto modifyModelAnalysisProcessDto);


    /**
     * 删除款式工序法分析工序表信息
     *
     * @param id 款式工序法分析工序表Id
     * @return 删除款式工序法分析工序表信息
     */
    Boolean delete(String id);


    /**
     * 根据款式工序法分析工序表ID查询款式工序法分析工序表信息
     *
     * @param id 款式工序法分析工序表ID
     * @return 根据款式工序法分析工序表ID查询款式工序法分析工序表信息
     */
    ModelAnalysisProcess queryById(String id);


    /**
     * 根据条件查询款式工序法分析工序表 信息
     *
     * @param queryModelAnalysisProcessDto 查询款式工序法分析工序表dto
     * @return 款式工序法分析工序表 信息
     */
    ModelAnalysisProcess queryByModel(ModelAnalysisProcessQueryDto queryModelAnalysisProcessDto);


    /**
     * 查询款式工序法分析工序表列表（不分页）
     *
     * @param queryModelAnalysisProcessDto 查询款式工序法分析工序表dto
     * @return 款式工序法分析工序表列表
     */
    List<ModelAnalysisProcess> queryList(ModelAnalysisProcessQueryDto queryModelAnalysisProcessDto);


    /**
     * 分页查询款式工序法分析工序表列表
     *
     * @param queryModelAnalysisProcessDto 查询款式工序法分析工序表dto
     * @return 款式工序法分析工序表列表
     */
    PageInfo<ModelAnalysisProcessViewDto> queryModelAnalysisProcessPage(ModelAnalysisProcessQueryDto queryModelAnalysisProcessDto);

    /**
     * 分配工序
     *
     * @param modelId
     * @param processLibIdList
     * @return
     */
    List<ModelAnalysisProcess> dispatchList(String modelId, List<String> processLibIdList);

    /**
     * 查询工序列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelAnalysisProcessViewDto }>
     */
    List<ModelAnalysisProcessViewDto> querySimpleList(ModelAnalysisProcessSimpleQueryDto queryDto);
}
