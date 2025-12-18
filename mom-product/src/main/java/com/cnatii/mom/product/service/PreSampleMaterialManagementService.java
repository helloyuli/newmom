package com.cnatii.mom.product.service;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.product.dto.add.PreSampleMaterialManagementAddDto;
import com.cnatii.mom.common.product.dto.modify.PreSampleMaterialManagementModifyDto;
import com.cnatii.mom.common.product.dto.query.PreSampleMaterialManagementQueryDto;
import com.cnatii.mom.common.product.dto.view.PreSampleMaterialManagementViewDto;
import com.cnatii.mom.product.vo.output.TableUpdateColumnLogGetVo;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 封样物料管理 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
public interface PreSampleMaterialManagementService {

    /**
     * 分页查询封样物料管理列表
     * @param queryPreSampleMaterialManagementDto
     * @return
     */
    PageInfo<PreSampleMaterialManagementViewDto> queryPreSampleMaterialManagementPage(PreSampleMaterialManagementQueryDto queryPreSampleMaterialManagementDto);

    /**
     * 更新封样物料管理
     * @param updateJSON
     * @return
     */
    Boolean update(JSONObject updateJSON);

    /**
     * 查询物料字段更改记录
     * @param materialManagementDto
     * @return
     */
    List<TableUpdateColumnLogGetVo> queryUpdateColumnLogList(PreSampleMaterialManagementQueryDto materialManagementDto);
}
