package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.hanger.entity.OutlineSum;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.OutlineSumAddDto;
import com.cnatii.mom.common.hanger.dto.modify.OutlineSumModifyDto;
import com.cnatii.mom.common.hanger.dto.query.OutlineSumQueryDto;
import com.cnatii.mom.common.hanger.dto.view.OutlineSumViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 线外报工统计表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-03-19
 */
public interface OutlineSumBiz extends IService<OutlineSum> {

    /**
     * 新增线外报工统计表信息
     *
     * @param addOutlineSumDto 新增线外报工统计表信息
     * @return 新增线外报工统计表信息
     */
    Boolean add(OutlineSumAddDto addOutlineSumDto);


    /**
     * 批量新增线外报工统计表信息
     *
     * @param addOutlineSumDtoList 批量新增线外报工统计表信息
     * @return 批量新增线外报工统计表信息
     */
    Boolean batchAdd(List<OutlineSumAddDto> addOutlineSumDtoList);


    /**
     * 更新线外报工统计表信息
     *
     * @param modifyOutlineSumDto 更新线外报工统计表信息
     * @return 更新线外报工统计表信息
     */
    Boolean update(OutlineSumModifyDto modifyOutlineSumDto);


    /**
     * 删除线外报工统计表信息
     *
     * @param id 线外报工统计表Id
     * @return 删除线外报工统计表信息
     */
    Boolean delete(String id);


    /**
     * 根据线外报工统计表ID查询线外报工统计表信息
     *
     * @param id 线外报工统计表ID
     * @return 根据线外报工统计表ID查询线外报工统计表信息
     */
    OutlineSum queryById(String id);


    /**
     * 根据条件查询线外报工统计表 信息
     *
     * @param queryOutlineSumDto 查询线外报工统计表dto
     * @return 线外报工统计表 信息
     */
    OutlineSum queryByModel(OutlineSumQueryDto queryOutlineSumDto);


    /**
     * 查询线外报工统计表列表（不分页）
     *
     * @param queryOutlineSumDto 查询线外报工统计表dto
     * @return 线外报工统计表列表
     */
    List<OutlineSum> queryList(OutlineSumQueryDto queryOutlineSumDto);


    /**
     * 分页查询线外报工统计表列表
     *
     * @param queryOutlineSumDto 查询线外报工统计表dto
     * @return 线外报工统计表列表
     */
    PageInfo<OutlineSumViewDto> queryOutlineSumPage(OutlineSumQueryDto queryOutlineSumDto);


    /**
     * 根据工序汇总报工数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OutlineSum }>
     */
    List<OutlineSum> querySumByProcess(OutlineSumQueryDto queryDto);
}
