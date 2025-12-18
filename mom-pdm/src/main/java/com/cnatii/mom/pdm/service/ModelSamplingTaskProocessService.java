package com.cnatii.mom.pdm.service;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskProocessModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskProocessQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQueryDto;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskProocessPutVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskProocessGetVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskProocessQueryVo;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

/**
 * <p>
 * 款式打样任务流程配置表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface ModelSamplingTaskProocessService {

    /**
     * 提交完成
     * @param putVo
     * @return
     */
    Boolean complete(ModelSamplingTaskProocessPutVo putVo);

    /**
     * app提交完成任务节点状态
     * @param putVo
     * @return
     */
    Boolean appComplete(ModelSamplingTaskProocessPutVo putVo);

    /**
     * app确认完成查询提交的节点计划时间
     * @param queryVo
     * @return
     */
    ModelSamplingTaskProocessGetVo queryComplete(ModelSamplingTaskProocessQueryVo queryVo);

    /**
     * 根据任务查询流程配置节点
     * @param queryModelSamplingTaskProocessVo
     * @return
     */
    Object queryTaskProocessNode(ModelSamplingTaskProocessQueryVo queryModelSamplingTaskProocessVo);

    /**
     * (同安)根据任务查询流程配置节点
     * @param queryModelSamplingTaskProocessVo
     * @return
     */
    Object taQueryTaskProocessNode(ModelSamplingTaskProocessQueryVo queryModelSamplingTaskProocessVo);


    /**
     * 批量保存款式流程配置
     * @param modifyDtoList
     * @return
     */
    Boolean batchUpdate(List<ModelSamplingTaskProocessModifyDto> modifyDtoList);

    /**
     * 查询列表
     *
     * @param queryModelSamplingTaskProocessDto
     * @return
     */
    List<ModelSamplingTaskProocessGetVo> queryList(ModelSamplingTaskProocessQueryDto queryModelSamplingTaskProocessDto);

    /**
     * 批量更新人员id
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/23 21:14:45
     */
    Boolean batchUpdatePersonId(ModelSamplingTaskProocessModifyDto modifyDto);

    /**
     * 批量更新款式打样任务流程配置表
     *
     * @param putVo 把vo
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/04 09:53:48
     */
    Boolean batchComplete(ModelSamplingTaskProocessPutVo putVo);

    /**
     * pc-pc-打版任务(版师)
     *
     * @param queriedVo2Dto 分页查询条件
     * @return {@link RestResult < List < JSONObject>>}
     */
    RestResult<List<JSONObject>> patternMakerPage(ModelSamplingTaskQueryDto queriedVo2Dto);

    /**
     * pc-任务代办(其他任务)
     *
     * @param queriedVo2Dto 分页查询条件
     * @return {@link RestResult < List < JSONObject>>}
     */
    RestResult<List<JSONObject>> waitTaskPage(ModelSamplingTaskQueryDto queriedVo2Dto);

    /**
     * pc-配套管理
     *
     * @param queriedVo2Dto 分页查询条件
     * @return {@link RestResult < List < JSONObject>>}
     */
    RestResult<List<JSONObject>> matingPage(ModelSamplingTaskQueryDto queriedVo2Dto);

    /**
     * pc-裁剪任务
     *
     * @param queriedVo2Dto 分页查询条件
     * @return {@link RestResult < List < JSONObject>>}
     */
    RestResult<List<JSONObject>> cropTaskPage(ModelSamplingTaskQueryDto queriedVo2Dto);

    /**
     * pc-生产齐套
     *
     * @param queriedVo2Dto 分页查询条件
     * @return {@link RestResult < List < JSONObject>>}
     */
    RestResult<List<JSONObject>> kittingPage(ModelSamplingTaskQueryDto queriedVo2Dto);

    /**
     * pc-缝制任务
     *
     * @param queriedVo2Dto 分页查询条件
     * @return {@link RestResult < List < JSONObject>>}
     */
    RestResult<List<JSONObject>> sewingPage(ModelSamplingTaskQueryDto queriedVo2Dto);

    /**
     * 更新裁剪状态(开始)
     *
     * @param modifyDto 修改数据
     */
    Boolean updateStartCropStatus(ModelSamplingTaskProocessModifyDto modifyDto);

    /**
     * 更新裁剪状态(结束)
     *
     * @param modifyDto 修改数据
     */
    Boolean updateEndCropStatus(ModelSamplingTaskProocessModifyDto modifyDto);

    /**
     * 修改裁剪流程状态  部分完成
     *
     * @param modifyDto 添加数据
     */
    Boolean completeCropStatus(ModelSamplingTaskProocessModifyDto modifyDto);

    /**
     * 批量修改裁剪流程状态  点击完成
     *
     * @param modifyDto 添加数据
     */
    Boolean partCompleteCropStatus(ModelSamplingTaskProocessModifyDto modifyDto);

    /**
     * 确认齐套完成
     *
     * @param modifyDto 添加数据
     */
    Boolean kittingCompleteConfirm(ModelSamplingTaskProocessModifyDto modifyDto);

    /**
     * 批量确认齐套完成
     *
     * @param modifyDto 添加数据
     */
    Boolean kittingCompleteBatchConfirm(ModelSamplingTaskProocessModifyDto modifyDto);

    /**
     * 缝制任务开始生产、生产完成状态变更
     *
     * @param modifyDto 添加数据
     */
    Boolean sewingConfirm(ModelSamplingTaskProocessModifyDto modifyDto);

    /**
     * 修改版师人员数据
     *
     * @param modifyDto 添加数据
     */
    RestResult<String> updatePatternMakerPersonId(ModelSamplingTaskProocessModifyDto modifyDto);

    /**
     * 修改开发订单跟单人
     *
     * @param modifyDto 添加数据
     */
    RestResult<String> updateDevelopOrderPersonId(ModelSamplingTaskProocessModifyDto modifyDto);


    /**
     * app 缝制任务开始生产
     *
     * @param modifyDto 添加数据
     */
    Boolean sewingStartProduce(ModelSamplingTaskProocessModifyDto modifyDto);

    /**
     * 更新配套物料库存进度(同安)
     * @param modifyDto
     * @return
     */
    Boolean updateMatingProgress(ModelSamplingTaskProocessModifyDto modifyDto);

    /**
     * (同安)批量提交完成
     *
     * @param putVo
     * @return
     */
    Boolean taBatchComplete(ModelSamplingTaskProocessPutVo putVo);

    /**
     * (同安)提交完成
     *
     * @param putVo
     * @return
     */
    Boolean taComplete(ModelSamplingTaskProocessPutVo putVo);

    /**
     * 批量更新人员id
     *
     * @param modifyDto 添加数据
     */
    Boolean batchUpdateMakerPerson(ModelSamplingTaskProocessModifyDto modifyDto);

    /**
     * 编辑流程备注
     *
     * @param modifyDto 添加数据
     */
    Boolean updateMemo(ModelSamplingTaskProocessModifyDto modifyDto);

    /**
     * 更新流程签收
     * @param taskIdList
     */
    void updateSignFor(List<String> taskIdList);

    /**
     * pc-导出打版任务(版师)
     *
     * @param queriedVo2Dto 查询条件
     */
    void exportPatternMakerPage(ModelSamplingTaskQueryDto queriedVo2Dto, HttpServletResponse response);

    /**
     *  pc-齐套撤回
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     */
    Boolean kittingCompleteWithdraw(ModelSamplingTaskProocessModifyDto modifyDto);

    /**
     *  批量修改裁剪流程状态(开始裁剪)
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     */
    Boolean batchUpdateStartCropStatus(ModelSamplingTaskProocessModifyDto modifyDto);

    /**
     * pc-撤销任务计进入上一个节点
     * @param putVo
     * @return
     */
    boolean rollbackFrontProcess(ModelSamplingTaskProocessPutVo putVo);

    /**
     *  添加问题描述
     *
     * @param putVo 修改数据
     * @return {@link Boolean }
     */
    Boolean addProcessProblemDescribe(ModelSamplingTaskProocessPutVo putVo);

    /**
     * 同安-撤销任务计进入上一个节点
     * @param putVo
     * @return
     */
    boolean taRollbackFrontProcess(ModelSamplingTaskProocessPutVo putVo);


    /**
     * pc-导出待处理任务
     *
     * @param queriedVo2Dto 添加数据
     */
    void waitTaskExport(ModelSamplingTaskQueryDto queriedVo2Dto, HttpServletResponse response);
}
