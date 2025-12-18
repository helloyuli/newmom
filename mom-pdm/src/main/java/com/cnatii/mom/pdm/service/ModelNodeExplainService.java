package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.add.ModelNodeExplainAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelNodeExplainModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelNodeExplainQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelNodeExplainViewDto;
import com.cnatii.mom.pdm.vo.input.ModelNodeExplainSaveVo;
import com.cnatii.mom.pdm.vo.output.ModelNodeExplainGetVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 款式节点说明 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface ModelNodeExplainService {

    /**
     * 保存款式节点说明
     * @param saveVo
     * @return
     */
    Boolean saveNode(ModelNodeExplainSaveVo saveVo);

    /**
     * 查询设计说明优化
     * @param queryModelNodeExplainDto
     * @return
     */
    RestResult<List<ObjectNode>> queryNodeExplainListByModelId(ModelNodeExplainQueryDto queryModelNodeExplainDto);
}
