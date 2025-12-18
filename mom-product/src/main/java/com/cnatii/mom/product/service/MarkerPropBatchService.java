package com.cnatii.mom.product.service;


import com.cnatii.mom.common.product.dto.add.MarkerPropBatchAddDto;
import com.cnatii.mom.common.product.dto.modify.MarkerPropBatchModifyDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropBatchQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropBatchViewDto;
import com.cnatii.mom.product.vo.output.MarkerPropBatchGetVoNew;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 唛架配比批次表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-25
 */
public interface MarkerPropBatchService {


    /**
     * 新增唛架批次
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean addBatch(MarkerPropBatchAddDto addDto);


    /**
     * 更新批次
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean updateBatch(MarkerPropBatchModifyDto modifyDto);

    /**
     * 删除唛架批次
     *
     * @param id id
     * @return {@link Boolean}
     */
    Boolean deleteBatch(String id);


    /**
     * 列表查询唛架批次
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link MarkerPropBatchViewDto}>
     */
    List<MarkerPropBatchViewDto> queryList(MarkerPropBatchQueryDto queryDto);


    List<MarkerPropBatchGetVoNew> queryListV1(MarkerPropBatchQueryDto queryMarkerPropBatchDto);

    /**
     * 分页查询唛架批次数据
     * @param queryMarkerPropBatchDto
     * @return
     */
    PageInfo<MarkerPropBatchViewDto> queryMarkerPropBatchPage(MarkerPropBatchQueryDto queryMarkerPropBatchDto);

    /**
     * 查询主身布种为A的唛架批次
     * @param queryMarkerPropBatchDto
     * @return 返回列表
     */
    List<MarkerPropBatchViewDto> queryBatchAndMainPartCodeList(MarkerPropBatchQueryDto queryMarkerPropBatchDto);
}
