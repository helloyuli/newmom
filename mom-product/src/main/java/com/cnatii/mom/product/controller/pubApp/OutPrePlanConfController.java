package com.cnatii.mom.product.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.add.PrePlanConfAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanConfModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanConfQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanConfJobViewDto;
import com.cnatii.mom.common.product.dto.view.PrePlanConfViewDto;
import com.cnatii.mom.product.biz.PrePlanConfBiz;
import com.cnatii.mom.product.entity.PrePlanConf;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.PrePlanConfJobMapper;
import com.cnatii.mom.product.mapper.PrePlanConfMapper;
import com.cnatii.mom.product.service.PrePlanConfService;
import com.cnatii.mom.product.service.PrePlanService;
import com.cnatii.mom.product.vo.input.PrePlanConfPostVo;
import com.cnatii.mom.product.vo.input.PrePlanConfPutVo;
import com.cnatii.mom.product.vo.output.PrePlanConfGetVo;
import com.cnatii.mom.product.vo.output.PrePlanConfJobGetVo;
import com.cnatii.mom.product.vo.query.PrePlanConfQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 产前计划-计划配置 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/pre-plan-conf")
@RequiredArgsConstructor
@Tag(name = "移动端-我的代办-产前计划")
public class OutPrePlanConfController {

    private final PrePlanConfService service;
    private final PrePlanService prePlanService;

    /**
     * 移动端 我的代办-产前任务
     *
     * @param queryPrePlanConfVo 移动端 我的代办-产前计划
     * @return {@link RestResult }<{@link List }<{@link PrePlanConfGetVo }>>
     * @author lifuhao
     * @date 2024/10/18 09:47:49
     */
    @PostMapping("/myPrePlanConfTask")
    @Operation(summary = "我的代办-产前计划")
    public RestResult<List<PrePlanConfGetVo>> mySamplingTaskPage(@RequestBody @Valid PrePlanConfQueryVo queryPrePlanConfVo) {
        PageInfo<PrePlanConfViewDto> pageInfo = service.myPrePlanConfTask(queryPrePlanConfVo);
        List<PrePlanConfGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PrePlanConfMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    @PostMapping("/myPrePlanConfTaskCount")
    @Operation(summary = "查询我的代办标题及统计数量")
    public RestResult<Object> myPrePlanConfTaskCount(@RequestBody @Valid PrePlanConfQueryVo prePlanConfQueryVo) {
        return service.myPrePlanConfTaskCount(prePlanConfQueryVo);
    }

    /**
     * 移动端 我的代办-任务确认
     *
     * @param putPrePlanConfVo 我的代办-任务确认
     * @return 更新结果
     */
    @PostMapping("/myPrePlanConfConfirm")
    @Operation(summary = "我的代办-计划节点确认")
    public RestResult<String> myPrePlanConfConfirm(@RequestBody @Valid PrePlanConfPutVo putPrePlanConfVo) {

        // 1、更新处理
        PrePlanConfModifyDto modifyDto = PrePlanConfMapper.INSTANCE.putVo2Dto(putPrePlanConfVo);

        Boolean updateFlg = service.myPrePlanConfConfirm(modifyDto);

        return updateFlg ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }

    /**
     * 移动端 我的代办-任务确认
     *
     * @param putPrePlanConfVo 我的代办-任务确认
     * @return 更新结果
     */
    @PostMapping("/myPrePlanConfProgressCheck")
    @Operation(summary = "我的代办-进度查看")
    public RestResult<Object> myPrePlanConfProgressCheck(@RequestBody @Valid PrePlanConfPutVo putPrePlanConfVo) {
        PrePlanConfModifyDto modifyDto = PrePlanConfMapper.INSTANCE.putVo2Dto(putPrePlanConfVo);
        return RestResult.success(prePlanService.prePlanProgressChart(modifyDto.getPlanId()));
    }

}
