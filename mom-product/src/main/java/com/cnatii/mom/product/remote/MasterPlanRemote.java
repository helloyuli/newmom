package com.cnatii.mom.product.remote;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.query.MasterPlanQueryDto;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanQueryDto;
import com.cnatii.mom.common.product.dto.view.MasterPlanViewDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanViewDto;
import com.cnatii.mom.product.biz.CropPlanBiz;
import com.cnatii.mom.product.biz.InstructSettingSortBiz;
import com.cnatii.mom.product.biz.MasterPlanBiz;
import com.cnatii.mom.product.entity.CropPlan;
import com.cnatii.mom.product.entity.MasterPlan;
import com.cnatii.mom.product.mapper.CropPlanMapper;
import com.cnatii.mom.product.mapper.MasterPlanMapper;
import com.cnatii.mom.product.service.CropPlanService;
import com.cnatii.mom.product.vo.output.MasterPlanGetVo;
import com.cnatii.mom.product.vo.query.MasterPlanQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


/**
 * 类名称: MasterPlanRemote
 * <p>
 * 描述: 主计划远程
 * 创建人: lifuhao
 * 创建人名称: 2025/05/12 14:12:49
 */
@RestController
@RequestMapping("/remote/product_master_plan")
public class MasterPlanRemote {

    @Resource
    private MasterPlanBiz masterPlanBiz;

    @PostMapping("/queryList")
    @Operation(summary = "查询班组产线主计划数据")
    public List<MasterPlanViewDto> queryList(@RequestBody MasterPlanQueryVo masterPlanQueryVo){
        MasterPlanQueryDto masterPlanQueryDto = MasterPlanMapper.INSTANCE.queryVo2Dto(masterPlanQueryVo);
        List<MasterPlan> masterPlans = masterPlanBiz.queryList(masterPlanQueryDto);
        if (CollUtil.isEmpty(masterPlans)){
            return new ArrayList<>();
        }
        return MasterPlanMapper.INSTANCE.entityList2ViewDtoList(masterPlans);
    }



}
