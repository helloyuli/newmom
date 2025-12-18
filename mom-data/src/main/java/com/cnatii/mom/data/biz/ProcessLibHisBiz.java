package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.DataProcessLibHisAddDto;
import com.cnatii.mom.common.data.dto.modify.DataProcessLibHisModifyDto;
import com.cnatii.mom.common.data.dto.query.DataProcessLibHisQueryDto;
import com.cnatii.mom.common.data.dto.view.DataProcessLibHisViewDto;
import com.cnatii.mom.data.entity.ProcessLibHis;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 工序库历史表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
public interface ProcessLibHisBiz extends IService<ProcessLibHis> {

    /**
     * 新增工序库历史表信息
     *
     * @param addProcessLibHisDto 新增工序库历史表信息
     * @return 新增工序库历史表信息
     */
    String add(DataProcessLibHisAddDto addProcessLibHisDto);


    /**
     * 批量新增工序库历史表信息
     *
     * @param addProcessLibHisDtoList 批量新增工序库历史表信息
     * @return 批量新增工序库历史表信息
     */
    Boolean batchAdd(List<DataProcessLibHisAddDto> addProcessLibHisDtoList);


    /**
     * 更新工序库历史表信息
     *
     * @param modifyProcessLibHisDto 更新工序库历史表信息
     * @return 更新工序库历史表信息
     */
    Boolean update(DataProcessLibHisModifyDto modifyProcessLibHisDto);


    /**
     * 删除工序库历史表信息
     *
     * @param id 工序库历史表Id
     * @return 删除工序库历史表信息
     */
    Boolean delete(String id);


    /**
     * 根据工序库历史表ID查询工序库历史表信息
     *
     * @param id 工序库历史表ID
     * @return 根据工序库历史表ID查询工序库历史表信息
     */
    ProcessLibHis queryById(String id);


    /**
     * 根据条件查询工序库历史表 信息
     *
     * @param queryProcessLibHisDto 查询工序库历史表dto
     * @return 工序库历史表 信息
     */
    ProcessLibHis queryByModel(DataProcessLibHisQueryDto queryProcessLibHisDto);


    /**
     * 查询工序库历史表列表（不分页）
     *
     * @param queryProcessLibHisDto 查询工序库历史表dto
     * @return 工序库历史表列表
     */
    List<ProcessLibHis> queryList(DataProcessLibHisQueryDto queryProcessLibHisDto);


    /**
     * 分页查询工序库历史表列表
     *
     * @param queryProcessLibHisDto 查询工序库历史表dto
     * @return 工序库历史表列表
     */
    PageInfo<DataProcessLibHisViewDto> queryProcessLibHisPage(DataProcessLibHisQueryDto queryProcessLibHisDto);

}
