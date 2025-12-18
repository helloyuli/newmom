package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.add.ModelAnalysisVersionAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisVersionModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisVersionQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisVersionViewDto;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 款式分析版本表 服务类
 * </p>
 *
 * @author zyj
 * @since 2025-08-20
 */
public interface ModelAnalysisVersionService {

    /**
     *  新增款式分析版本表
     *
     * @param addDto 新增dto
     * @return {@link Boolean }
     */
    Boolean createVersion(ModelAnalysisVersionAddDto addDto);

    /**
     *  修改款式分析版本表
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     */
    Boolean update(ModelAnalysisVersionModifyDto modifyDto);

    /**
     * 新增或更新款式分析版本表-报工提交提示
     * @param modifyDto
     * @return
     */
    ObjectNode createOrUpdateVersionPrompt(ModelAnalysisVersionModifyDto modifyDto);

    /**
     * 创建对应的制单工序版本
     *
     * @param versionAddDto 创建dto
     */
    void createMakingVersion(ModelAnalysisVersionAddDto versionAddDto);
}
