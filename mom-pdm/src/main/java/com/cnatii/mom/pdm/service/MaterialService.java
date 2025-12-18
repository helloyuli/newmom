package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.add.MaterialAddDto;
import com.cnatii.mom.common.pdm.dto.modify.MaterialModifyDto;
import com.cnatii.mom.common.pdm.dto.query.MaterialQueryDto;
import com.cnatii.mom.common.pdm.dto.view.MaterialViewDto;
import com.cnatii.mom.pdm.vo.output.MaterialGetVo;
import com.cnatii.mom.pdm.vo.query.MaterialQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * pdm物料档案 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-07-01
 */
public interface MaterialService {

    /**
     * 分页查询
     * @param queryMaterialVo
     * @return
     */
    RestResult<List<MaterialGetVo>> page(MaterialQueryVo queryMaterialVo);

    /**
     * 新增物料管理
     * @param addDto
     * @return
     */
    Boolean add(MaterialAddDto addDto);

    /**
     * 同安 获取物料管理列表
     * @param
     * @return
     */
    RestResult<List<MaterialGetVo>> taQueryPage(@Valid MaterialQueryVo queryMaterialVo);

}
