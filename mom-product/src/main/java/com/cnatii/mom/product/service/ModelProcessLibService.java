package com.cnatii.mom.product.service;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.product.dto.add.ModelProcessLibDeleteLineViewDto;
import com.cnatii.mom.common.product.dto.add.ModelProcessLibLineToAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelProcessLibModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelProcessLibQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelProcessLibShowViewDto;
import com.cnatii.mom.common.product.dto.view.ModelProcessLibViewDto;
import com.cnatii.mom.product.entity.ModelProcessLib;
import com.cnatii.mom.product.vo.input.ModelProcessLibAddVo;
import com.cnatii.mom.product.vo.output.ModelProcessLibShowGetVo;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

/**
 * <p>
 * 款式信息-工序表 服务类
 * </p>
 *
 * @author leon
 * @since 2023-10-13
 */
public interface ModelProcessLibService {

    Boolean batchAdd(ModelProcessLibAddVo vo);

    /**
     * 删除款式工序
     *
     * @param id id
     * @return {@link Boolean}
     */
    Boolean delete(String id);

    /**
     * 更新款式工序库
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean update(ModelProcessLibModifyDto modifyDto);

    /**
     * 通过主键查询款式工序库单个工序的详情
     *
     * @param id id
     * @return {@link ModelProcessLibViewDto}
     */
    ModelProcessLibViewDto queryById(String id);


    /**
     * 拷贝其他款式货号下的工序顺序
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean copyOtherModelProcessLib(ModelProcessLibModifyDto modifyDto);

    PageInfo<ModelProcessLibViewDto> queryPage(ModelProcessLibQueryDto queryModelProcessLibDto);

    List<ModelProcessLibViewDto> queryList(ModelProcessLibQueryDto queryModelProcessLibDto);

    /**
     * 模板
     * 款式工序抽屉滑出详情
     *
     * @param modelId 款式id
     * @return 模板详情
     */
    ArrayNode queryModelProcessLibByModelId(String modelId);

    /**
     * 创建选择的款式货号模板
     * <p>
     * {
     * <p>
     * "modelId": "1723891384611438592",          自身款式id
     * "colourDetails": "白色",            颜色
     * "selectColourGroupId": [                   选择的款式色域ID
     * "1723886777499844609"
     * ]
     * }
     *
     * @param dataJson 查询选择的款式对应的款式工序
     * @return 返回状态
     */
    Boolean selectSaveModelArticleNo(ObjectNode dataJson);


    /**
     * 查询款式工序流
     *
     * @param modelProcessLibQueryDto 模型进程库查询dto
     */
    List<ModelProcessLibShowViewDto> queryProcessLibFlow(ModelProcessLibQueryDto modelProcessLibQueryDto);


    /**
     * 连线
     *
     * @param addDto 添加dto
     */
    List<ModelProcessLibShowViewDto> lineTo(ModelProcessLibLineToAddDto addDto);


    /**
     * 删除连线
     *
     * @param deleteDto 删除dto
     * @return {@link List}<{@link ModelProcessLibShowGetVo}>
     */
    List<ModelProcessLibShowViewDto> deleteLine(ModelProcessLibDeleteLineViewDto deleteDto);

    JSONArray initSummarySheet(ModelProcessLibQueryDto queryModelProcessLibDto);

    JSONObject getLatestStage(String modelId);


    /**
     * 导出工序
     *
     * @param queryDto 查询dto
     * @param response 回答
     */
    void exportExcel(ModelProcessLibQueryDto queryDto, HttpServletResponse response);
}
