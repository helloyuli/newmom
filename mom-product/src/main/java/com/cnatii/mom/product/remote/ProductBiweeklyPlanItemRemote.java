package com.cnatii.mom.product.remote;

import com.cnatii.mom.common.product.dto.modify.BiweeklyPlanItemModifyDto;
import com.cnatii.mom.common.product.dto.query.BiweeklyPlanItemQueryDto;
import com.cnatii.mom.common.product.dto.view.BiweeklyPlanItemViewDto;
import com.cnatii.mom.product.biz.BiweeklyPlanItemBiz;
import com.cnatii.mom.product.entity.BiweeklyPlanItem;
import com.cnatii.mom.product.mapper.BiweeklyPlanItemMapper;
import com.cnatii.mom.product.service.BiweeklyPlanItemService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 产品双周计划项目远程
 *
 * @author WangY
 * @date 2024/08/21
 */
@RestController
@RequestMapping("/remote/product_biweekly_plan_item")
public class ProductBiweeklyPlanItemRemote {

    @Resource
    private BiweeklyPlanItemBiz biz;

    @Resource
    private BiweeklyPlanItemService service;

    /**
     * 查询看板同步-双周计划排产  (按照产线、款式分组)
     * @param queryDto
     * @return
     */
    @PostMapping("/queryKanBanSyncList")
    List<BiweeklyPlanItemViewDto> queryKanBanSyncList(@RequestBody BiweeklyPlanItemQueryDto queryDto){

        return service.queryKanBanSyncList(queryDto);
    }


    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link BiweeklyPlanItemViewDto }>
     */
    @PostMapping("/queryList")
    List<BiweeklyPlanItemViewDto> queryList(@RequestBody BiweeklyPlanItemQueryDto queryDto){
        List<BiweeklyPlanItem> biweeklyPlanItems = biz.queryList(queryDto);
        return BiweeklyPlanItemMapper.INSTANCE.entityList2ViewDtoList(biweeklyPlanItems);
    }


    /**
     * 批量修改
     * @param updateList
     * @return
     */
    @PostMapping("/updateBatchById")
    Boolean updateBatchById(@RequestBody List<BiweeklyPlanItemModifyDto> updateList){
        return biz.updateBatchById(BiweeklyPlanItemMapper.INSTANCE.modifyDtoList2Entity(updateList));
    }
}
