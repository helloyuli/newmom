package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.ModelPlushFillingDetail;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.ModelPlushFillingDetailAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelPlushFillingDetailModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPlushFillingDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelPlushFillingDetailViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式详情充绒明细表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-07-03
 */
public interface ModelPlushFillingDetailBiz extends IService<ModelPlushFillingDetail> {

    /**
     * 新增款式详情充绒明细表信息
     *
     * @param addModelPlushFillingDetailDto 新增款式详情充绒明细表信息
     * @return 新增款式详情充绒明细表信息
     */
    Boolean add(ModelPlushFillingDetailAddDto addModelPlushFillingDetailDto);


    /**
     * 批量新增款式详情充绒明细表信息
     *
     * @param addModelPlushFillingDetailDtoList 批量新增款式详情充绒明细表信息
     * @return 批量新增款式详情充绒明细表信息
     */
    Boolean batchAdd(List<ModelPlushFillingDetailAddDto> addModelPlushFillingDetailDtoList);


    /**
     * 更新款式详情充绒明细表信息
     *
     * @param modifyModelPlushFillingDetailDto 更新款式详情充绒明细表信息
     * @return 更新款式详情充绒明细表信息
     */
    Boolean update(ModelPlushFillingDetailModifyDto modifyModelPlushFillingDetailDto);


    /**
     * 删除款式详情充绒明细表信息
     *
     * @param id 款式详情充绒明细表Id
     * @return 删除款式详情充绒明细表信息
     */
    Boolean delete(String id);


    /**
     * 根据款式详情充绒明细表ID查询款式详情充绒明细表信息
     *
     * @param id 款式详情充绒明细表ID
     * @return 根据款式详情充绒明细表ID查询款式详情充绒明细表信息
     */
    ModelPlushFillingDetail queryById(String id);


    /**
     * 根据条件查询款式详情充绒明细表 信息
     *
     * @param queryModelPlushFillingDetailDto 查询款式详情充绒明细表dto
     * @return 款式详情充绒明细表 信息
     */
    ModelPlushFillingDetail queryByModel(ModelPlushFillingDetailQueryDto queryModelPlushFillingDetailDto);


    /**
     * 查询款式详情充绒明细表列表（不分页）
     *
     * @param queryModelPlushFillingDetailDto 查询款式详情充绒明细表dto
     * @return 款式详情充绒明细表列表
     */
    List<ModelPlushFillingDetail> queryList(ModelPlushFillingDetailQueryDto queryModelPlushFillingDetailDto);


    /**
     * 分页查询款式详情充绒明细表列表
     *
     * @param queryModelPlushFillingDetailDto 查询款式详情充绒明细表dto
     * @return 款式详情充绒明细表列表
     */
    PageInfo<ModelPlushFillingDetailViewDto> queryModelPlushFillingDetailPage(ModelPlushFillingDetailQueryDto queryModelPlushFillingDetailDto);

}
