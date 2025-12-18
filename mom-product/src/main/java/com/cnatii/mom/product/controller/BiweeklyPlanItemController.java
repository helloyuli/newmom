package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.modify.BiweeklyPlanItemModifyDto;
import com.cnatii.mom.common.product.dto.query.BiweeklyPlanItemQueryDto;
import com.cnatii.mom.common.product.dto.view.BiweeklyPlanItemViewDto;
import com.cnatii.mom.product.biz.BiweeklyPlanItemBiz;
import com.cnatii.mom.product.entity.BiweeklyPlanItem;
import com.cnatii.mom.product.mapper.BiweeklyPlanItemMapper;
import com.cnatii.mom.product.service.BiweeklyPlanItemService;
import com.cnatii.mom.product.vo.input.BiweeklyPlanItemPutVo;
import com.cnatii.mom.product.vo.output.BiweeklyPlanItemGetVo;
import com.cnatii.mom.product.vo.query.BiweeklyPlanItemQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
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
@RequestMapping("/biweekly-plan-item")
@Tag(name = "双周计划明细表")
public class BiweeklyPlanItemController {

    private final BiweeklyPlanItemService biweeklyPlanItemService;
    private final BiweeklyPlanItemBiz biweeklyPlanItemBiz;

    @Autowired
    public BiweeklyPlanItemController(BiweeklyPlanItemService biweeklyPlanItemService, BiweeklyPlanItemBiz biweeklyPlanItemBiz) {
        this.biweeklyPlanItemService = biweeklyPlanItemService;
        this.biweeklyPlanItemBiz = biweeklyPlanItemBiz;
    }

    /**
     * 删除双周计划详情表
     *
     * @param id 双周计划日期关联表Id
     * @return 删除结果
     */
    @DeleteMapping("/deleteOne/{id}")
    @Operation(summary = "删除单个双周计划顺序号")
    public RestResult<String> deleteOne(@PathVariable String id) {

        Boolean deleteFlg = biweeklyPlanItemService.deleteOne(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    @PostMapping("/deleteList")
    @Operation(summary = "删除多个双周计划顺序号")
    public RestResult<String> deleteList(@RequestBody ObjectNode objectNode) {

        Boolean deleteFlg = biweeklyPlanItemService.deleteList(objectNode);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    @PostMapping("/batchDeleteDateList")
    @Operation(summary = "批量清空多个日期的双周计划顺序号")
    public RestResult<String> batchDeleteDateList(@RequestBody ObjectNode objectNode) {

        Boolean deleteFlg = biweeklyPlanItemService.batchDeleteDateList(objectNode);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    @PostMapping("/deleteAlreadySchedulingList")
    @Operation(summary = "清空待排数据多个双周计划顺序号")
    public RestResult<String> deleteAlreadySchedulingList(@RequestBody ObjectNode objectNode) {

        Boolean deleteFlg = biweeklyPlanItemService.deleteAlreadySchedulingList(objectNode);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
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


    /**
     * 按照条件查询当前指令单款关联了哪一些的顺序号
     * @param planItemQueryVo
     * @return
     */
    @PostMapping("/queryDateTimeByInstructFrom")
    @Operation(summary = "查询双周计划工作指令单和款涉及到的日期")
    public RestResult<List<ObjectNode>> queryDateTimeByInstructFrom(@RequestBody BiweeklyPlanItemQueryVo planItemQueryVo) {
        log.info("BiweeklyPlanItemController#queryDateTimeByInstructFrom,请求参数信息为planItemQueryVo:{}", JsonUtils.toJsonString(planItemQueryVo));

        BiweeklyPlanItemQueryDto planItemQueryDto = BiweeklyPlanItemMapper.INSTANCE.queryVo2Dto(planItemQueryVo);


        return RestResult.success(biweeklyPlanItemService.queryDateTimeByInstructFrom(planItemQueryDto));
    }


    /**
     * 日计划更新配送时间()
     * @param putVo
     * @return
     */
    @PutMapping("/updateBiweeklyPlanItem")
    @Operation(summary = "修改双周计划配送日期")
    public RestResult<String> updateBiweeklyPlanItem(@RequestBody BiweeklyPlanItemPutVo putVo) {
        log.info("BiweeklyPlanItemController#updateBiweeklyPlanItem,请求参数信息为putVoList:{}", JsonUtils.toJsonString(putVo));
        List<BiweeklyPlanItemPutVo> itemList = putVo.getItemList();

        if (CollUtil.isEmpty(itemList)){
            throw new ServiceException("修改数据为空");
        }

        List<BiweeklyPlanItemPutVo> biweeklyPlanItemPutVos = itemList.stream().filter(f -> StrUtil.isNotBlank(f.getId())).toList();
        if (CollUtil.isEmpty(biweeklyPlanItemPutVos)){
            throw new ServiceException("计划详情主键为空");
        }



        List<BiweeklyPlanItemModifyDto> biweeklyPlanItemList = BiweeklyPlanItemMapper.INSTANCE.putVoList2Dto(biweeklyPlanItemPutVos);
        Boolean updateFlg = biweeklyPlanItemService.updateBiweeklyPlanItem(biweeklyPlanItemList);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 日计划每行增加“撤销”按钮。点击撤销后，送货员可以在手机端的配套日计划选择重新提交。（也允许批量勾选，批量撤销）
     * @param param
     * @return
     */
    @PostMapping("/revokeDelivery")
    @Operation(summary = "撤销配送")
    public RestResult<String> revokeDelivery(@RequestBody String param) {

        JSONObject jsonObject = JSON.parseObject(param);
        String id = jsonObject.getString("id");

        Boolean revokeFlag = biweeklyPlanItemService.batchRevokeDelivery(List.of(id));
        return revokeFlag ? RestResult.success("撤销成功") : RestResult.fail("撤销成功");
    }

    /**
     * 日计划每行增加“撤销”按钮。点击撤销后，送货员可以在手机端的配套日计划选择重新提交。（也允许批量勾选，批量撤销）
     * @param param
     * @return
     */
    @PostMapping("/batchRevokeDelivery")
    @Operation(summary = "批量撤销配送")
    public RestResult<String> batchRevokeDelivery(@RequestBody String param) {
        JSONObject jsonObject = JSON.parseObject(param);
        JSONArray idListArray =  jsonObject.getJSONArray("idList");
        List<String> idList = idListArray.toJavaList(String.class);

        Boolean revokeFlag = biweeklyPlanItemService.batchRevokeDelivery(idList);

        return revokeFlag ? RestResult.success("撤销成功") : RestResult.fail("撤销成功");
    }


    /**
     * 修复历史数据 审核报工状态
     */
    @PostMapping("/fixHistoryData")
    @Operation(summary = "修复历史数据 审核报工状态")
    public RestResult<String> fixHistoryData() {
        Boolean fixFlag = biweeklyPlanItemService.fixHistoryData();
        return fixFlag ? RestResult.success("修复成功") : RestResult.fail("修复失败");
    }


}
