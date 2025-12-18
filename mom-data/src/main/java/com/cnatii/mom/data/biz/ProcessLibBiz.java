package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.DataProcessLibAddDto;
import com.cnatii.mom.common.data.dto.modify.DataProcessLibModifyDto;
import com.cnatii.mom.common.data.dto.query.DataProcessLibQueryDto;
import com.cnatii.mom.common.data.dto.view.DataProcessLibViewDto;
import com.cnatii.mom.data.entity.ProcessLib;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 工序库 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
public interface ProcessLibBiz extends IService<ProcessLib> {

    /**
     * 新增工序库信息
     *
     * @param addProcessLibDto 新增工序库信息
     * @return 新增工序库信息
     */
    String add(DataProcessLibAddDto addProcessLibDto);


    /**
     * 批量新增工序库信息
     *
     * @param addProcessLibDtoList 批量新增工序库信息
     * @return 批量新增工序库信息
     */
    List<ProcessLib>  batchAdd(List<DataProcessLibAddDto> addProcessLibDtoList);


    /**
     * 更新工序库信息
     *
     * @param modifyProcessLibDto 更新工序库信息
     * @return 更新工序库信息
     */
    Boolean update(DataProcessLibModifyDto modifyProcessLibDto);


    /**
     * 删除工序库信息
     *
     * @param id 工序库Id
     * @return 删除工序库信息
     */
    Boolean delete(String id);


    /**
     * 根据工序库ID查询工序库信息
     *
     * @param id 工序库ID
     * @return 根据工序库ID查询工序库信息
     */
    ProcessLib queryById(String id);


    /**
     * 根据条件查询工序库 信息
     *
     * @param queryProcessLibDto 查询工序库dto
     * @return 工序库 信息
     */
    ProcessLib queryByModel(DataProcessLibQueryDto queryProcessLibDto);


    /**
     * 查询工序库列表（不分页）
     *
     * @param queryProcessLibDto 查询工序库dto
     * @return 工序库列表
     */
    List<ProcessLib> queryList(DataProcessLibQueryDto queryProcessLibDto);
    /**
     * 查询工序库Id列表（不分页）
     *
     * @param queryProcessLibDto 查询工序库dto
     * @return 工序库列表
     */
    List<String> queryIdList(DataProcessLibQueryDto queryProcessLibDto);


    /**
     * 分页查询工序库列表
     *
     * @param queryProcessLibDto 查询工序库dto
     * @return 工序库列表
     */
    PageInfo<DataProcessLibViewDto> queryProcessLibPage(DataProcessLibQueryDto queryProcessLibDto);

}
