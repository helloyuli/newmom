package com.cnatii.mom.hanger.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.QualityCheckAddDto;
import com.cnatii.mom.common.hanger.dto.modify.QualityCheckModifyDto;
import com.cnatii.mom.common.hanger.dto.query.QualityCheckQueryDto;
import com.cnatii.mom.common.hanger.dto.view.QualityCheckViewDto;
import com.cnatii.mom.hanger.entity.QualityCheck;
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
public interface QualityCheckBiz extends IService<QualityCheck> {

    /**
     * 新增信息
     *
     * @param addQualityCheckDto 新增信息
     * @return 新增信息
     */
    QualityCheck add(QualityCheckAddDto addQualityCheckDto);


    /**
     * 批量新增信息
     *
     * @param addQualityCheckDtoList 批量新增信息
     * @return 批量新增信息
     */
    Boolean batchAdd(List<QualityCheckAddDto> addQualityCheckDtoList);


    /**
     * 更新信息
     *
     * @param modifyQualityCheckDto 更新信息
     * @return 更新信息
     */
    Boolean update(QualityCheckModifyDto modifyQualityCheckDto);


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
    QualityCheck queryById(String id);


    /**
     * 根据条件查询 信息
     *
     * @param queryQualityCheckDto 查询dto
     * @return 信息
     */
    QualityCheck queryByModel(QualityCheckQueryDto queryQualityCheckDto);


    /**
     * 查询列表（不分页）
     *
     * @param queryQualityCheckDto 查询dto
     * @return 列表
     */
    List<QualityCheck> queryList(QualityCheckQueryDto queryQualityCheckDto);


    /**
     * 分页查询列表
     *
     * @param queryQualityCheckDto 查询dto
     * @return 列表
     */
    PageInfo<QualityCheckViewDto> queryQualityCheckPage(QualityCheckQueryDto queryQualityCheckDto);

}
