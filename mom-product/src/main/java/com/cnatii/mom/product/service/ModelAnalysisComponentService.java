package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.add.ModelAnalysisComponentAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisComponentModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisComponentQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisComponentViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 款式工序法分析部件表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
public interface ModelAnalysisComponentService {


    /**
     * 分页查询款式工序分页部件数据
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link ModelAnalysisComponentViewDto}>
     */
    PageInfo<ModelAnalysisComponentViewDto> queryPage(ModelAnalysisComponentQueryDto queryDto);


    /**
     * 新增部件
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean addComponent(ModelAnalysisComponentAddDto addDto);


    /**
     * 删除款式工序分析部件
     *
     * @param id id
     * @return {@link Boolean}
     */
    Boolean removeComponent(String id);
}
