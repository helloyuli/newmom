package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.modify.ModelDetailSizeModifyDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.pdm.entity.ModelSamplingTask;
import com.cnatii.mom.pdm.vo.query.ModelDetailSizeQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.validation.Valid;

/**
 * <p>
 * 款式细码表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface ModelDetailSizeService {


    /**
     * 查询款式细码比表数据
     * @param queryModelDetailSizeVo
     * @return
     */
    RestResult<ObjectNode> queryDetailSize(ModelDetailSizeQueryVo queryModelDetailSizeVo);


    /**
     * 保存款式细码表数据
     *
     * @param param          param
     * @param chaseOrder     是否追单(0:否 1:是)
     * @param samplingTaskId 采样任务id
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/26 15:33:09
     */
    Boolean saveOrUpdate(String param,Boolean chaseOrder,String samplingTaskId);


    /**
     * 同安-保存款式细码表数据
     *
     * @param param          param
     * @param chaseOrder     是否追单(0:否 1:是)
     * @param samplingTaskId 采样任务id
     * @param ignoreRws      是否忽略RWS(0:否 1:是)
     */
    Boolean taSaveOrUpdate(String param, Boolean chaseOrder, String samplingTaskId, Boolean ignoreRws);

    /**
     * 处理导入的尺码数据
     *
     * @param modelDetailSizeModifyDto 模型细节尺寸修改dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/24 19:37:19
     */
    Boolean importUpdateDetailSize(ModelDetailSizeModifyDto modelDetailSizeModifyDto);

    /**
     * 查询款式细码表模板
     *
     * @param queryModelDetailSizeVo 查询模型细节尺寸vo
     * @return {@link RestResult<ObjectNode> }
     */
    RestResult<ObjectNode> queryDetailSizeTemplate(ModelDetailSizeQueryVo queryModelDetailSizeVo);

    /**
     * 同步ESCM的细码数据
     *
     * @param queryModelDetailSizeVo 查询模型细节尺寸vo
     * @return {@link RestResult<ObjectNode> }
     */
    Boolean syncDetailSize(@Valid ModelDetailSizeQueryVo queryModelDetailSizeVo);

    void syncDetailSizeByTask(ModelViewDto modelViewDto, ModelSamplingTask modelSamplingTask);

    /**
     * 同安-查询款式任务细码表数据
     *
     * @param queryModelDetailSizeVo 模型细节尺寸查询vo
     * @return {@link RestResult<ObjectNode> }
     */
    RestResult<ObjectNode> taQueryDetailSizeByTaskId(ModelDetailSizeQueryVo queryModelDetailSizeVo);
}
