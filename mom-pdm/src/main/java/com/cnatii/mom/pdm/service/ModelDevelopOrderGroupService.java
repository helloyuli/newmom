package com.cnatii.mom.pdm.service;

import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.pdm.dto.add.ModelDevelopOrderGroupAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelDevelopOrderGroupModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelDevelopOrderGroupQueryDto;
import com.cnatii.mom.pdm.entity.ModelDetailSize;
import com.cnatii.mom.pdm.entity.ModelSamplingTask;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskQualityMeasureGetVo;
import com.cnatii.mom.pdm.vo.query.ModelDevelopOrderGroupDeliveryVo;
import com.cnatii.mom.pdm.vo.query.ModelDevelopOrderGroupQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

/**
 * <p>
 * 开发订单货号表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-05
 */
public interface ModelDevelopOrderGroupService {

    /**
     * 订单细码列表分页(按照尺码汇总查询)
     */
    PageInfo<JSONObject> measurePage(ModelDevelopOrderGroupQueryDto queryModelDevelopOrderGroupDto);

    /**
     * 导出开发订单货号表
     *
     * @param queryDto 查询dto
     * @param response 回答
     */
    void exportDevelopOrderGroup(ModelDevelopOrderGroupQueryDto queryDto, HttpServletResponse response);

    /**
     * 批量查询样衣码规格打印数据
     *
     * @param queryVo
     * @return
     */
    List<ModelSamplingTaskQualityMeasureGetVo> querySizeGroupListBatch(ModelDevelopOrderGroupQueryVo queryVo);


    /**
     * 批量确认开发订单货号表
     */
    Boolean batchConfirm(ModelDevelopOrderGroupModifyDto modifyDto);

    /**
     * 1、修改打样任务状态
     * 2、修改开发订单状态
     * 3、修改二维码表(生成样衣码数据)
     *
     * @param updateTaskList 开发订单修改
     */
    void handleSaveOrUpdateSample(List<ModelSamplingTask> updateTaskList);

    /**
     * 批量生成样衣码数据
     *
     * @param updateTaskList 样衣码数据
     * @param detailSizeList 样衣码数据
     * @param articleNoList  样衣码数据
     */
    void handleDetailBarcode(List<ModelSamplingTask> updateTaskList, List<ModelDetailSize> detailSizeList, List<String> articleNoList);

    /**
     * 1、修改打样任务状态
     * 2、修改开发订单状态
     * 3、修改二维码表(生成样衣码数据)
     * (为同步复版任务提供的独立方法，带有特殊的印绣花逻辑)
     *
     * @param updateTaskList 开发订单修改
     */
    void handleSyncRepeatTaskConfirmation(List<ModelSamplingTask> updateTaskList, List<String> filterArticleNos);

    /**
     * 按照尺码分类-编辑细码数据
     */
    Boolean updateDetailSize(String param);

    /**
     * 新增
     *
     * @param addDto
     * @return
     */
    Boolean addModelDevelopOrderGroup(ModelDevelopOrderGroupAddDto addDto);

    /**
     * 订单细码-送出
     *
     * @param queryVo
     * @return
     */
    void measureDelivery(ModelDevelopOrderGroupDeliveryVo queryVo);

    /**
     * 批量确认开发订单货号表
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     */
    Boolean ctBatchConfirm(ModelDevelopOrderGroupModifyDto modifyDto);
}
