package com.cnatii.mom.pdm.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingProgressQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingProgressViewDto;
import com.cnatii.mom.pdm.entity.SampleClothingProgress;
import com.github.pagehelper.PageInfo;

/**
 * <p>
 * 样衣核算成本 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-10-16
 */
public interface SampleClothingProgressBiz extends IService<SampleClothingProgress> {

    /**
     * 分页查询样衣进度
     *
     * @param queryVo 查询条件
     * @return 分页结果
     */
    PageInfo<SampleClothingProgressViewDto> queryPageList(SampleClothingProgressQueryDto queryVo);

    /**
     * 根据条件查询样衣进度记录
     *
     * @param progress 查询条件
     * @return 样衣进度记录
     */
    SampleClothingProgress queryByModel(SampleClothingProgress progress);

}
