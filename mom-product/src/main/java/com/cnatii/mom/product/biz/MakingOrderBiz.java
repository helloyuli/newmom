package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.MakingOrderAddDto;
import com.cnatii.mom.common.product.dto.modify.MakingOrderModifyDto;
import com.cnatii.mom.common.product.dto.query.MakingOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.MakingOrderViewDto;
import com.cnatii.mom.product.entity.MakingOrder;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 生产制单表 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-11-04
 */
public interface MakingOrderBiz extends IService<MakingOrder> {

    /**
     * 新增生产制单表 信息
     *
     * @param addMakingOrderDto 新增生产制单表信息
     * @return 新增生产制单表信息
     */
    Boolean add(MakingOrderAddDto addMakingOrderDto);


    /**
     * 批量新增生产制单表信息
     *
     * @param addMakingOrderDtoList 批量新增生产制单表信息
     * @return 批量新增生产制单表信息
     */
    Boolean batchAdd(List<MakingOrderAddDto> addMakingOrderDtoList);


    /**
     * 更新生产制单表信息
     *
     * @param modifyMakingOrderDto 更新生产制单表信息
     * @return 更新生产制单表信息
     */
    Boolean update(MakingOrderModifyDto modifyMakingOrderDto);


    /**
     * 删除生产制单表信息
     *
     * @param id 生产制单表Id
     * @return 删除生产制单表信息
     */
    Boolean delete(String id);


    /**
     * 根据生产制单表ID查询生产制单表信息
     *
     * @param id 生产制单表ID
     * @return 根据生产制单表ID查询生产制单表信息
     */
    MakingOrder queryById(String id);


    /**
     * 根据条件查询生产制单表 信息
     *
     * @param queryMakingOrderDto 查询生产制单表dto
     * @return 生产制单表 信息
     */
    MakingOrder queryByModel(MakingOrderQueryDto queryMakingOrderDto);


    /**
     * 查询生产制单表列表（不分页）
     *
     * @param queryMakingOrderDto 查询生产制单表dto
     * @return 生产制单表列表
     */
    List<MakingOrder> queryList(MakingOrderQueryDto queryMakingOrderDto);


    /**
     * 分页查询生产制单表列表
     *
     * @param queryMakingOrderDto 查询生产制单表dto
     * @return 生产制单表列表
     */
    PageInfo<MakingOrderViewDto> queryMakingOrderPage(MakingOrderQueryDto queryMakingOrderDto);

}
