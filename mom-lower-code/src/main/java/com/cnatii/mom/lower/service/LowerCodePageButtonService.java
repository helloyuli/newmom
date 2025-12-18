package com.cnatii.mom.lower.service;

import com.cnatii.mom.common.lower.dto.query.LowerCodePageButtonQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodePageButtonViewDto;

import java.util.List;

/**
 * <p>
 * 页面按钮表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
public interface LowerCodePageButtonService {


    /**
     * 查询按钮列表，并进行数据整理
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link LowerCodePageButtonViewDto}>
     */
    List<LowerCodePageButtonViewDto> queryButtonList(LowerCodePageButtonQueryDto queryDto);

}
