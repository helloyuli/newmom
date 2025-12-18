package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.ModelConfirm;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.ModelConfirmAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelConfirmModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelConfirmQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelConfirmViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式确认状态 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-27
 */
public interface ModelConfirmBiz extends IService<ModelConfirm> {

    /**
     * 新增款式确认状态信息
     *
     * @param addModelConfirmDto 新增款式确认状态信息
     * @return 新增款式确认状态信息
     */
    Boolean add(ModelConfirmAddDto addModelConfirmDto);


    /**
     * 批量新增款式确认状态信息
     *
     * @param addModelConfirmDtoList 批量新增款式确认状态信息
     * @return 批量新增款式确认状态信息
     */
    Boolean batchAdd(List<ModelConfirmAddDto> addModelConfirmDtoList);


    /**
     * 更新款式确认状态信息
     *
     * @param modifyModelConfirmDto 更新款式确认状态信息
     * @return 更新款式确认状态信息
     */
    Boolean update(ModelConfirmModifyDto modifyModelConfirmDto);


    /**
     * 删除款式确认状态信息
     *
     * @param id 款式确认状态Id
     * @return 删除款式确认状态信息
     */
    Boolean delete(String id);


    /**
     * 根据款式确认状态ID查询款式确认状态信息
     *
     * @param id 款式确认状态ID
     * @return 根据款式确认状态ID查询款式确认状态信息
     */
    ModelConfirm queryById(String id);


    /**
     * 根据条件查询款式确认状态 信息
     *
     * @param queryModelConfirmDto 查询款式确认状态dto
     * @return 款式确认状态 信息
     */
    ModelConfirm queryByModel(ModelConfirmQueryDto queryModelConfirmDto);


    /**
     * 查询款式确认状态列表（不分页）
     *
     * @param queryModelConfirmDto 查询款式确认状态dto
     * @return 款式确认状态列表
     */
    List<ModelConfirm> queryList(ModelConfirmQueryDto queryModelConfirmDto);


    /**
     * 分页查询款式确认状态列表
     *
     * @param queryModelConfirmDto 查询款式确认状态dto
     * @return 款式确认状态列表
     */
    PageInfo<ModelConfirmViewDto> queryModelConfirmPage(ModelConfirmQueryDto queryModelConfirmDto);

}
