package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.hanger.entity.Dispatch;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.DispatchAddDto;
import com.cnatii.mom.common.hanger.dto.modify.DispatchModifyDto;
import com.cnatii.mom.common.hanger.dto.query.DispatchQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 派工主表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
public interface DispatchBiz extends IService<Dispatch> {

    /**
     * 新增派工主表信息
     *
     * @param addDispatchDto 新增派工主表信息
     * @return 新增派工主表信息
     */
    Boolean add(DispatchAddDto addDispatchDto);


    /**
     * 批量新增派工主表信息
     *
     * @param addDispatchDtoList 批量新增派工主表信息
     * @return 批量新增派工主表信息
     */
    Boolean batchAdd(List<DispatchAddDto> addDispatchDtoList);


    /**
     * 更新派工主表信息
     *
     * @param modifyDispatchDto 更新派工主表信息
     * @return 更新派工主表信息
     */
    Boolean update(DispatchModifyDto modifyDispatchDto);


    /**
     * 删除派工主表信息
     *
     * @param id 派工主表Id
     * @return 删除派工主表信息
     */
    Boolean delete(String id);


    /**
     * 根据派工主表ID查询派工主表信息
     *
     * @param id 派工主表ID
     * @return 根据派工主表ID查询派工主表信息
     */
    Dispatch queryById(String id);


    /**
     * 根据条件查询派工主表 信息
     *
     * @param queryDispatchDto 查询派工主表dto
     * @return 派工主表 信息
     */
    Dispatch queryByModel(DispatchQueryDto queryDispatchDto);


    /**
     * 查询派工主表列表（不分页）
     *
     * @param queryDispatchDto 查询派工主表dto
     * @return 派工主表列表
     */
    List<Dispatch> queryList(DispatchQueryDto queryDispatchDto);


    /**
     * 分页查询派工主表列表
     *
     * @param queryDispatchDto 查询派工主表dto
     * @return 派工主表列表
     */
    PageInfo<DispatchViewDto> queryDispatchPage(DispatchQueryDto queryDispatchDto);


    /**
     * 查询报工列表界面
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link DispatchViewDto }>
     */
    PageInfo<DispatchViewDto> queryReportPage(DispatchQueryDto queryDto);


    /**
     * 查询报工列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link DispatchViewDto }>
     */
    List<DispatchViewDto> queryReportList(DispatchQueryDto queryDto);
}
