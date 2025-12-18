package com.cnatii.mom.crop.service;

import com.cnatii.mom.common.crop.dto.add.QualityTestTypeAddDto;
import com.cnatii.mom.common.crop.dto.modify.QualityTestTypeModifyDto;
import com.cnatii.mom.common.crop.dto.query.QualityTestTypeQueryDto;
import com.cnatii.mom.crop.entity.QualityTestType;

import java.util.List;

/**
 * <p>
 * 质检分类 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-10-13
 */
public interface QualityTestTypeService {


    /**
     * 创建质检分类
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean createQualityTestType(QualityTestTypeAddDto addDto);


    /**
     * 更新质检分类
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean updateQualityTestType(QualityTestTypeModifyDto modifyDto);

    List<QualityTestType> queryList(QualityTestTypeQueryDto queryQualityTestTypeDto);
}
