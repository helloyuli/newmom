package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.pdm.dto.add.MaterialPickingDetailAddDto;
import com.cnatii.mom.common.pdm.dto.modify.MaterialPickingDetailModifyDto;
import com.cnatii.mom.common.pdm.dto.query.MaterialPickingDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.view.MaterialPickingDetailViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 物料领料明细 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-07-01
 */
public interface MaterialPickingDetailService {

    Boolean add(MaterialPickingDetailAddDto addDto);
}
