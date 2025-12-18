package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.hanger.entity.BirdStorageDetails;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.BirdStorageDetailsAddDto;
import com.cnatii.mom.common.hanger.dto.modify.BirdStorageDetailsModifyDto;
import com.cnatii.mom.common.hanger.dto.query.BirdStorageDetailsQueryDto;
import com.cnatii.mom.common.hanger.dto.view.BirdStorageDetailsViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 鸟勾存储站位库存明细(衣架级别) 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-03-28
 */
public interface BirdStorageDetailsBiz extends IService<BirdStorageDetails> {

    /**
     * 新增鸟勾存储站位库存明细(衣架级别)信息
     *
     * @param addBirdStorageDetailsDto 新增鸟勾存储站位库存明细(衣架级别)信息
     * @return 新增鸟勾存储站位库存明细(衣架级别)信息
     */
    String add(BirdStorageDetailsAddDto addBirdStorageDetailsDto);


    /**
     * 批量新增鸟勾存储站位库存明细(衣架级别)信息
     *
     * @param addBirdStorageDetailsDtoList 批量新增鸟勾存储站位库存明细(衣架级别)信息
     * @return 批量新增鸟勾存储站位库存明细(衣架级别)信息
     */
    Boolean batchAdd(List<BirdStorageDetailsAddDto> addBirdStorageDetailsDtoList);


    /**
     * 更新鸟勾存储站位库存明细(衣架级别)信息
     *
     * @param modifyBirdStorageDetailsDto 更新鸟勾存储站位库存明细(衣架级别)信息
     * @return 更新鸟勾存储站位库存明细(衣架级别)信息
     */
    Boolean update(BirdStorageDetailsModifyDto modifyBirdStorageDetailsDto);


    /**
     * 删除鸟勾存储站位库存明细(衣架级别)信息
     *
     * @param id 鸟勾存储站位库存明细(衣架级别)Id
     * @return 删除鸟勾存储站位库存明细(衣架级别)信息
     */
    Boolean delete(String id);


    /**
     * 根据鸟勾存储站位库存明细(衣架级别)ID查询鸟勾存储站位库存明细(衣架级别)信息
     *
     * @param id 鸟勾存储站位库存明细(衣架级别)ID
     * @return 根据鸟勾存储站位库存明细(衣架级别)ID查询鸟勾存储站位库存明细(衣架级别)信息
     */
    BirdStorageDetails queryById(String id);


    /**
     * 根据条件查询鸟勾存储站位库存明细(衣架级别) 信息
     *
     * @param queryBirdStorageDetailsDto 查询鸟勾存储站位库存明细(衣架级别)dto
     * @return 鸟勾存储站位库存明细(衣架级别) 信息
     */
    BirdStorageDetails queryByModel(BirdStorageDetailsQueryDto queryBirdStorageDetailsDto);


    /**
     * 查询鸟勾存储站位库存明细(衣架级别)列表（不分页）
     *
     * @param queryBirdStorageDetailsDto 查询鸟勾存储站位库存明细(衣架级别)dto
     * @return 鸟勾存储站位库存明细(衣架级别)列表
     */
    List<BirdStorageDetails> queryList(BirdStorageDetailsQueryDto queryBirdStorageDetailsDto);


    /**
     * 分页查询鸟勾存储站位库存明细(衣架级别)列表
     *
     * @param queryBirdStorageDetailsDto 查询鸟勾存储站位库存明细(衣架级别)dto
     * @return 鸟勾存储站位库存明细(衣架级别)列表
     */
    PageInfo<BirdStorageDetailsViewDto> queryBirdStorageDetailsPage(BirdStorageDetailsQueryDto queryBirdStorageDetailsDto);

}
