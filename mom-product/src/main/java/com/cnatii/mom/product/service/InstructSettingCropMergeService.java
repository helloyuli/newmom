package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.modify.InstructSettingCropMergeModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructSettingCropMergeQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructSettingCropMergeViewDto;
import com.cnatii.mom.product.entity.InstructSettingCropMerge;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 工作指令单裁剪信息合并表 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-06-05
 */
public interface InstructSettingCropMergeService {

    /**
     * 分页查询工作指令单裁剪信息可合并表列表
     *
     * @param queryInstructSettingCropMergeDto 查询指令设置裁剪合并数据
     * @return {@link PageInfo }<{@link InstructSettingCropMergeViewDto }>
     * @author lifuhao
     * @date 2025/06/06 14:10:16
     */
    List<InstructSettingCropMerge> queryInformationThatCanBeMerged(InstructSettingCropMergeQueryDto queryInstructSettingCropMergeDto);

    /**
     * 合并提交
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2025/06/06 14:41:51
     */
    Boolean mergeCommit(InstructSettingCropMergeModifyDto modifyDto);
}
