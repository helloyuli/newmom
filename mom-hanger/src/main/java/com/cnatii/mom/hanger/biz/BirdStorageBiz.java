package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.hanger.entity.BirdStorage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.BirdStorageAddDto;
import com.cnatii.mom.common.hanger.dto.modify.BirdStorageModifyDto;
import com.cnatii.mom.common.hanger.dto.query.BirdStorageQueryDto;
import com.cnatii.mom.common.hanger.dto.view.BirdStorageViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 鸟勾存储站位库存 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-03-27
 */
public interface BirdStorageBiz extends IService<BirdStorage> {

    /**
     * 新增鸟勾存储站位库存信息
     *
     * @param addBirdStorageDto 新增鸟勾存储站位库存信息
     * @return 新增鸟勾存储站位库存信息
     */
    String add(BirdStorageAddDto addBirdStorageDto);


    /**
     * 批量新增鸟勾存储站位库存信息
     *
     * @param addBirdStorageDtoList 批量新增鸟勾存储站位库存信息
     * @return 批量新增鸟勾存储站位库存信息
     */
    Boolean batchAdd(List<BirdStorageAddDto> addBirdStorageDtoList);


    /**
     * 更新鸟勾存储站位库存信息
     *
     * @param modifyBirdStorageDto 更新鸟勾存储站位库存信息
     * @return 更新鸟勾存储站位库存信息
     */
    Boolean update(BirdStorageModifyDto modifyBirdStorageDto);


    /**
     * 删除鸟勾存储站位库存信息
     *
     * @param id 鸟勾存储站位库存Id
     * @return 删除鸟勾存储站位库存信息
     */
    Boolean delete(String id);


    /**
     * 根据鸟勾存储站位库存ID查询鸟勾存储站位库存信息
     *
     * @param id 鸟勾存储站位库存ID
     * @return 根据鸟勾存储站位库存ID查询鸟勾存储站位库存信息
     */
    BirdStorage queryById(String id);


    /**
     * 根据条件查询鸟勾存储站位库存 信息
     *
     * @param queryBirdStorageDto 查询鸟勾存储站位库存dto
     * @return 鸟勾存储站位库存 信息
     */
    BirdStorage queryByModel(BirdStorageQueryDto queryBirdStorageDto);


    /**
     * 查询鸟勾存储站位库存列表（不分页）
     *
     * @param queryBirdStorageDto 查询鸟勾存储站位库存dto
     * @return 鸟勾存储站位库存列表
     */
    List<BirdStorage> queryList(BirdStorageQueryDto queryBirdStorageDto);


    /**
     * 分页查询鸟勾存储站位库存列表
     *
     * @param queryBirdStorageDto 查询鸟勾存储站位库存dto
     * @return 鸟勾存储站位库存列表
     */
    PageInfo<BirdStorageViewDto> queryBirdStoragePage(BirdStorageQueryDto queryBirdStorageDto);

}
