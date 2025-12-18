package com.cnatii.mom.hanger.service;

import com.cnatii.mom.common.hanger.dto.add.SizeRecordAddDto;
import com.cnatii.mom.common.hanger.dto.query.SizeRecordQueryDto;
import com.cnatii.mom.common.hanger.dto.view.SizeRecordViewDto;

import java.util.List;

/**
 * <p>
 * 线外质检尺码记录表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-03-21
 */
public interface SizeRecordService {

    /**
     * 添加记录
     *
     * @param addDto 添加dto
     */
    void add(SizeRecordAddDto addDto);


    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link SizeRecordViewDto }>
     */
    List<SizeRecordViewDto> queryList(SizeRecordQueryDto queryDto);
}
