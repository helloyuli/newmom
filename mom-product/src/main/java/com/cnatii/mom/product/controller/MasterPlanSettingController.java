package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.MasterPlanSettingBiz;
import com.cnatii.mom.product.dto.add.MasterPlanSettingAddDto;
import com.cnatii.mom.product.dto.query.MasterPlanSettingQueryDto;
import com.cnatii.mom.product.entity.MasterPlanSetting;
import com.cnatii.mom.product.mapper.MasterPlanSettingMapper;
import com.cnatii.mom.product.vo.input.MasterPlanSettingPostVo;
import com.cnatii.mom.product.vo.query.MasterPlanSettingQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 主计划-预排设置 前端控制器
 * </p>
 *
 * @author hucj
 * @since 2025-10-16
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/master-plan-setting")
@Tag(name = "主计划-预排设置")
public class MasterPlanSettingController {

    private final MasterPlanSettingBiz biz;

    @Autowired(required = false)
    public MasterPlanSettingController(MasterPlanSettingBiz biz) {
        this.biz = biz;
    }


    @PostMapping("/query")
    @Operation(summary = "查询-预排设置")
    public RestResult<MasterPlanSetting> querySetting(@RequestBody @Valid MasterPlanSettingQueryVo queryVo) {
        MasterPlanSettingQueryDto addDto = MasterPlanSettingQueryDto.builder().build();
        List<MasterPlanSetting> list = biz.queryList(addDto);
        if (CollUtil.isEmpty(list)) {
            return RestResult.success(null);
        }
        return RestResult.success(list.get(0));
    }

    @PostMapping("/save")
    @Operation(summary = "保存-预排设置")
    public RestResult<String> saveSetting(@RequestBody @Valid MasterPlanSettingPostVo postMasterPlanSettingVo) {

        // 1、新增处理
        MasterPlanSettingAddDto addDto = MasterPlanSettingMapper.INSTANCE.postVo2Dto(postMasterPlanSettingVo);

        Boolean addFlg = biz.saveSetting(addDto);

        return addFlg ? RestResult.success("保存成功") : RestResult.fail("保存成功");
    }

}
