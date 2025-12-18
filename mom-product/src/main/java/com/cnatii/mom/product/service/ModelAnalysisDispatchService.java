package com.cnatii.mom.product.service;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisDispatchAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisDispatchModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisDispatchQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisDispatchViewDto;
import com.cnatii.mom.product.vo.output.DispatchBaoGongGetVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisDispatchGetVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisDispatchProcessQueryVo;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 工序派工货号表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-07-16
 */
public interface ModelAnalysisDispatchService {

    /**
     * 初始化派工主表
     *
     * @param dispatchAddDto 添加dto
     */
    void initDispatch(ModelAnalysisDispatchAddDto dispatchAddDto);

    /**
     * 配套派工列表
     *
     * @param queryDto 查询dto
     * @return 配套派工列表
     */
    PageInfo<ModelAnalysisDispatchViewDto> queryDispatchPage(ModelAnalysisDispatchQueryDto queryDto);

    /**
     * 查询派工明细(查询工序)
     * @param id
     * @return
     */
    ModelAnalysisDispatchViewDto queryDetailById(String id);

    /**
     * 确认派工
     * @param modifyDto
     */
    void confirmDispatch(ModelAnalysisDispatchModifyDto modifyDto);

    /**
     * 返回派工
     * @param modifyDto
     */
    void revertDispatch(ModelAnalysisDispatchModifyDto modifyDto);

    /**
     * 车缝派工列表
     *
     * @param queryDto 列表查询dto
     * @return 车缝派工列表
     */
    PageInfo<ModelAnalysisDispatchGetVo> sewingReportRecordPage(ModelAnalysisDispatchQueryDto queryDto);

    /**
     * 查询工序派工列表
     *
     * @param vo 查询dto
     * @return 工序派工列表
     *
     */
    DispatchBaoGongGetVo queryDispatchProcessList(ModelAnalysisDispatchProcessQueryVo vo);


    /**
     * 初始化更新派工数据
     *
     * @param modifyDto 更新dto
     */
    Boolean initUpdateDispatch(ModelAnalysisDispatchModifyDto modifyDto);

    /**
     * 配套同步派工-查询当前货号工序下的配套工段(同安)
     *
     * @param queryDto 查询dto
     * @return
     */
    List<JSONObject> queryDataWorkshopList(ModelAnalysisDispatchQueryDto queryDto);

    /**
     * 工序编排-按工段同步配套派工(新)(同安)
     * @param dispatchAddDto 添加dto
     */
    void initPtDispatchNew(ModelAnalysisDispatchAddDto dispatchAddDto);
}
