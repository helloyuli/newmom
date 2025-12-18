package com.cnatii.mom.crop.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.OnePieceFlowAddDto;
import com.cnatii.mom.common.crop.dto.modify.OnePieceFlowModifyDto;
import com.cnatii.mom.common.crop.dto.query.OnePieceFlowQueryDto;
import com.cnatii.mom.common.crop.dto.view.OnePieceFlowViewDto;
import com.cnatii.mom.crop.entity.OnePieceFlow;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 单件流 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-10-17
 */
public interface OnePieceFlowBiz extends IService<OnePieceFlow> {

    /**
     * 新增单件流信息
     *
     * @param addOnePieceFlowDto 新增单件流信息
     * @return 新增单件流信息
     */
    Boolean add(OnePieceFlowAddDto addOnePieceFlowDto);


    /**
     * 批量新增单件流信息
     *
     * @param addOnePieceFlowDtoList 批量新增单件流信息
     * @return 批量新增单件流信息
     */
    Boolean batchAdd(List<OnePieceFlowAddDto> addOnePieceFlowDtoList);


    /**
     * 更新单件流信息
     *
     * @param modifyOnePieceFlowDto 更新单件流信息
     * @return 更新单件流信息
     */
    Boolean update(OnePieceFlowModifyDto modifyOnePieceFlowDto);


    /**
     * 删除单件流信息
     *
     * @param id 单件流Id
     * @return 删除单件流信息
     */
    Boolean delete(String id);


    /**
     * 根据单件流ID查询单件流信息
     *
     * @param id 单件流ID
     * @return 根据单件流ID查询单件流信息
     */
    OnePieceFlow queryById(String id);


    /**
     * 根据条件查询单件流 信息
     *
     * @param queryOnePieceFlowDto 查询单件流dto
     * @return 单件流 信息
     */
    OnePieceFlow queryByModel(OnePieceFlowQueryDto queryOnePieceFlowDto);


    /**
     * 查询单件流列表（不分页）
     *
     * @param queryOnePieceFlowDto 查询单件流dto
     * @return 单件流列表
     */
    List<OnePieceFlow> queryList(OnePieceFlowQueryDto queryOnePieceFlowDto);


    /**
     * 分页查询单件流列表
     *
     * @param queryOnePieceFlowDto 查询单件流dto
     * @return 单件流列表
     */
    PageInfo<OnePieceFlowViewDto> queryOnePieceFlowPage(OnePieceFlowQueryDto queryOnePieceFlowDto);

}
