package com.cnatii.mom.crop.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.InspectAddDto;
import com.cnatii.mom.common.crop.dto.modify.InspectModifyDto;
import com.cnatii.mom.common.crop.dto.query.InspectQueryDto;
import com.cnatii.mom.common.crop.dto.view.InspectViewDto;
import com.cnatii.mom.crop.entity.Inspect;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 裁剪检验 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-10-28
 */
public interface InspectBiz extends IService<Inspect> {

    /**
     * 新增裁剪检验信息
     *
     * @param addInspectDto 新增裁剪检验信息
     * @return 新增裁剪检验信息
     */
    String add(InspectAddDto addInspectDto);


    /**
     * 批量新增裁剪检验信息
     *
     * @param addInspectDtoList 批量新增裁剪检验信息
     * @return 批量新增裁剪检验信息
     */
    Boolean batchAdd(List<InspectAddDto> addInspectDtoList);


    /**
     * 更新裁剪检验信息
     *
     * @param modifyInspectDto 更新裁剪检验信息
     * @return 更新裁剪检验信息
     */
    Boolean update(InspectModifyDto modifyInspectDto);


    /**
     * 删除裁剪检验信息
     *
     * @param id 裁剪检验Id
     * @return 删除裁剪检验信息
     */
    Boolean delete(String id);


    /**
     * 根据裁剪检验ID查询裁剪检验信息
     *
     * @param id 裁剪检验ID
     * @return 根据裁剪检验ID查询裁剪检验信息
     */
    Inspect queryById(String id);


    /**
     * 根据条件查询裁剪检验 信息
     *
     * @param queryInspectDto 查询裁剪检验dto
     * @return 裁剪检验 信息
     */
    Inspect queryByModel(InspectQueryDto queryInspectDto);


    /**
     * 查询裁剪检验列表（不分页）
     *
     * @param queryInspectDto 查询裁剪检验dto
     * @return 裁剪检验列表
     */
    List<Inspect> queryList(InspectQueryDto queryInspectDto);


    /**
     * 分页查询裁剪检验列表
     *
     * @param queryInspectDto 查询裁剪检验dto
     * @return 裁剪检验列表
     */
    PageInfo<InspectViewDto> queryInspectPage(InspectQueryDto queryInspectDto);

    Boolean updateStatus(List<String> idList, Byte code);
}
