package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.RestockPlanDetail;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.RestockPlanDetailAddDto;
import com.cnatii.mom.common.product.dto.modify.RestockPlanDetailModifyDto;
import com.cnatii.mom.common.product.dto.query.RestockPlanDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.RestockPlanDetailViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 补裁计划明细表 服务类
 * </p>
 *
 * @author zyj
 * @since 2025-09-22
 */
public interface RestockPlanDetailBiz extends IService<RestockPlanDetail> {

    /**
     * 新增补裁计划明细表信息
     *
     * @param addRestockPlanDetailDto 新增补裁计划明细表信息
     * @return 新增补裁计划明细表信息
     */
    Boolean add(RestockPlanDetailAddDto addRestockPlanDetailDto);


    /**
     * 批量新增补裁计划明细表信息
     *
     * @param addRestockPlanDetailDtoList 批量新增补裁计划明细表信息
     * @return 批量新增补裁计划明细表信息
     */
    Boolean batchAdd(List<RestockPlanDetailAddDto> addRestockPlanDetailDtoList);


    /**
     * 更新补裁计划明细表信息
     *
     * @param modifyRestockPlanDetailDto 更新补裁计划明细表信息
     * @return 更新补裁计划明细表信息
     */
    Boolean update(RestockPlanDetailModifyDto modifyRestockPlanDetailDto);


    /**
     * 删除补裁计划明细表信息
     *
     * @param id 补裁计划明细表Id
     * @return 删除补裁计划明细表信息
     */
    Boolean delete(String id);


    /**
     * 根据补裁计划明细表ID查询补裁计划明细表信息
     *
     * @param id 补裁计划明细表ID
     * @return 根据补裁计划明细表ID查询补裁计划明细表信息
     */
    RestockPlanDetail queryById(String id);


    /**
     * 根据条件查询补裁计划明细表 信息
     *
     * @param queryRestockPlanDetailDto 查询补裁计划明细表dto
     * @return 补裁计划明细表 信息
     */
    RestockPlanDetail queryByModel(RestockPlanDetailQueryDto queryRestockPlanDetailDto);


    /**
     * 查询补裁计划明细表列表（不分页）
     *
     * @param queryRestockPlanDetailDto 查询补裁计划明细表dto
     * @return 补裁计划明细表列表
     */
    List<RestockPlanDetail> queryList(RestockPlanDetailQueryDto queryRestockPlanDetailDto);


    /**
     * 分页查询补裁计划明细表列表
     *
     * @param queryRestockPlanDetailDto 查询补裁计划明细表dto
     * @return 补裁计划明细表列表
     */
    PageInfo<RestockPlanDetailViewDto> queryRestockPlanDetailPage(RestockPlanDetailQueryDto queryRestockPlanDetailDto);

}
