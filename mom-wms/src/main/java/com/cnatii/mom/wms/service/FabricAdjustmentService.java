package com.cnatii.mom.wms.service;

import com.cnatii.mom.common.wms.dto.add.FabricAdjustmentAddDto;
import com.cnatii.mom.common.wms.dto.modify.FabricAdjustmentModifyDto;
import com.cnatii.mom.common.wms.dto.query.FabricAdjustmentQueryDto;
import com.cnatii.mom.common.wms.dto.view.FabricAdjustmentViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 面料调整单 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-10-14
 */
public interface FabricAdjustmentService {

    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/10/14 11:07:38
     */
    Boolean add(FabricAdjustmentAddDto addDto);
}
