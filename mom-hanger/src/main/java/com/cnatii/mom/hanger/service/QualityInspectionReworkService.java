package com.cnatii.mom.hanger.service;

import com.cnatii.mom.common.hanger.dto.add.QualityInspectionReworkAddDto;
import com.cnatii.mom.common.hanger.dto.modify.QualityInspectionReworkModifyDto;
import com.cnatii.mom.common.hanger.dto.query.QualityInspectionReworkQueryDto;
import com.cnatii.mom.common.hanger.dto.view.QualityInspectionReworkViewDto;

import java.util.List;

/**
 * <p>
 * 线外质检返工表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-03-21
 */
public interface QualityInspectionReworkService {

    /**
     * 添加记录
     *
     * @param addDto 添加dto
     */
    void add(QualityInspectionReworkAddDto addDto);


    /**
     * 修改
     *
     * @param modifyDto 修改数据
     */
    void modify(QualityInspectionReworkModifyDto modifyDto);


    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link QualityInspectionReworkViewDto }>
     */
    List<QualityInspectionReworkViewDto> queryList(QualityInspectionReworkQueryDto queryDto);


    /**
     * 根据ID查询对应的质检返工详情
     *
     * @param id 本我
     * @return {@link QualityInspectionReworkViewDto }
     */
    QualityInspectionReworkViewDto queryById(String id);
}
