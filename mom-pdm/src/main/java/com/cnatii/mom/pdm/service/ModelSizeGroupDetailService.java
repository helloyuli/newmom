package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.pdm.dto.query.ModelSizeGroupDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSizeGroupDetailViewDto;
import com.cnatii.mom.pdm.vo.output.ModelSizeGroupDetailVo;

import java.util.List;

/**
 * <p>
 * 款式尺寸详情表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface ModelSizeGroupDetailService {

    /**
     * 批量删除
     *
     * @param idList id列表
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2025/03/05 11:05:13
     */
    Boolean batchDelete(List<String> idList);

    /**
     * 查询款式尺寸详情表列表（不分页）
     *
     * @param queryModelSizeGroupDetailDto 查询款式尺寸详情表dto
     * @return 款式尺寸详情表列表
     */
    List<ModelSizeGroupDetailViewDto> queryList(ModelSizeGroupDetailQueryDto queryModelSizeGroupDetailDto);

    /**
     * 查询款式尺寸详情表列表（不分页）
     *
     * @param queryModelSizeGroupDetailVo 查询款式尺寸详情表vo
     * @return 款式尺寸详情表列表
     */
    List<ModelSizeGroupDetailVo> queryDetailList(ModelSizeGroupDetailQueryDto queryModelSizeGroupDetailVo);
}
