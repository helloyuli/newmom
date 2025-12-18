package com.cnatii.mom.crop.service;

import com.cnatii.mom.common.crop.dto.query.ClassMeteQueryDto;
import com.cnatii.mom.common.crop.dto.view.ClassMeteViewDto;
import com.cnatii.mom.crop.vo.input.ClassMeteBatchPostVo;
import com.github.pagehelper.PageInfo;

/**
 * <p>
 * 裁剪班组分配 服务类
 * </p>
 *
 * @author leon
 * @since 2023-10-12
 */

public interface ClassMeteService {

    Boolean batchMete(ClassMeteBatchPostVo vo);

    /**
     * 分页查询裁剪班组分配列表
     *
     * @param queryDto 查询裁剪班组分配dto
     * @return 裁剪班组分配列表
     */
    PageInfo<ClassMeteViewDto> queryClassMetePage(ClassMeteQueryDto queryDto);

}
