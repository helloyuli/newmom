package com.cnatii.mom.wms.service;

import com.cnatii.mom.common.wms.dto.add.RelaxClothDetailAddDto;
import com.cnatii.mom.common.wms.dto.modify.RelaxClothDetailModifyDto;
import com.cnatii.mom.common.wms.dto.query.RelaxClothDetailQueryDto;
import com.cnatii.mom.common.wms.dto.query.RelaxClothQueryDto;
import com.cnatii.mom.common.wms.dto.view.RelaxClothDetailViewDto;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * WMS松布管理明细 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-06-18
 */
public interface RelaxClothDetailService {

    PageInfo<RelaxClothDetailViewDto> queryRelaxClothDetailPage(RelaxClothQueryDto queryRelaxClothDto);

    void export(RelaxClothQueryDto relaxClothQueryDto, HttpServletResponse response);
}
