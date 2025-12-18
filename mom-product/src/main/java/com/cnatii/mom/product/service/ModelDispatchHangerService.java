package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.add.ModelDispatchHangerAddDto;
import com.cnatii.mom.common.product.dto.query.ModelDispatchHangerQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelDispatchHangerViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.product.vo.input.ModelDispatchBatchPostVo;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式信息-车缝派工 服务类
 * </p>
 *
 * @author LiYang
 * @since 2024-06-12
 */
public interface ModelDispatchHangerService {

    PageInfo<ModelViewDto> queryModelPage(ModelQueryDto queryModelDto);

    List<ModelDispatchHangerViewDto> queryDetail(ModelDispatchHangerQueryDto queryModelDispatchHangerDto);

    Boolean add(ModelDispatchBatchPostVo vo);


    /**
     * 查询已派工的记录
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelDispatchHangerViewDto }>
     */
    List<ModelDispatchHangerViewDto> queryArticleList(ModelDispatchHangerQueryDto queryDto);


    /**
     * 拷贝调度信息
     *
     * @param addDto 添加dto
     * @return {@link List }<{@link ModelDispatchHangerViewDto }>
     */
    List<ModelDispatchHangerViewDto> copyDispatchHanger(ModelDispatchHangerAddDto addDto);
}
