package com.cnatii.mom.crop.biz;

import com.cnatii.mom.crop.entity.MatingKittingProgress;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.MatingKittingProgressAddDto;
import com.cnatii.mom.common.crop.dto.modify.MatingKittingProgressModifyDto;
import com.cnatii.mom.common.crop.dto.query.MatingKittingProgressQueryDto;
import com.cnatii.mom.common.crop.dto.view.MatingKittingProgressViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 配套齐套进度记录表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-08-14
 */
public interface MatingKittingProgressBiz extends IService<MatingKittingProgress> {

    /**
     * 新增配套齐套进度记录表信息
     *
     * @param addMatingKittingProgressDto 新增配套齐套进度记录表信息
     * @return 新增配套齐套进度记录表信息
     */
    Boolean add(MatingKittingProgressAddDto addMatingKittingProgressDto);


    /**
     * 批量新增配套齐套进度记录表信息
     *
     * @param addMatingKittingProgressDtoList 批量新增配套齐套进度记录表信息
     * @return 批量新增配套齐套进度记录表信息
     */
    Boolean batchAdd(List<MatingKittingProgressAddDto> addMatingKittingProgressDtoList);


    /**
     * 更新配套齐套进度记录表信息
     *
     * @param modifyMatingKittingProgressDto 更新配套齐套进度记录表信息
     * @return 更新配套齐套进度记录表信息
     */
    Boolean update(MatingKittingProgressModifyDto modifyMatingKittingProgressDto);


    /**
     * 删除配套齐套进度记录表信息
     *
     * @param id 配套齐套进度记录表Id
     * @return 删除配套齐套进度记录表信息
     */
    Boolean delete(String id);


    /**
     * 根据配套齐套进度记录表ID查询配套齐套进度记录表信息
     *
     * @param id 配套齐套进度记录表ID
     * @return 根据配套齐套进度记录表ID查询配套齐套进度记录表信息
     */
    MatingKittingProgress queryById(String id);


    /**
     * 根据条件查询配套齐套进度记录表 信息
     *
     * @param queryMatingKittingProgressDto 查询配套齐套进度记录表dto
     * @return 配套齐套进度记录表 信息
     */
    MatingKittingProgress queryByModel(MatingKittingProgressQueryDto queryMatingKittingProgressDto);


    /**
     * 查询配套齐套进度记录表列表（不分页）
     *
     * @param queryMatingKittingProgressDto 查询配套齐套进度记录表dto
     * @return 配套齐套进度记录表列表
     */
    List<MatingKittingProgress> queryList(MatingKittingProgressQueryDto queryMatingKittingProgressDto);


    /**
     * 分页查询配套齐套进度记录表列表
     *
     * @param queryMatingKittingProgressDto 查询配套齐套进度记录表dto
     * @return 配套齐套进度记录表列表
     */
    PageInfo<MatingKittingProgressViewDto> queryMatingKittingProgressPage(MatingKittingProgressQueryDto queryMatingKittingProgressDto);

}
