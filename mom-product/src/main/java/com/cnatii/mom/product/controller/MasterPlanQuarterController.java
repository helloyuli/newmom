package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.dto.modify.MasterPlanQuarterModifyDto;
import com.cnatii.mom.product.dto.query.MasterPlanQuarterQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanQuarterDeliveryViewDto;
import com.cnatii.mom.product.dto.view.MasterPlanQuarterViewDto;
import com.cnatii.mom.product.mapper.MasterPlanQuarterMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.MasterPlanQuarterService;
import com.cnatii.mom.product.vo.input.MasterPlanQuarterCopyPutVo;
import com.cnatii.mom.product.vo.input.MasterPlanQuarterPutVo;
import com.cnatii.mom.product.vo.input.MasterPlanQuarterRefreshPutVo;
import com.cnatii.mom.product.vo.input.MasterPlanQuarterSplitPostVo;
import com.cnatii.mom.product.vo.output.MasterPlanQuarterDeliveryDateGetVo;
import com.cnatii.mom.product.vo.output.MasterPlanQuarterGetVo;
import com.cnatii.mom.product.vo.query.MasterPlanQuarterQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 主计划-季度计划 前端控制器
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/master-plan-quarter")
@Tag(name = "主计划-季度计划")
public class MasterPlanQuarterController {

    @Resource
    private MasterPlanQuarterService service;


    @PostMapping("/split")
    @Operation(summary = "拆分主计划-季度计划")
    public RestResult<String> split(@RequestBody @Valid MasterPlanQuarterSplitPostVo splitPostVo) {

        Boolean addFlg = service.split(splitPostVo);

        return addFlg ? RestResult.success("拆分成功") : RestResult.fail("拆分失败");
    }

    /**
     * 更新主计划-季度计划
     *
     * @param putMasterPlanQuarterVo 更新主计划-季度计划vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新主计划-季度计划", description = "修改：分配班组 / 分配数量 / 计划上线日期")
    public RestResult<String> updateItem(@RequestBody @Valid MasterPlanQuarterPutVo putMasterPlanQuarterVo) {

        // 1、更新处理
        MasterPlanQuarterModifyDto modifyDto = MasterPlanQuarterMapper.INSTANCE.putVo2Dto(putMasterPlanQuarterVo);

        Boolean updateFlg = service.updateItem(modifyDto.getId(), modifyDto.getTeamId(), modifyDto.getTeamAllocationNum(), modifyDto.getPlanLaunchDate());

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    @PutMapping("/refresh")
    @Operation(summary = "更新按钮-季度计划")
    public RestResult<String> refresh(@RequestBody @Valid MasterPlanQuarterRefreshPutVo putVo) {

        Boolean updateFlg = service.refreshMasterPlanByIds(putVo.getIdList());

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    @PutMapping("/schedule")
    @Operation(summary = "预排按钮-季度计划")
    public RestResult<String> schedule(@RequestBody @Valid MasterPlanQuarterRefreshPutVo putVo) {

        Boolean updateFlg = service.scheduleMasterPlanByIds(putVo.getIdList());

        return updateFlg ? RestResult.success("预排成功") : RestResult.fail("预排失败");
    }

    @PutMapping("/copy")
    @Operation(summary = "复制主计划-季度计划")
    public RestResult<String> copy(@RequestBody @Valid MasterPlanQuarterCopyPutVo putMasterPlanQuarterVo) {

        Boolean updateFlg = service.copy(putMasterPlanQuarterVo.getId());

        return updateFlg ? RestResult.success("复制成功") : RestResult.fail("复制成功");
    }

    /**
     * 分页查询主计划-季度计划列表
     *
     * @param queryMasterPlanQuarterVo 查询主计划-季度计划vo
     * @return 主计划-季度计划列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询主计划-季度计划列表")
    public RestResult<List<MasterPlanQuarterGetVo>> queryPage(@RequestBody @Valid MasterPlanQuarterQueryVo queryMasterPlanQuarterVo) {

        //1、信息转换处理
        MasterPlanQuarterQueryDto queryMasterPlanQuarterDto = MasterPlanQuarterMapper.INSTANCE.queryVo2Dto(queryMasterPlanQuarterVo);

        //2、查询处理
        PageInfo<MasterPlanQuarterViewDto> pageInfo = service.queryMasterPlanQuarterPage(queryMasterPlanQuarterDto);

        List<MasterPlanQuarterGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = MasterPlanQuarterMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    @PostMapping("/delivery/list")
    @Operation(summary = "交期预警列表查询-季度计划列表")
    public RestResult<List<MasterPlanQuarterDeliveryDateGetVo>> queryDeliveryList(@RequestBody @Valid MasterPlanQuarterQueryVo queryMasterPlanQuarterVo) {
        if (queryMasterPlanQuarterVo.getId() == null) {
            return RestResult.fail("ID不能为空");
        }

        List<MasterPlanQuarterDeliveryViewDto> list = service.queryDeliveryList(queryMasterPlanQuarterVo.getId());

        List<MasterPlanQuarterDeliveryDateGetVo> getVoList = MasterPlanQuarterMapper.INSTANCE.viewDtoList2DeliveryVo(list);

        return RestResult.success(getVoList);
    }

}
