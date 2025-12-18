package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.TransferPlanBiz;
import com.cnatii.mom.common.product.dto.add.TransferPlanAddDto;
import com.cnatii.mom.common.product.dto.modify.TransferPlanModifyDto;
import com.cnatii.mom.common.product.dto.query.TransferPlanQueryDto;
import com.cnatii.mom.common.product.dto.view.TransferPlanViewDto;
import com.cnatii.mom.product.entity.TransferPlan;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.TransferPlanMapper;
import com.cnatii.mom.product.service.TransferPlanService;
import com.cnatii.mom.product.vo.input.TransferPlanPostVo;
import com.cnatii.mom.product.vo.input.TransferPlanPutVo;
import com.cnatii.mom.product.vo.output.TransferPlanGetVo;
import com.cnatii.mom.product.vo.query.TransferPlanQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 转款计划表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-05-26
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/transfer-plan")
@Tag(name = "转款计划表")
public class TransferPlanController {

    private final TransferPlanBiz biz;
    private final TransferPlanService service;

    @Autowired(required = false)
    public TransferPlanController(TransferPlanBiz biz, TransferPlanService service) {
        this.biz = biz;
        this.service = service;
    }



    /**
     * 更新转款计划表
     *
     * @param putTransferPlanVo 更新转款计划表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新转款计划表")
    public RestResult<String> update(@RequestBody @Valid TransferPlanPutVo putTransferPlanVo) {

        // 1、更新处理
        TransferPlanModifyDto modifyDto = TransferPlanMapper.INSTANCE.putVo2Dto(putTransferPlanVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 分页查询转款计划表列表
     *
     * @param queryTransferPlanVo 查询转款计划表vo
     * @return 转款计划表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询转款计划表列表")
    public RestResult<List<TransferPlanGetVo>> queryPage(@RequestBody @Valid TransferPlanQueryVo queryTransferPlanVo) {

        //1、信息转换处理
        TransferPlanQueryDto queryTransferPlanDto = TransferPlanMapper.INSTANCE.queryVo2Dto(queryTransferPlanVo);

        //2、查询处理
        PageInfo<TransferPlanViewDto> pageInfo = biz.queryTransferPlanPage(queryTransferPlanDto);

        List<TransferPlanGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = TransferPlanMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
            getVoList.forEach(f -> {
                String startLineStatusName = f.getStartLineStatus() ? "已上线" : "待上线";
                f.setStartLineStatusName(startLineStatusName);
            });
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


}
