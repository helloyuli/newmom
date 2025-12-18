package com.cnatii.mom.hanger.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.QualityProjectAddDto;
import com.cnatii.mom.common.hanger.dto.modify.QualityProjectModifyDto;
import com.cnatii.mom.common.hanger.dto.query.QualityProjectQueryDto;
import com.cnatii.mom.common.hanger.dto.view.QualityProjectViewDto;
import com.cnatii.mom.hanger.entity.QualityProject;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 吊挂检验项目 服务类
 * </p>
 *
 * @author liyang
 * @since 2024-04-28
 */
public interface QualityProjectBiz extends IService<QualityProject> {

    /**
     * 新增吊挂检验项目信息
     *
     * @param addQualityProjectDto 新增吊挂检验项目信息
     * @return 新增吊挂检验项目信息
     */
    Boolean add(QualityProjectAddDto addQualityProjectDto);


    /**
     * 批量新增吊挂检验项目信息
     *
     * @param addQualityProjectDtoList 批量新增吊挂检验项目信息
     * @return 批量新增吊挂检验项目信息
     */
    Boolean batchAdd(List<QualityProjectAddDto> addQualityProjectDtoList);


    /**
     * 更新吊挂检验项目信息
     *
     * @param modifyQualityProjectDto 更新吊挂检验项目信息
     * @return 更新吊挂检验项目信息
     */
    Boolean update(QualityProjectModifyDto modifyQualityProjectDto);


    /**
     * 删除吊挂检验项目信息
     *
     * @param id 吊挂检验项目Id
     * @return 删除吊挂检验项目信息
     */
    Boolean delete(String id);


    /**
     * 根据吊挂检验项目ID查询吊挂检验项目信息
     *
     * @param id 吊挂检验项目ID
     * @return 根据吊挂检验项目ID查询吊挂检验项目信息
     */
    QualityProject queryById(String id);


    /**
     * 根据条件查询吊挂检验项目 信息
     *
     * @param queryQualityProjectDto 查询吊挂检验项目dto
     * @return 吊挂检验项目 信息
     */
    QualityProject queryByModel(QualityProjectQueryDto queryQualityProjectDto);


    /**
     * 查询吊挂检验项目列表（不分页）
     *
     * @param queryQualityProjectDto 查询吊挂检验项目dto
     * @return 吊挂检验项目列表
     */
    List<QualityProject> queryList(QualityProjectQueryDto queryQualityProjectDto);


    /**
     * 分页查询吊挂检验项目列表
     *
     * @param queryQualityProjectDto 查询吊挂检验项目dto
     * @return 吊挂检验项目列表
     */
    PageInfo<QualityProjectViewDto> queryQualityProjectPage(QualityProjectQueryDto queryQualityProjectDto);

}
