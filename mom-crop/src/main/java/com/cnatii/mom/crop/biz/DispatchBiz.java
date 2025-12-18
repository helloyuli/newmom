package com.cnatii.mom.crop.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.CropDispatchAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropDispatchModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropDispatchQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropDispatchViewDto;
import com.cnatii.mom.crop.entity.Dispatch;
import com.cnatii.mom.crop.vo.output.DispatchListSummaryVo;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 裁片收发 服务类
 * </p>
 *
 * @author csy
 * @since 2023-10-31
 */
public interface DispatchBiz extends IService<Dispatch> {

    /**
     * 新增裁片收发信息
     *
     * @param addDispatchDto 新增裁片收发信息
     * @return 新增裁片收发信息
     */
    Boolean add(CropDispatchAddDto addDispatchDto);


    /**
     * 批量新增裁片收发信息
     *
     * @param addDispatchDtoList 批量新增裁片收发信息
     * @return 批量新增裁片收发信息
     */
    Boolean batchAdd(List<CropDispatchAddDto> addDispatchDtoList);


    /**
     * 更新裁片收发信息
     *
     * @param modifyDispatchDto 更新裁片收发信息
     * @return 更新裁片收发信息
     */
    Boolean update(CropDispatchModifyDto modifyDispatchDto);


    /**
     * 删除裁片收发信息
     *
     * @param id 裁片收发Id
     * @return 删除裁片收发信息
     */
    Boolean delete(String id);


    /**
     * 根据裁片收发ID查询裁片收发信息
     *
     * @param id 裁片收发ID
     * @return 根据裁片收发ID查询裁片收发信息
     */
    Dispatch queryById(String id);


    /**
     * 根据条件查询裁片收发 信息
     *
     * @param queryDispatchDto 查询裁片收发dto
     * @return 裁片收发 信息
     */
    Dispatch queryByModel(CropDispatchQueryDto queryDispatchDto);


    /**
     * 查询裁片收发列表（不分页）
     *
     * @param queryDispatchDto 查询裁片收发dto
     * @return 裁片收发列表
     */
    List<Dispatch> queryList(CropDispatchQueryDto queryDispatchDto);

    /**
     *  查询裁片收发汇总
     */
    DispatchListSummaryVo queryListSummary(CropDispatchQueryDto queryDispatchDto);


    /**
     * 分页查询裁片收发列表
     *
     * @param queryDispatchDto 查询裁片收发dto
     * @return 裁片收发列表
     */
    PageInfo<CropDispatchViewDto> queryDispatchPage(CropDispatchQueryDto queryDispatchDto);

    /**
     * 批量裁片回收
     *
     * @param modifyDtos
     * @return
     */
    Boolean batchUpdate(List<CropDispatchModifyDto> modifyDtos);
}
