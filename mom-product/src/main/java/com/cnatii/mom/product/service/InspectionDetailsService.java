package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.add.InspectionDetailsAddDto;
import com.cnatii.mom.common.product.dto.modify.InspectionDetailsModifyDto;
import com.cnatii.mom.common.product.dto.query.InspectionDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.InspectionDetailsViewDto;
import com.cnatii.mom.product.entity.InspectionDetails;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 巡检管理明细表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-09-12
 */
public interface InspectionDetailsService {

    /**
     * 查询列表
     *
     * @param queryInspectionDetailsDto 查询检验明细dto
     * @return {@link List }<{@link InspectionDetails }>
     * @author lifuhao
     * @date 2024/09/13 12:27:50
     */
    List<InspectionDetails> queryList(InspectionDetailsQueryDto queryInspectionDetailsDto);
}
