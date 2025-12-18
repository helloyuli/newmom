package com.cnatii.mom.crop.biz;

import com.cnatii.mom.crop.entity.QualityTestType;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.QualityTestTypeAddDto;
import com.cnatii.mom.common.crop.dto.modify.QualityTestTypeModifyDto;
import com.cnatii.mom.common.crop.dto.query.QualityTestTypeQueryDto;
import com.cnatii.mom.common.crop.dto.view.QualityTestTypeViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 质检分类 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-10-13
 */
public interface QualityTestTypeBiz extends IService<QualityTestType> {

    /**
     * 新增质检分类信息
     *
     * @param addQualityTestTypeDto 新增质检分类信息
     * @return 新增质检分类信息
     */
    Boolean add(QualityTestTypeAddDto addQualityTestTypeDto);


    /**
     * 批量新增质检分类信息
     *
     * @param addQualityTestTypeDtoList 批量新增质检分类信息
     * @return 批量新增质检分类信息
     */
    Boolean batchAdd(List<QualityTestTypeAddDto> addQualityTestTypeDtoList);


    /**
     * 更新质检分类信息
     *
     * @param modifyQualityTestTypeDto 更新质检分类信息
     * @return 更新质检分类信息
     */
    Boolean update(QualityTestTypeModifyDto modifyQualityTestTypeDto);


    /**
     * 删除质检分类信息
     *
     * @param id 质检分类Id
     * @return 删除质检分类信息
     */
    Boolean delete(String id);


    /**
     * 根据质检分类ID查询质检分类信息
     *
     * @param id 质检分类ID
     * @return 根据质检分类ID查询质检分类信息
     */
    QualityTestType queryById(String id);


    /**
     * 根据条件查询质检分类 信息
     *
     * @param queryQualityTestTypeDto 查询质检分类dto
     * @return 质检分类 信息
     */
    QualityTestType queryByModel(QualityTestTypeQueryDto queryQualityTestTypeDto);


    /**
     * 查询质检分类列表（不分页）
     *
     * @param queryQualityTestTypeDto 查询质检分类dto
     * @return 质检分类列表
     */
    List<QualityTestType> queryList(QualityTestTypeQueryDto queryQualityTestTypeDto);


    /**
     * 分页查询质检分类列表
     *
     * @param queryQualityTestTypeDto 查询质检分类dto
     * @return 质检分类列表
     */
    PageInfo<QualityTestTypeViewDto> queryQualityTestTypePage(QualityTestTypeQueryDto queryQualityTestTypeDto);

}
