package com.cnatii.mom.crop.service;

import com.cnatii.mom.common.crop.dto.add.QualityTestProjectAddDto;
import com.cnatii.mom.common.crop.dto.modify.QualityTestProjectModifyDto;
import com.cnatii.mom.common.crop.dto.query.QualityTestProjectQueryDto;
import com.cnatii.mom.crop.entity.QualityTestProject;

import java.util.List;

/**
 * <p>
 * 检验项目 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-10-13
 */
public interface QualityTestProjectService {


    /**
     * 新增质检项
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean createTestProject(QualityTestProjectAddDto addDto);


    /**
     * 修改质检项
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean updateTestProject(QualityTestProjectModifyDto modifyDto);

    /**
     * 查询质检项列表
     *
     * @param queryDto 查询dto
     * @return {@link List<QualityTestProject>}
     */
    List<QualityTestProject> queryClothingCheckList(QualityTestProjectQueryDto queryDto);
}
