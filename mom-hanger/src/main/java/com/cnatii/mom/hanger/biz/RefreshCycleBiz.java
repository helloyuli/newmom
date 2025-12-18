package com.cnatii.mom.hanger.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.RefreshCycleAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RefreshCycleModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RefreshCycleQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RefreshCycleViewDto;
import com.cnatii.mom.hanger.entity.RefreshCycle;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 衣架周期检测表 服务类
 * </p>
 *
 * @author csy
 * @since 2024-01-15
 */
public interface RefreshCycleBiz extends IService<RefreshCycle> {

    /**
     * 新增衣架周期检测表信息
     *
     * @param addRefreshCycleDto 新增衣架周期检测表信息
     * @return 新增衣架周期检测表信息
     */
    Boolean add(RefreshCycleAddDto addRefreshCycleDto);


    /**
     * 批量新增衣架周期检测表信息
     *
     * @param addRefreshCycleDtoList 批量新增衣架周期检测表信息
     * @return 批量新增衣架周期检测表信息
     */
    Boolean batchAdd(List<RefreshCycleAddDto> addRefreshCycleDtoList);


    /**
     * 更新衣架周期检测表信息
     *
     * @param modifyRefreshCycleDto 更新衣架周期检测表信息
     * @return 更新衣架周期检测表信息
     */
    Boolean update(RefreshCycleModifyDto modifyRefreshCycleDto);


    /**
     * 删除衣架周期检测表信息
     *
     * @param id 衣架周期检测表Id
     * @return 删除衣架周期检测表信息
     */
    Boolean delete(String id);


    /**
     * 根据衣架周期检测表ID查询衣架周期检测表信息
     *
     * @param id 衣架周期检测表ID
     * @return 根据衣架周期检测表ID查询衣架周期检测表信息
     */
    RefreshCycle queryById(String id);


    /**
     * 根据条件查询衣架周期检测表 信息
     *
     * @param queryRefreshCycleDto 查询衣架周期检测表dto
     * @return 衣架周期检测表 信息
     */
    RefreshCycle queryByModel(RefreshCycleQueryDto queryRefreshCycleDto);


    /**
     * 查询衣架周期检测表列表（不分页）
     *
     * @param queryRefreshCycleDto 查询衣架周期检测表dto
     * @return 衣架周期检测表列表
     */
    List<RefreshCycle> queryList(RefreshCycleQueryDto queryRefreshCycleDto);


    /**
     * 分页查询衣架周期检测表列表
     *
     * @param queryRefreshCycleDto 查询衣架周期检测表dto
     * @return 衣架周期检测表列表
     */
    PageInfo<RefreshCycleViewDto> queryRefreshCyclePage(RefreshCycleQueryDto queryRefreshCycleDto);
}
