package com.cnatii.mom.crop.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.QualityTestProjectAddDto;
import com.cnatii.mom.common.crop.dto.modify.QualityTestProjectModifyDto;
import com.cnatii.mom.common.crop.dto.query.QualityTestProjectQueryDto;
import com.cnatii.mom.common.crop.dto.view.QualityTestProjectViewDto;
import com.cnatii.mom.crop.entity.QualityTestProject;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 检验项目 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-10-13
 */
public interface QualityTestProjectBiz extends IService<QualityTestProject> {

    /**
     * 新增检验项目信息
     *
     * @param addQualityTestProjectDto 新增检验项目信息
     * @return 新增检验项目信息
     */
    Boolean add(QualityTestProjectAddDto addQualityTestProjectDto);


    /**
     * 批量新增检验项目信息
     *
     * @param addQualityTestProjectDtoList 批量新增检验项目信息
     * @return 批量新增检验项目信息
     */
    Boolean batchAdd(List<QualityTestProjectAddDto> addQualityTestProjectDtoList);


    /**
     * 更新检验项目信息
     *
     * @param modifyQualityTestProjectDto 更新检验项目信息
     * @return 更新检验项目信息
     */
    Boolean update(QualityTestProjectModifyDto modifyQualityTestProjectDto);


    /**
     * 删除检验项目信息
     *
     * @param id 检验项目Id
     * @return 删除检验项目信息
     */
    Boolean delete(String id);


    /**
     * 根据检验项目ID查询检验项目信息
     *
     * @param id 检验项目ID
     * @return 根据检验项目ID查询检验项目信息
     */
    QualityTestProject queryById(String id);


    /**
     * 根据条件查询检验项目 信息
     *
     * @param queryQualityTestProjectDto 查询检验项目dto
     * @return 检验项目 信息
     */
    QualityTestProject queryByModel(QualityTestProjectQueryDto queryQualityTestProjectDto);


    /**
     * 查询检验项目列表（不分页）
     *
     * @param queryQualityTestProjectDto 查询检验项目dto
     * @return 检验项目列表
     */
    List<QualityTestProject> queryList(QualityTestProjectQueryDto queryQualityTestProjectDto);


    /**
     * 分页查询检验项目列表
     *
     * @param queryQualityTestProjectDto 查询检验项目dto
     * @return 检验项目列表
     */
    PageInfo<QualityTestProjectViewDto> queryQualityTestProjectPage(QualityTestProjectQueryDto queryQualityTestProjectDto);


    /**
     * 根据类型代码查询质检信息列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link QualityTestProjectViewDto }>
     */
    List<QualityTestProjectViewDto> queryListByCode(QualityTestProjectQueryDto queryDto);
}
