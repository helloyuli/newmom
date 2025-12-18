package com.cnatii.mom.hanger.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.QualityCheckBadAddDto;
import com.cnatii.mom.common.hanger.dto.query.QualityCheckBadQueryDto;
import com.cnatii.mom.common.hanger.dto.view.QualityCheckBadViewDto;
import com.cnatii.mom.hanger.entity.QualityCheckBad;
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
public interface QualityCheckBadBiz extends IService<QualityCheckBad> {

    /**
     * 新增信息
     *
     * @param addQualityCheckBadDto 新增信息
     * @return 新增信息
     */
    Boolean add(QualityCheckBadAddDto addQualityCheckBadDto);


    /**
     * 批量新增信息
     *
     * @param addQualityCheckBadDtoList 批量新增信息
     * @return 批量新增信息
     */
    Boolean batchAdd(List<QualityCheckBadAddDto> addQualityCheckBadDtoList);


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
    QualityCheckBad queryById(String id);


    /**
     * 根据条件查询 信息
     *
     * @param queryQualityCheckBadDto 查询dto
     * @return 信息
     */
    QualityCheckBad queryByModel(QualityCheckBadQueryDto queryQualityCheckBadDto);


    /**
     * 查询列表（不分页）
     *
     * @param queryQualityCheckBadDto 查询dto
     * @return 列表
     */
    List<QualityCheckBad> queryList(QualityCheckBadQueryDto queryQualityCheckBadDto);


    /**
     * 分页查询列表
     *
     * @param queryQualityCheckBadDto 查询dto
     * @return 列表
     */
    PageInfo<QualityCheckBadViewDto> queryQualityCheckBadPage(QualityCheckBadQueryDto queryQualityCheckBadDto);

}
