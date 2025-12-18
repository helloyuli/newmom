package com.cnatii.mom.hanger.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.hanger.biz.WarehsRulesBiz;
import com.cnatii.mom.common.hanger.dto.add.WarehsRulesAddDto;
import com.cnatii.mom.common.hanger.dto.modify.WarehsRulesModifyDto;
import com.cnatii.mom.common.hanger.dto.query.WarehsRulesQueryDto;
import com.cnatii.mom.common.hanger.dto.view.WarehsRulesViewDto;
import com.cnatii.mom.hanger.entity.WarehsRules;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.WarehsRulesMapper;
import com.cnatii.mom.hanger.service.WarehsRulesService;
import com.cnatii.mom.hanger.vo.input.WarehsRulesPostVo;
import com.cnatii.mom.hanger.vo.input.WarehsRulesPutVo;
import com.cnatii.mom.hanger.vo.output.RulesGetVo;
import com.cnatii.mom.hanger.vo.output.WarehsRulesGetVo;
import com.cnatii.mom.hanger.vo.query.WarehsRulesQueryVo;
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
 * 入库规则 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-03-11
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/warehs-rules")
@Tag(name = "入库规则")
public class WarehsRulesController {

    private final WarehsRulesBiz biz;
    private final WarehsRulesService service;

    @Autowired(required = false)
    public WarehsRulesController(WarehsRulesBiz biz, WarehsRulesService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成入库规则
     *
     * @param postWarehsRulesVo 生成入库规则vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增入库规则")
    public RestResult<String> add(@RequestBody @Valid WarehsRulesPostVo postWarehsRulesVo) {

        // 1、新增处理
        WarehsRulesAddDto addDto = WarehsRulesMapper.INSTANCE.postVo2Dto(postWarehsRulesVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新入库规则
     *
     * @param putWarehsRulesVo 更新入库规则vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新入库规则")
    public RestResult<String> update(@RequestBody @Valid WarehsRulesPutVo putWarehsRulesVo) {

        // 1、更新处理
        WarehsRulesModifyDto modifyDto = WarehsRulesMapper.INSTANCE.putVo2Dto(putWarehsRulesVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除入库规则
     *
     * @param id 入库规则Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除入库规则")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询入库规则列表
     *
     * @param queryWarehsRulesVo 查询入库规则vo
     * @return 入库规则列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询入库规则列表")
    public RestResult<List<WarehsRulesGetVo>> queryPage(@RequestBody @Valid WarehsRulesQueryVo queryWarehsRulesVo) {

        //1、信息转换处理
        WarehsRulesQueryDto queryWarehsRulesDto = WarehsRulesMapper.INSTANCE.queryVo2Dto(queryWarehsRulesVo);

        //2、查询处理
        PageInfo<WarehsRulesViewDto> pageInfo = service.queryWarehsRulesPage(queryWarehsRulesDto);

        List<WarehsRulesGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = WarehsRulesMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询入库规则列表（不分页）
     *
     * @param queryWarehsRulesVo 查询入库规则vo
     * @return 入库规则列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询入库规则列表")
    public RestResult<List<WarehsRulesGetVo>> queryList(@RequestBody @Valid WarehsRulesQueryVo queryWarehsRulesVo) {

        //1、信息转换处理
        WarehsRulesQueryDto queryWarehsRulesDto = WarehsRulesMapper.INSTANCE.queryVo2Dto(queryWarehsRulesVo);

        //2、查询处理
        List<WarehsRules> viewDtoList = biz.queryList(queryWarehsRulesDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<WarehsRulesGetVo> getVoList = WarehsRulesMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询入库规则属性内容列表
     *
     * @param queryWarehsRulesVo 查询入库规则vo
     * @return 入库规则属性内容列表
     */
    @PostMapping("/queryRules")
    @Operation(summary = "查询入库规则属性内容列表")
    public RestResult<List<RulesGetVo>> queryRules(@RequestBody @Valid WarehsRulesQueryVo queryWarehsRulesVo) {

        //1、信息转换处理
        WarehsRulesQueryDto queryWarehsRulesDto = WarehsRulesMapper.INSTANCE.queryVo2Dto(queryWarehsRulesVo);

        //2、查询处理
        List<RulesGetVo> viewDtoList = service.queryList(queryWarehsRulesDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        return RestResult.success(viewDtoList);
    }


    /**
     * 查询入库规则详情
     *
     * @param id 入库规则ID
     * @return 入库规则信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据入库规则ID查询入库规则详情")
    public RestResult<WarehsRulesGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        WarehsRules viewWarehsRulesDto = biz.queryById(id);
        if (viewWarehsRulesDto == null) {
            return RestResult.success(null);
        }

        WarehsRulesGetVo getWarehsRulesVo = WarehsRulesMapper.INSTANCE.entity2Vo(viewWarehsRulesDto);
        return RestResult.success(getWarehsRulesVo);
    }

}
