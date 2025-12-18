package com.cnatii.mom.wms.biz;

import com.cnatii.mom.wms.entity.StocktakingRecords;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.wms.dto.add.StocktakingRecordsAddDto;
import com.cnatii.mom.common.wms.dto.modify.StocktakingRecordsModifyDto;
import com.cnatii.mom.common.wms.dto.query.StocktakingRecordsQueryDto;
import com.cnatii.mom.common.wms.dto.view.StocktakingRecordsViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 盘点记录 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-10-14
 */
public interface StocktakingRecordsBiz extends IService<StocktakingRecords> {

    /**
     * 新增盘点记录信息
     *
     * @param addStocktakingRecordsDto 新增盘点记录信息
     * @return 新增盘点记录信息
     */
    Boolean add(StocktakingRecordsAddDto addStocktakingRecordsDto);


    /**
     * 批量新增盘点记录信息
     *
     * @param addStocktakingRecordsDtoList 批量新增盘点记录信息
     * @return 批量新增盘点记录信息
     */
    Boolean batchAdd(List<StocktakingRecordsAddDto> addStocktakingRecordsDtoList);


    /**
     * 更新盘点记录信息
     *
     * @param modifyStocktakingRecordsDto 更新盘点记录信息
     * @return 更新盘点记录信息
     */
    Boolean update(StocktakingRecordsModifyDto modifyStocktakingRecordsDto);


    /**
     * 删除盘点记录信息
     *
     * @param id 盘点记录Id
     * @return 删除盘点记录信息
     */
    Boolean delete(String id);


    /**
     * 根据盘点记录ID查询盘点记录信息
     *
     * @param id 盘点记录ID
     * @return 根据盘点记录ID查询盘点记录信息
     */
    StocktakingRecords queryById(String id);


    /**
     * 根据条件查询盘点记录 信息
     *
     * @param queryStocktakingRecordsDto 查询盘点记录dto
     * @return 盘点记录 信息
     */
    StocktakingRecords queryByModel(StocktakingRecordsQueryDto queryStocktakingRecordsDto);


    /**
     * 查询盘点记录列表（不分页）
     *
     * @param queryStocktakingRecordsDto 查询盘点记录dto
     * @return 盘点记录列表
     */
    List<StocktakingRecords> queryList(StocktakingRecordsQueryDto queryStocktakingRecordsDto);


    /**
     * 分页查询盘点记录列表
     *
     * @param queryStocktakingRecordsDto 查询盘点记录dto
     * @return 盘点记录列表
     */
    PageInfo<StocktakingRecordsViewDto> queryStocktakingRecordsPage(StocktakingRecordsQueryDto queryStocktakingRecordsDto);

}
