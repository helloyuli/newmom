package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.ModelPlushFilling;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.ModelPlushFillingAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelPlushFillingModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPlushFillingQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelPlushFillingViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式详情充绒表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-07-03
 */
public interface ModelPlushFillingBiz extends IService<ModelPlushFilling> {

    /**
     * 新增款式详情充绒表信息
     *
     * @param addModelPlushFillingDto 新增款式详情充绒表信息
     * @return 新增款式详情充绒表信息
     */
    Boolean add(ModelPlushFillingAddDto addModelPlushFillingDto);


    /**
     * 批量新增款式详情充绒表信息
     *
     * @param addModelPlushFillingDtoList 批量新增款式详情充绒表信息
     * @return 批量新增款式详情充绒表信息
     */
    Boolean batchAdd(List<ModelPlushFillingAddDto> addModelPlushFillingDtoList);


    /**
     * 更新款式详情充绒表信息
     *
     * @param modifyModelPlushFillingDto 更新款式详情充绒表信息
     * @return 更新款式详情充绒表信息
     */
    Boolean update(ModelPlushFillingModifyDto modifyModelPlushFillingDto);


    /**
     * 删除款式详情充绒表信息
     *
     * @param id 款式详情充绒表Id
     * @return 删除款式详情充绒表信息
     */
    Boolean delete(String id);


    /**
     * 根据款式详情充绒表ID查询款式详情充绒表信息
     *
     * @param id 款式详情充绒表ID
     * @return 根据款式详情充绒表ID查询款式详情充绒表信息
     */
    ModelPlushFilling queryById(String id);


    /**
     * 根据条件查询款式详情充绒表 信息
     *
     * @param queryModelPlushFillingDto 查询款式详情充绒表dto
     * @return 款式详情充绒表 信息
     */
    ModelPlushFilling queryByModel(ModelPlushFillingQueryDto queryModelPlushFillingDto);


    /**
     * 查询款式详情充绒表列表（不分页）
     *
     * @param queryModelPlushFillingDto 查询款式详情充绒表dto
     * @return 款式详情充绒表列表
     */
    List<ModelPlushFilling> queryList(ModelPlushFillingQueryDto queryModelPlushFillingDto);


    /**
     * 分页查询款式详情充绒表列表
     *
     * @param queryModelPlushFillingDto 查询款式详情充绒表dto
     * @return 款式详情充绒表列表
     */
    PageInfo<ModelPlushFillingViewDto> queryModelPlushFillingPage(ModelPlushFillingQueryDto queryModelPlushFillingDto);

}
