package com.cnatii.mom.crop.biz;

import com.cnatii.mom.crop.entity.MatingDeliverMeasuresDetail;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.MatingDeliverMeasuresDetailAddDto;
import com.cnatii.mom.common.crop.dto.modify.MatingDeliverMeasuresDetailModifyDto;
import com.cnatii.mom.common.crop.dto.query.MatingDeliverMeasuresDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.MatingDeliverMeasuresDetailViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 配套交接尺码配套明细 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-08-20
 */
public interface MatingDeliverMeasuresDetailBiz extends IService<MatingDeliverMeasuresDetail> {

    /**
     * 新增配套交接尺码配套明细信息
     *
     * @param addMatingDeliverMeasuresDetailDto 新增配套交接尺码配套明细信息
     * @return 新增配套交接尺码配套明细信息
     */
    Boolean add(MatingDeliverMeasuresDetailAddDto addMatingDeliverMeasuresDetailDto);


    /**
     * 批量新增配套交接尺码配套明细信息
     *
     * @param addMatingDeliverMeasuresDetailDtoList 批量新增配套交接尺码配套明细信息
     * @return 批量新增配套交接尺码配套明细信息
     */
    Boolean batchAdd(List<MatingDeliverMeasuresDetailAddDto> addMatingDeliverMeasuresDetailDtoList);


    /**
     * 更新配套交接尺码配套明细信息
     *
     * @param modifyMatingDeliverMeasuresDetailDto 更新配套交接尺码配套明细信息
     * @return 更新配套交接尺码配套明细信息
     */
    Boolean update(MatingDeliverMeasuresDetailModifyDto modifyMatingDeliverMeasuresDetailDto);


    /**
     * 删除配套交接尺码配套明细信息
     *
     * @param id 配套交接尺码配套明细Id
     * @return 删除配套交接尺码配套明细信息
     */
    Boolean delete(String id);


    /**
     * 根据配套交接尺码配套明细ID查询配套交接尺码配套明细信息
     *
     * @param id 配套交接尺码配套明细ID
     * @return 根据配套交接尺码配套明细ID查询配套交接尺码配套明细信息
     */
    MatingDeliverMeasuresDetail queryById(String id);


    /**
     * 根据条件查询配套交接尺码配套明细 信息
     *
     * @param queryMatingDeliverMeasuresDetailDto 查询配套交接尺码配套明细dto
     * @return 配套交接尺码配套明细 信息
     */
    MatingDeliverMeasuresDetail queryByModel(MatingDeliverMeasuresDetailQueryDto queryMatingDeliverMeasuresDetailDto);


    /**
     * 查询配套交接尺码配套明细列表（不分页）
     *
     * @param queryMatingDeliverMeasuresDetailDto 查询配套交接尺码配套明细dto
     * @return 配套交接尺码配套明细列表
     */
    List<MatingDeliverMeasuresDetail> queryList(MatingDeliverMeasuresDetailQueryDto queryMatingDeliverMeasuresDetailDto);


    /**
     * 分页查询配套交接尺码配套明细列表
     *
     * @param queryMatingDeliverMeasuresDetailDto 查询配套交接尺码配套明细dto
     * @return 配套交接尺码配套明细列表
     */
    PageInfo<MatingDeliverMeasuresDetailViewDto> queryMatingDeliverMeasuresDetailPage(MatingDeliverMeasuresDetailQueryDto queryMatingDeliverMeasuresDetailDto);

}
