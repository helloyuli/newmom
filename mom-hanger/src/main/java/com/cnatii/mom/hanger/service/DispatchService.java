package com.cnatii.mom.hanger.service;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.hanger.dto.add.DispatchAddDto;
import com.cnatii.mom.common.hanger.dto.add.ReportRecordFlowAddDto;
import com.cnatii.mom.common.hanger.dto.modify.DispatchModifyDto;
import com.cnatii.mom.common.hanger.dto.query.DispatchQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 派工主表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
public interface DispatchService {


    /**
     * 初始化派工主表
     *
     * @param addDto 添加dto
     */
    void initDispatch(DispatchAddDto addDto);


    /**
     * 更新
     *
     * @param modifyDto 修改数据
     */
    void update(DispatchModifyDto modifyDto);


    /**
     * 根据主键查询对应派工信息
     *
     * @param id 本我
     * @return {@link DispatchViewDto }
     */
    DispatchViewDto queryById(String id);


    /**
     * 更改流程排序
     *
     * @param modifyDto 修改数据
     */
    void changeProcessSort(DispatchModifyDto modifyDto);


    /**
     * 分也查询派工记录
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link DispatchViewDto }>
     */
    PageInfo<DispatchViewDto> queryPage(DispatchQueryDto queryDto);


    /**
     * 查询报工列表界面
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link DispatchViewDto }>
     */
    PageInfo<DispatchViewDto> queryReportPage(DispatchQueryDto queryDto);


    /**
     * 查询报表详细信息
     *
     * @param id 本我
     * @return {@link DispatchViewDto }
     */
    DispatchViewDto queryReportDetail(String id, String rankProcessFlowId);

    /**
     * 提交报工
     *
     * @param addDto 添加dto
     */
    void submitReport(ReportRecordFlowAddDto addDto);


    /**
     * 提交质检报工
     *
     * @param addDto 添加dto
     */
    void submitCheckReport(ReportRecordFlowAddDto addDto);

    /**
     * 查询零件装配
     *
     * @param queryDto 查询dto
     * @return {@link DispatchViewDto }
     */
    DispatchViewDto queryPartFitting(DispatchQueryDto queryDto);


    /**
     * 修改派工状态
     *
     * @param modifyDto 修改数据
     */
    void updateStatus(DispatchModifyDto modifyDto);


    /**
     * 同步工序流
     *
     * @param dispatchId 调度ID
     */
    void syncRankProcessFlow(String dispatchId);

    /**
     * 查询质检报工部门列表
     *
     * @return {@link List }<{@link JSONObject }>
     */
    List<JSONObject> queryReportDeptList();

    /**
     * 提交质检报工
     *
     * @param addDto 添加dto
     */
    void submitTotalCheckReport(ReportRecordFlowAddDto addDto);

}
