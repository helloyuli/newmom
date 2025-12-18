package com.cnatii.mom.product.controller;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.LossesRuleBiz;
import com.cnatii.mom.common.product.dto.add.LossesRuleAddDto;
import com.cnatii.mom.common.product.dto.modify.LossesRuleModifyDto;
import com.cnatii.mom.common.product.dto.query.LossesRuleQueryDto;
import com.cnatii.mom.common.product.dto.view.LossesRuleViewDto;
import com.cnatii.mom.product.entity.LossesRule;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.LossesRuleMapper;
import com.cnatii.mom.product.service.LossesRuleService;
import com.cnatii.mom.product.vo.input.LossesRulePostVo;
import com.cnatii.mom.product.vo.input.LossesRulePutVo;
import com.cnatii.mom.product.vo.output.LossesRuleGetVo;
import com.cnatii.mom.product.vo.query.LossesRuleQueryVo;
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
 * 面料采购损耗 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-05-08
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/losses-rule")
@Tag(name = "面料采购损耗")
public class LossesRuleController {

    private final LossesRuleBiz biz;

    private final LossesRuleService service;

    @Autowired(required = false)
    public LossesRuleController(LossesRuleBiz biz, LossesRuleService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成面料采购损耗
     *
     * @param postLossesRuleVo 生成面料采购损耗vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增面料采购损耗")
    public RestResult<String> add(@RequestBody @Valid LossesRulePostVo postLossesRuleVo) {

        // 1、新增处理
        LossesRuleAddDto addDto = LossesRuleMapper.INSTANCE.postVo2Dto(postLossesRuleVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新面料采购损耗
     *
     * @param putLossesRuleVo 更新面料采购损耗vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新面料采购损耗")
    public RestResult<String> update(@RequestBody @Valid LossesRulePutVo putLossesRuleVo) {

        // 1、更新处理
        LossesRuleModifyDto modifyDto = LossesRuleMapper.INSTANCE.putVo2Dto(putLossesRuleVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除面料采购损耗
     *
     * @param id 面料采购损耗Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除面料采购损耗")
    public RestResult<String> delete(@PathVariable String id) {

        UpdateWrapper<LossesRule> updateWrapper = new UpdateWrapper<>();
        Boolean deleteFlg = biz.update(updateWrapper.eq("id", id).set("del_flag", 1));

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询面料采购损耗列表
     *
     * @param queryLossesRuleVo 查询面料采购损耗vo
     * @return 面料采购损耗列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询面料采购损耗列表")
    public RestResult<List<LossesRuleGetVo>> queryPage(@RequestBody @Valid LossesRuleQueryVo queryLossesRuleVo) {

        //1、信息转换处理
        LossesRuleQueryDto queryLossesRuleDto = LossesRuleMapper.INSTANCE.queryVo2Dto(queryLossesRuleVo);

        //2、查询处理
        PageInfo<LossesRuleViewDto> pageInfo = service.queryLossesRulePage(queryLossesRuleDto);

        List<LossesRuleGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = LossesRuleMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询面料采购损耗列表（不分页）
     *
     * @param queryLossesRuleVo 查询面料采购损耗vo
     * @return 面料采购损耗列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询面料采购损耗列表")
    public RestResult<List<LossesRuleGetVo>> queryList(@RequestBody @Valid LossesRuleQueryVo queryLossesRuleVo) {

        //1、信息转换处理
        LossesRuleQueryDto queryLossesRuleDto = LossesRuleMapper.INSTANCE.queryVo2Dto(queryLossesRuleVo);

        //2、查询处理
        List<LossesRule> viewDtoList = biz.queryList(queryLossesRuleDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<LossesRuleGetVo> getVoList = LossesRuleMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询面料采购损耗详情
     *
     * @param id 面料采购损耗ID
     * @return 面料采购损耗信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据面料采购损耗ID查询面料采购损耗详情")
    public RestResult<LossesRuleGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        LossesRule viewLossesRuleDto = biz.queryById(id);
        if (viewLossesRuleDto == null) {
            return RestResult.success(null);
        }

        LossesRuleGetVo getLossesRuleVo = LossesRuleMapper.INSTANCE.entity2Vo(viewLossesRuleDto);
        return RestResult.success(getLossesRuleVo);
    }

}
