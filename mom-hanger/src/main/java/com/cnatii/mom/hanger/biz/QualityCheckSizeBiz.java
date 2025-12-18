package com.cnatii.mom.hanger.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.QualityCheckSizeAddDto;
import com.cnatii.mom.common.hanger.dto.query.QualityCheckSizeQueryDto;
import com.cnatii.mom.common.hanger.dto.view.QualityCheckSizeViewDto;
import com.cnatii.mom.hanger.entity.QualityCheckSize;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-17
 */
public interface QualityCheckSizeBiz extends IService<QualityCheckSize> {

    /**
     * 新增信息
     *
     * @param addQualityCheckSizeDto 新增信息
     * @return 新增信息
     */
    Boolean add(QualityCheckSizeAddDto addQualityCheckSizeDto);


    /**
     * 批量新增信息
     *
     * @param addQualityCheckSizeDtoList 批量新增信息
     * @return 批量新增信息
     */
    Boolean batchAdd(List<QualityCheckSizeAddDto> addQualityCheckSizeDtoList);


    /**
     * 删除信息
     *
     * @param id Id
     * @return 删除信息
     */
    Boolean delete(String id);


    /**
     * 根据ID查询信息
     *
     * @param id ID
     * @return 根据ID查询信息
     */
    QualityCheckSize queryById(String id);


    /**
     * 根据条件查询 信息
     *
     * @param queryQualityCheckSizeDto 查询dto
     * @return 信息
     */
    QualityCheckSize queryByModel(QualityCheckSizeQueryDto queryQualityCheckSizeDto);


    /**
     * 查询列表（不分页）
     *
     * @param queryQualityCheckSizeDto 查询dto
     * @return 列表
     */
    List<QualityCheckSize> queryList(QualityCheckSizeQueryDto queryQualityCheckSizeDto);


    /**
     * 分页查询列表
     *
     * @param queryQualityCheckSizeDto 查询dto
     * @return 列表
     */
    PageInfo<QualityCheckSizeViewDto> queryQualityCheckSizePage(QualityCheckSizeQueryDto queryQualityCheckSizeDto);

}
