package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.MakingOrderDetails;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.MakingOrderDetailsAddDto;
import com.cnatii.mom.common.product.dto.modify.MakingOrderDetailsModifyDto;
import com.cnatii.mom.common.product.dto.query.MakingOrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.MakingOrderDetailsViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 生产制单详情表 服务类
 * </p>
 *
 * @author zyj
 * @since 2025-12-17
 */
public interface MakingOrderDetailsBiz extends IService<MakingOrderDetails> {

    /**
     * 新增生产制单详情表信息
     *
     * @param addMakingOrderDetailsDto 新增生产制单详情表信息
     * @return 新增生产制单详情表信息
     */
    Boolean add(MakingOrderDetailsAddDto addMakingOrderDetailsDto);


    /**
     * 批量新增生产制单详情表信息
     *
     * @param addMakingOrderDetailsDtoList 批量新增生产制单详情表信息
     * @return 批量新增生产制单详情表信息
     */
    Boolean batchAdd(List<MakingOrderDetailsAddDto> addMakingOrderDetailsDtoList);


    /**
     * 更新生产制单详情表信息
     *
     * @param modifyMakingOrderDetailsDto 更新生产制单详情表信息
     * @return 更新生产制单详情表信息
     */
    Boolean update(MakingOrderDetailsModifyDto modifyMakingOrderDetailsDto);


    /**
     * 删除生产制单详情表信息
     *
     * @param id 生产制单详情表Id
     * @return 删除生产制单详情表信息
     */
    Boolean delete(String id);


    /**
     * 根据生产制单详情表ID查询生产制单详情表信息
     *
     * @param id 生产制单详情表ID
     * @return 根据生产制单详情表ID查询生产制单详情表信息
     */
    MakingOrderDetails queryById(String id);


    /**
     * 根据条件查询生产制单详情表 信息
     *
     * @param queryMakingOrderDetailsDto 查询生产制单详情表dto
     * @return 生产制单详情表 信息
     */
    MakingOrderDetails queryByModel(MakingOrderDetailsQueryDto queryMakingOrderDetailsDto);


    /**
     * 查询生产制单详情表列表（不分页）
     *
     * @param queryMakingOrderDetailsDto 查询生产制单详情表dto
     * @return 生产制单详情表列表
     */
    List<MakingOrderDetails> queryList(MakingOrderDetailsQueryDto queryMakingOrderDetailsDto);


    /**
     * 分页查询生产制单详情表列表
     *
     * @param queryMakingOrderDetailsDto 查询生产制单详情表dto
     * @return 生产制单详情表列表
     */
    PageInfo<MakingOrderDetailsViewDto> queryMakingOrderDetailsPage(MakingOrderDetailsQueryDto queryMakingOrderDetailsDto);

}
