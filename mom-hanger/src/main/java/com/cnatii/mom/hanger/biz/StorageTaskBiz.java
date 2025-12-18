package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.hanger.entity.StorageTask;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.StorageTaskAddDto;
import com.cnatii.mom.common.hanger.dto.modify.StorageTaskModifyDto;
import com.cnatii.mom.common.hanger.dto.query.StorageTaskQueryDto;
import com.cnatii.mom.common.hanger.dto.view.StorageTaskViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 存储杆呼叫任务主表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-03-11
 */
public interface StorageTaskBiz extends IService<StorageTask> {

    /**
     * 新增存储杆呼叫任务主表信息
     *
     * @param addStorageTaskDto 新增存储杆呼叫任务主表信息
     * @return 新增存储杆呼叫任务主表信息
     */
	String add(StorageTaskAddDto addStorageTaskDto);


    /**
     * 批量新增存储杆呼叫任务主表信息
     *
     * @param addStorageTaskDtoList 批量新增存储杆呼叫任务主表信息
     * @return 批量新增存储杆呼叫任务主表信息
     */
    Boolean batchAdd(List<StorageTaskAddDto> addStorageTaskDtoList);


    /**
     * 更新存储杆呼叫任务主表信息
     *
     * @param modifyStorageTaskDto 更新存储杆呼叫任务主表信息
     * @return 更新存储杆呼叫任务主表信息
     */
    Boolean update(StorageTaskModifyDto modifyStorageTaskDto);


    /**
     * 删除存储杆呼叫任务主表信息
     *
     * @param id 存储杆呼叫任务主表Id
     * @return 删除存储杆呼叫任务主表信息
     */
    Boolean delete(String id);


    /**
     * 根据存储杆呼叫任务主表ID查询存储杆呼叫任务主表信息
     *
     * @param id 存储杆呼叫任务主表ID
     * @return 根据存储杆呼叫任务主表ID查询存储杆呼叫任务主表信息
     */
    StorageTask queryById(String id);


    /**
     * 根据条件查询存储杆呼叫任务主表 信息
     *
     * @param queryStorageTaskDto 查询存储杆呼叫任务主表dto
     * @return 存储杆呼叫任务主表 信息
     */
    StorageTask queryByModel(StorageTaskQueryDto queryStorageTaskDto);


    /**
     * 查询存储杆呼叫任务主表列表（不分页）
     *
     * @param queryStorageTaskDto 查询存储杆呼叫任务主表dto
     * @return 存储杆呼叫任务主表列表
     */
    List<StorageTask> queryList(StorageTaskQueryDto queryStorageTaskDto);


    /**
     * 分页查询存储杆呼叫任务主表列表
     *
     * @param queryStorageTaskDto 查询存储杆呼叫任务主表dto
     * @return 存储杆呼叫任务主表列表
     */
    PageInfo<StorageTaskViewDto> queryStorageTaskPage(StorageTaskQueryDto queryStorageTaskDto);

}
