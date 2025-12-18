package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.add.RestockPlanDetailAddDto;
import com.cnatii.mom.common.product.dto.modify.RestockPlanDetailModifyDto;
import com.cnatii.mom.common.product.dto.query.RestockPlanDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.RestockPlanDetailViewDto;
import com.cnatii.mom.product.entity.RestockPlanDetail;
import com.cnatii.mom.product.vo.output.CropPlanRestockGetVo;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 补裁计划明细表 服务类
 * </p>
 *
 * @author zyj
 * @since 2025-09-22
 */
public interface RestockPlanDetailService {


    /**
     *  查询补裁计划明细表
     *
     * @param cropPlanId 裁剪计划id
     * @return {@link CropPlanRestockGetVo }
     */
    CropPlanRestockGetVo queryByDetail(String cropPlanId);
}
