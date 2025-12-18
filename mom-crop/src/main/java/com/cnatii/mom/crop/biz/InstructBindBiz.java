package com.cnatii.mom.crop.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.InstructBindAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructBindModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructBindQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructBindViewDto;
import com.cnatii.mom.crop.entity.InstructBind;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 裁剪拉布菲票B布种绑定记录 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-12-11
 */
public interface InstructBindBiz extends IService<InstructBind> {

    /**
     * 新增裁剪拉布菲票B布种绑定记录信息
     *
     * @param addInstructBindDto 新增裁剪拉布菲票B布种绑定记录信息
     * @return 新增裁剪拉布菲票B布种绑定记录信息
     */
    Boolean add(InstructBindAddDto addInstructBindDto);


    /**
     * 批量新增裁剪拉布菲票B布种绑定记录信息
     *
     * @param addInstructBindDtoList 批量新增裁剪拉布菲票B布种绑定记录信息
     * @return 批量新增裁剪拉布菲票B布种绑定记录信息
     */
    Boolean batchAdd(List<InstructBindAddDto> addInstructBindDtoList);


    /**
     * 更新裁剪拉布菲票B布种绑定记录信息
     *
     * @param modifyInstructBindDto 更新裁剪拉布菲票B布种绑定记录信息
     * @return 更新裁剪拉布菲票B布种绑定记录信息
     */
    Boolean update(InstructBindModifyDto modifyInstructBindDto);


    /**
     * 删除裁剪拉布菲票B布种绑定记录信息
     *
     * @param id 裁剪拉布菲票B布种绑定记录Id
     * @return 删除裁剪拉布菲票B布种绑定记录信息
     */
    Boolean delete(String id);


    /**
     * 根据裁剪拉布菲票B布种绑定记录ID查询裁剪拉布菲票B布种绑定记录信息
     *
     * @param id 裁剪拉布菲票B布种绑定记录ID
     * @return 根据裁剪拉布菲票B布种绑定记录ID查询裁剪拉布菲票B布种绑定记录信息
     */
    InstructBind queryById(String id);


    /**
     * 根据条件查询裁剪拉布菲票B布种绑定记录 信息
     *
     * @param queryInstructBindDto 查询裁剪拉布菲票B布种绑定记录dto
     * @return 裁剪拉布菲票B布种绑定记录 信息
     */
    InstructBind queryByModel(InstructBindQueryDto queryInstructBindDto);


    /**
     * 查询裁剪拉布菲票B布种绑定记录列表（不分页）
     *
     * @param queryInstructBindDto 查询裁剪拉布菲票B布种绑定记录dto
     * @return 裁剪拉布菲票B布种绑定记录列表
     */
    List<InstructBind> queryList(InstructBindQueryDto queryInstructBindDto);


    /**
     * 分页查询裁剪拉布菲票B布种绑定记录列表
     *
     * @param queryInstructBindDto 查询裁剪拉布菲票B布种绑定记录dto
     * @return 裁剪拉布菲票B布种绑定记录列表
     */
    PageInfo<InstructBindViewDto> queryInstructBindPage(InstructBindQueryDto queryInstructBindDto);

}
