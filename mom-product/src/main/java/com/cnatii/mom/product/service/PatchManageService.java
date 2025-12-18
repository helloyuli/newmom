package com.cnatii.mom.product.service;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.add.PatchManageAddDto;
import com.cnatii.mom.common.product.dto.modify.PatchManageModifyDto;
import com.cnatii.mom.common.product.dto.query.PatchManageQueryDto;
import com.cnatii.mom.common.product.dto.view.PatchManageViewDto;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 补片管理表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-09-13
 */
public interface PatchManageService {

    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/13 19:51:29
     */
    Boolean add(PatchManageAddDto addDto);

    /**
     * 更新
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/13 20:21:15
     */
    Boolean update(PatchManageModifyDto modifyDto);

    /**
     * 查询补片管理页面
     *
     * @param queryPatchManageDto 查询补片管理dto
     * @return {@link PageInfo }<{@link PatchManageViewDto }>
     * @author lifuhao
     * @date 2024/09/13 20:34:34
     */
    RestResult<ObjectNode> queryPatchManagePage(PatchManageQueryDto queryPatchManageDto);

    /**
     * 查询补片管理动态表标题
     *
     * @return {@link Object }
     * @author lifuhao
     * @date 2024/09/13 21:24:14
     */
    RestResult<ObjectNode> queryPatchManageTableTitle();
}
