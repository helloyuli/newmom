package com.cnatii.mom.product.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.modify.BiweeklyPlanItemModifyDto;
import com.cnatii.mom.common.product.dto.query.BiweeklyPlanItemQueryDto;
import com.cnatii.mom.common.product.dto.view.BiweeklyPlanItemViewDto;
import com.cnatii.mom.product.biz.BiweeklyPlanItemBiz;
import com.cnatii.mom.product.mapper.BiweeklyPlanItemMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.BiweeklyPlanItemService;
import com.cnatii.mom.product.vo.input.BiweeklyPlanItemPostVo;
import com.cnatii.mom.product.vo.input.BiweeklyPlanItemPutVo;
import com.cnatii.mom.product.vo.output.BiweeklyPlanItemGetVo;
import com.cnatii.mom.product.vo.query.BiweeklyPlanItemQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * <p>
 * 双周计划明细表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-01-06
 */
@Slf4j
@RestController
@Validated
@Tag(name = "app-双周计划明细表")
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/biweekly-plan-item")
public class OutBiweeklyPlanItemController {

    private final BiweeklyPlanItemService biweeklyPlanItemService;
    private final BiweeklyPlanItemBiz biweeklyPlanItemBiz;

    @Autowired
    public OutBiweeklyPlanItemController(BiweeklyPlanItemService biweeklyPlanItemService, BiweeklyPlanItemBiz biweeklyPlanItemBiz) {
        this.biweeklyPlanItemService = biweeklyPlanItemService;
        this.biweeklyPlanItemBiz = biweeklyPlanItemBiz;
    }




    @PostMapping("/queryPlanItemByDay")
    @Operation(summary = "按照条件查询双周计划详情日数据")
    public RestResult<List<BiweeklyPlanItemGetVo>> queryPlanItemByDay(@RequestBody BiweeklyPlanItemQueryVo queryVo){

        BiweeklyPlanItemQueryDto planItemQueryDto = BiweeklyPlanItemMapper.INSTANCE.queryVo2Dto(queryVo);

        List<BiweeklyPlanItemViewDto> itemViewDtos = biweeklyPlanItemService.queryPlanItemByDay(planItemQueryDto);
        if (CollUtil.isEmpty(itemViewDtos)){
            return RestResult.success(null);
        }

        List<BiweeklyPlanItemGetVo> planItemGetVos = BiweeklyPlanItemMapper.INSTANCE.viewDtoList2Vo(itemViewDtos);
        return RestResult.success(planItemGetVos);

    }

    @PostMapping("/pagePlanItemByDay")
    @Operation(summary = "分页查询日计划数据")
    public RestResult<List<BiweeklyPlanItemGetVo>> pagePlanItemByDay(@RequestBody BiweeklyPlanItemQueryVo queryVo){

        BiweeklyPlanItemQueryDto planItemQueryDto = BiweeklyPlanItemMapper.INSTANCE.queryVo2Dto(queryVo);
        if (StrUtil.isNotBlank(queryVo.getModelCode())){
            planItemQueryDto.setLikeModelCode(planItemQueryDto.getModelCode());
            planItemQueryDto.setModelCode(null);
        }

      return  biweeklyPlanItemService.pagePlanItemByDay(planItemQueryDto);

    }

    @PostMapping("/pageCount")
    @Operation(summary = "查询分页统计")
    public RestResult<List<ObjectNode>> pageAllCount(@RequestBody @Valid  BiweeklyPlanItemQueryVo queryVo) {
        BiweeklyPlanItemQueryDto planItemQueryDto = BiweeklyPlanItemMapper.INSTANCE.queryVo2Dto(queryVo);

        return biweeklyPlanItemService.pageCount(planItemQueryDto);
    }


    /**
     * 日计划更新配送时间()
     * @param putVo
     * @return
     */
    @PutMapping("/updatePlanItemMemo")
    @Operation(summary = "修改日计划备注")
    public RestResult<String> updatePlanItemMemo(@RequestBody BiweeklyPlanItemPutVo putVo) {
        log.info("BiweeklyPlanItemController#updatePlanItemMemo,请求参数信息为putVoList:{}", JsonUtils.toJsonString(putVo));

        if (StrUtil.isBlank(putVo.getId())){
            throw new ServiceException("主键必填");
        }

        Boolean updateFlg = biweeklyPlanItemBiz.update(BiweeklyPlanItemModifyDto.builder().id(putVo.getId()).memoSelect(putVo.getMemoSelect()).memo(putVo.getMemo()).build());
        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    @PostMapping("/updateDeliveryStatus")
    @Operation(summary = "日计划确认完成")
    public RestResult<String> updateDeliveryStatus(@RequestBody List<String> idList) {

        Boolean updateFlg = biweeklyPlanItemService.updateDeliveryStatus(idList);
        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    @PostMapping("/revokeDeliveryStatus")
    @Operation(summary = "撤回配送模板状态")
    public RestResult<String> revokeDeliveryStatus(@RequestBody List<String> idList) {

        Boolean updateFlg = biweeklyPlanItemService.revokeDeliveryStatus(idList);
        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }



    @PostMapping("/supplementAddItem")
    @Operation(summary = "是否补录新增双周计划数据")
    @RepeatSubmit
    public RestResult<String> supplementAddItem(@RequestBody String param){
        Boolean addFlg  =  biweeklyPlanItemService.supplementAddItem(param);
        return addFlg ? RestResult.success("补录成功") : RestResult.fail("补录失败");
    }
}
