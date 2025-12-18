package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.add.ModelComponentAddDto;
import com.cnatii.mom.common.product.dto.query.ModelComponentQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelComponentViewDto;
import com.cnatii.mom.product.vo.output.ModelComponentGetVo;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式基础信息-部件表 服务类
 * </p>
 *
 * @author leon
 * @since 2023-10-13
 */
public interface ModelComponentService {


    /**
     * 创建款式部件
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean createModelComponent(ModelComponentAddDto addDto);

    /**
     * 按照条件查询款式部件
     *
     * @param queryDto 查询dto
     * @return
     */
    List<ModelComponentViewDto> queryModelComponentVoList(ModelComponentQueryDto queryDto);

    PageInfo<ModelComponentViewDto> queryPage(ModelComponentQueryDto queryModelComponentDto);
}
