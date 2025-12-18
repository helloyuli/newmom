package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.hanger.entity.StorageTaskDetile;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.StorageTaskDetileAddDto;
import com.cnatii.mom.common.hanger.dto.modify.StorageTaskDetileModifyDto;
import com.cnatii.mom.common.hanger.dto.query.StorageTaskDetileQueryDto;
import com.cnatii.mom.common.hanger.dto.view.StorageTaskDetileViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 存储杆呼叫任务从表（任务衣架） 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-03-11
 */
public interface StorageTaskDetileBiz extends IService<StorageTaskDetile> {

    /**
     * 新增存储杆呼叫任务从表（任务衣架）信息
     *
     * @param addStorageTaskDetileDto 新增存储杆呼叫任务从表（任务衣架）信息
     * @return 新增存储杆呼叫任务从表（任务衣架）信息
     */
    Boolean add(StorageTaskDetileAddDto addStorageTaskDetileDto);


    /**
     * 批量新增存储杆呼叫任务从表（任务衣架）信息
     *
     * @param addStorageTaskDetileDtoList 批量新增存储杆呼叫任务从表（任务衣架）信息
     * @return 批量新增存储杆呼叫任务从表（任务衣架）信息
     */
    Boolean batchAdd(List<StorageTaskDetileAddDto> addStorageTaskDetileDtoList);


    /**
     * 更新存储杆呼叫任务从表（任务衣架）信息
     *
     * @param modifyStorageTaskDetileDto 更新存储杆呼叫任务从表（任务衣架）信息
     * @return 更新存储杆呼叫任务从表（任务衣架）信息
     */
    Boolean update(StorageTaskDetileModifyDto modifyStorageTaskDetileDto);


    /**
     * 删除存储杆呼叫任务从表（任务衣架）信息
     *
     * @param id 存储杆呼叫任务从表（任务衣架）Id
     * @return 删除存储杆呼叫任务从表（任务衣架）信息
     */
    Boolean delete(String id);


    /**
     * 根据存储杆呼叫任务从表（任务衣架）ID查询存储杆呼叫任务从表（任务衣架）信息
     *
     * @param id 存储杆呼叫任务从表（任务衣架）ID
     * @return 根据存储杆呼叫任务从表（任务衣架）ID查询存储杆呼叫任务从表（任务衣架）信息
     */
    StorageTaskDetile queryById(String id);


    /**
     * 根据条件查询存储杆呼叫任务从表（任务衣架） 信息
     *
     * @param queryStorageTaskDetileDto 查询存储杆呼叫任务从表（任务衣架）dto
     * @return 存储杆呼叫任务从表（任务衣架） 信息
     */
    StorageTaskDetile queryByModel(StorageTaskDetileQueryDto queryStorageTaskDetileDto);


    /**
     * 查询存储杆呼叫任务从表（任务衣架）列表（不分页）
     *
     * @param queryStorageTaskDetileDto 查询存储杆呼叫任务从表（任务衣架）dto
     * @return 存储杆呼叫任务从表（任务衣架）列表
     */
    List<StorageTaskDetile> queryList(StorageTaskDetileQueryDto queryStorageTaskDetileDto);


    /**
     * 分页查询存储杆呼叫任务从表（任务衣架）列表
     *
     * @param queryStorageTaskDetileDto 查询存储杆呼叫任务从表（任务衣架）dto
     * @return 存储杆呼叫任务从表（任务衣架）列表
     */
    PageInfo<StorageTaskDetileViewDto> queryStorageTaskDetilePage(StorageTaskDetileQueryDto queryStorageTaskDetileDto);

}
