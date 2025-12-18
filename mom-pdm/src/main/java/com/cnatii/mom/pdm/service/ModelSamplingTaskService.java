package com.cnatii.mom.pdm.service;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskChaseOrderPostVo;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskPutVo;
import com.cnatii.mom.pdm.vo.output.Column;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskGetVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskProocessGetVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskQueryVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskRepeatSyncTaskVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 款式打样任务表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface ModelSamplingTaskService {

    /**
     * 新增样衣任务,根据款id
     * @param modelId
     */
    void saveByModelId(String modelId, Boolean chaseOrder ,String sampleingTaskId);

    /**
     * 同安-新增样衣任务,根据款id
     * @param putVo
     */
    void saveDevelopOrder(ModelSamplingTaskChaseOrderPostVo putVo);

    /**
     * 分页查询款式打样任务表列表
     * @param queryModelSamplingTaskVo
     * @return
     */
    RestResult<List<ModelSamplingTaskGetVo>> queryModelSamplingTaskPage(ModelSamplingTaskQueryVo queryModelSamplingTaskVo);

    /**
     * 同安-查询同安-任务列表
     * @param queryModelSamplingTaskVo
     * @return
     */
    RestResult<List<ModelSamplingTaskGetVo>> taDevelopOrderPage(@Valid ModelSamplingTaskQueryVo queryModelSamplingTaskVo);


    /**
     * 查询分页统计
     * @param queryModelSamplingTaskVo
     * @return
     */
    RestResult<Object> pageAllCount(ModelSamplingTaskQueryVo queryModelSamplingTaskVo);


    /**
     * 我的代办-任务列表
     * @param queryModelSamplingTaskVo
     * @return
     */
    RestResult<List<ModelSamplingTaskGetVo>> mySamplingTaskPage(ModelSamplingTaskQueryVo queryModelSamplingTaskVo);


    /**
     * 查询我的代办统计数量
     * @param queryModelSamplingTaskVo
     * @return
     */
    RestResult<Object> mySamplingTaskPageCount(ModelSamplingTaskQueryVo queryModelSamplingTaskVo);


    /**
     * 点击完成-更新款式打样任务
     * @param putVo
     * @return
     */
    Boolean complete(ModelSamplingTaskPutVo putVo);

    /**
     * 打样任务新增追单
     *
     * @param putVo 把vo
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/26 13:52:20
     */
    Boolean chaseOrderAdd(ModelSamplingTaskChaseOrderPostVo putVo);

    /**
     * 按id查询
     *
     * @param id 身份证件
     * @return {@link ModelSamplingTaskGetVo }
     * @author lifuhao
     * @date 2024/09/29 15:30:47
     */
    ModelSamplingTaskGetVo queryById(String id);

    /**
     * 撤销对应任务节点
     * @param modelSamplingTaskPutVo
     * @return
     */
    RestResult<String> revokeTaskNode(ModelSamplingTaskPutVo modelSamplingTaskPutVo);


    /**
     * 查询款式阶段
     * @return
     */
    JSONArray queryPdmStageList();

    /**
     * 查询进度跟踪
     *
     * @param queryModelSamplingTaskVo 查询模型采样任务vo
     * @return {@link RestResult }<{@link List }<{@link ModelSamplingTaskGetVo }>>
     * @author lifuhao
     * @date 2024/10/30 14:46:38
     */
    RestResult<List<ModelSamplingTaskGetVo>> queryProgressTracking(ModelSamplingTaskQueryVo queryModelSamplingTaskVo);


    /**
     * 导出进度跟踪
     *
     * @param queryModelSamplingTaskVo 查询模型采样任务vo
     * @param response                 响应
     */
    void exportProgressTracking(ModelSamplingTaskQueryVo queryModelSamplingTaskVo, HttpServletResponse response);

    RestResult<List<ModelSamplingTaskProocessGetVo>> pcMySamplingTaskPage(ModelSamplingTaskQueryDto queriedVo2Dto);

    RestResult<List<ModelSamplingTaskProocessGetVo>> pcCompleteMySamplingTaskPage(ModelSamplingTaskQueryDto queriedVo2Dto);


    Boolean updateProgressTracking(ModelSamplingTaskGetVo modelSamplingTaskGetVo);

    /**
     * 同安-新增开发订单
     *
     * @param putVo 把vo
     * @return {@link Boolean }
     * @author hcy
     */
    Boolean developOrderAdd(ModelSamplingTaskChaseOrderPostVo putVo);

    /**
     * 同安-同步escm同步细码数据
     *
     * @param putVo 把vo
     * @return {@link Boolean }
     * @author hcy
     */
    Boolean syncDevelopOrderAdd(ModelSamplingTaskChaseOrderPostVo putVo);

    /**
     * 暂停
     * @param modifyDto
     * @return
     */
    Boolean pause(ModelSamplingTaskModifyDto modifyDto);

    /**
     * 中止
     * @param modifyDto
     * @return
     */
    Boolean discontinue(ModelSamplingTaskModifyDto modifyDto);

    /**
     * 取消暂停和中止
     * @param modifyDto
     * @return
     */
    Boolean cancelPauseAndDiscontinue(ModelSamplingTaskModifyDto modifyDto);

    /**
     * 同安-复版订单新增
     *
     * @param putVo 把vo
     * @return {@link Boolean }
     * @author hcy
     */
    Boolean taRepeatOrderAdd(ModelSamplingTaskChaseOrderPostVo putVo);

    /**
     * 同安-查询未完成任务
     *
     * @param queryModelSamplingTaskVo 模型采样任务查询vo
     * @return {@link RestResult }<{@link List }<{@link ModelSamplingTaskGetVo }>>
     * @author hcy
     */
    RestResult<List<ModelSamplingTaskGetVo>> taNotCompletePage( ModelSamplingTaskQueryVo queryModelSamplingTaskVo);

    /**
     * 同安-查询任务列表
     *
     * @param queryTaskDto
     * @return
     */
    PageInfo<ModelSamplingTaskViewDto> taTaskPage(ModelSamplingTaskQueryDto queryTaskDto);

    /**
     * 查询款式任务阶段数据
     * @param queryVo
     * @return
     */
    List<JSONObject> queryModelTaskStage(ModelSamplingTaskQueryVo queryVo);
    /**
     * 同安-打样任务报表
     *
     * @param queryModelSamplingTaskDto
     * @return {@link RestResult }<{@link List }<{@link ModelSamplingTaskGetVo }>>
     * @author
     */
    RestResult<List<JSONObject>> sewingReportPage(ModelSamplingTaskQueryDto queryModelSamplingTaskDto);
    /**
     * 同安-打样任务报表导出
     *
     * @param queryModelSamplingTaskDto
     * @return {@link RestResult }<{@link List }<{@link ModelSamplingTaskGetVo }>>
     * @author
     */
    void sewingReportExport(ModelSamplingTaskQueryDto queryModelSamplingTaskDto, HttpServletResponse response);

    /**
     * 批量更新打样任务标志字段
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     */
    Boolean taBatchUpdateSign(ModelSamplingTaskModifyDto modifyDto);


    /**
     * 同安-导出开发订单对应领料单
     *
     * @param taskQueryDto 查询任务dto
     * @param response 响应
     */
    void taExportPicking(ModelSamplingTaskQueryDto taskQueryDto, HttpServletResponse response);

    /**
     * 同安-同步获取复版数据
     *
     * @param queryVo 查询模型采样任务vo
     * @return {@link Boolean }
     * @author hcy
     */
    String taSyncRepeatTask(@Valid ModelSamplingTaskRepeatSyncTaskVo queryVo);

    /**
     * 批量删除
     *
     * @param idList id列表
     * @return {@link Boolean }
     * @author hcy
     */
    Boolean batchDelete(List<String> idList);

    /**
     * 批量开发订单订单交期
     * @param putVo
     * @return
     */
    Boolean batchUpdateDeliveryTime(ModelSamplingTaskPutVo putVo);

    /**
     *  查询款式打样任务阶段阶段下拉框
     *
     * @param queryDto 查询任务dto
     * @return {@link List }<{@link Column }>
     */
    List<Column> queryOptionStage(ModelSamplingTaskQueryDto queryDto);

    /**
     * 同安-产前任务任务确认同步任务批量新增
     *
     * @param taskAddDtoList 添加任务dto
     * @return {@link Boolean }
     * @author hcy
     */
    Boolean preJobConfirmSyncTaskBatchAdd(List<ModelSamplingTaskAddDto> taskAddDtoList);

    /**
     * 确认面辅料收货
     *
     * @param putVo
     * @return
     */
    boolean fabricConfirm(ModelSamplingTaskPutVo putVo);

    /**
     * 同安-同步获取新增任务数据
     *
     * @param taskAddDto 添加任务dto
     * @return {@link Boolean }
     * @author hcy
     */
    Boolean modelAddSyncTaskBatchAdd(ModelSamplingTaskAddDto taskAddDto);

    /**
     * 同安-处理新增任务
     *
     * @param modelId      模型id
     * @param syncStatus   同步状态
     * @param modelViewDto 模型视图dto
     * @return {@link Boolean }
     * @author hcy
     */
    Boolean handleAddTask(String modelId, Boolean syncStatus, ModelViewDto modelViewDto);

    /**
     * 同安-同步获取更新任务数据
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     * @author hcy
     */
    Boolean modelUpdateSyncTaskBatch(@RequestBody ModelSamplingTaskModifyDto modifyDto);
}
