package com.cnatii.mom.data.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.data.biz.AcceptancaRulesBiz;
import com.cnatii.mom.common.data.dto.add.AcceptancaRulesAddDto;
import com.cnatii.mom.common.data.dto.modify.AcceptancaRulesModifyDto;
import com.cnatii.mom.common.data.dto.query.AcceptancaRulesQueryDto;
import com.cnatii.mom.common.data.dto.view.AcceptancaRulesViewDto;
import com.cnatii.mom.data.entity.AcceptancaRules;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.mapper.AcceptancaRulesMapper;
import com.cnatii.mom.data.service.AcceptancaRulesService;
import com.cnatii.mom.data.vo.input.AcceptancaRulesPostVo;
import com.cnatii.mom.data.vo.input.AcceptancaRulesPutVo;
import com.cnatii.mom.data.vo.output.AcceptancaRulesGetVo;
import com.cnatii.mom.data.vo.query.AcceptancaRulesQueryVo;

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
 * 仓储允收规则 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-07-05
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/acceptanca-rules")
@Tag(name = "仓储允收规则")
public class AcceptancaRulesController {

    private final AcceptancaRulesBiz biz;

    private final AcceptancaRulesService service;

    @Autowired(required = false)
    public AcceptancaRulesController(AcceptancaRulesBiz biz, AcceptancaRulesService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成仓储允收规则
     *
     * @param postAcceptancaRulesVo 生成仓储允收规则vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增仓储允收规则")
    public RestResult<String> add(@RequestBody @Valid AcceptancaRulesPostVo postAcceptancaRulesVo) {

        // 1、新增处理
        AcceptancaRulesAddDto addDto = AcceptancaRulesMapper.INSTANCE.postVo2Dto(postAcceptancaRulesVo);

        return service.add(addDto) ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新仓储允收规则
     *
     * @param putAcceptancaRulesVo 更新仓储允收规则vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新仓储允收规则")
    public RestResult<String> update(@RequestBody @Valid AcceptancaRulesPutVo putAcceptancaRulesVo) {

        // 1、更新处理
        AcceptancaRulesModifyDto modifyDto = AcceptancaRulesMapper.INSTANCE.putVo2Dto(putAcceptancaRulesVo);

        return service.update(modifyDto) ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除仓储允收规则
     *
     * @param id 仓储允收规则Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除仓储允收规则")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询仓储允收规则列表
     *
     * @param queryAcceptancaRulesVo 查询仓储允收规则vo
     * @return 仓储允收规则列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询仓储允收规则列表")
    public RestResult<List<AcceptancaRulesGetVo>> queryPage(@RequestBody @Valid AcceptancaRulesQueryVo queryAcceptancaRulesVo) {
        log.info("根据条件分页查询仓储允收规则列表,queryAcceptancaRulesVo:{}", JsonUtils.toJsonString(queryAcceptancaRulesVo));

        //1、信息转换处理
        AcceptancaRulesQueryDto queryAcceptancaRulesDto = AcceptancaRulesMapper.INSTANCE.queryVo2Dto(queryAcceptancaRulesVo);

        //2、查询处理
        PageInfo<AcceptancaRulesViewDto> pageInfo = service.queryAcceptancaRulesPage(queryAcceptancaRulesDto);

        List<AcceptancaRulesGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = AcceptancaRulesMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询仓储允收规则列表（不分页）
     *
     * @param queryAcceptancaRulesVo 查询仓储允收规则vo
     * @return 仓储允收规则列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询仓储允收规则列表")
    public RestResult<List<AcceptancaRulesGetVo>> queryList(@RequestBody @Valid AcceptancaRulesQueryVo queryAcceptancaRulesVo) {

        //1、信息转换处理
        AcceptancaRulesQueryDto queryAcceptancaRulesDto = AcceptancaRulesMapper.INSTANCE.queryVo2Dto(queryAcceptancaRulesVo);

        //2、查询处理
        List<AcceptancaRules> viewDtoList = biz.queryList(queryAcceptancaRulesDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<AcceptancaRulesGetVo> getVoList = AcceptancaRulesMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询仓储允收规则详情
     *
     * @param id 仓储允收规则ID
     * @return 仓储允收规则信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据仓储允收规则ID查询仓储允收规则详情")
    public RestResult<AcceptancaRulesGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        AcceptancaRules viewAcceptancaRulesDto = biz.queryById(id);
        if (viewAcceptancaRulesDto == null) {
            return RestResult.success(null);
        }

        AcceptancaRulesGetVo getAcceptancaRulesVo = AcceptancaRulesMapper.INSTANCE.entity2Vo(viewAcceptancaRulesDto);
        return RestResult.success(getAcceptancaRulesVo);
    }


    /**
     * 复制规则
     *
     * @param postAcceptancaRulesVo 验收后规则vo
     * @return {@link RestResult }<{@link ? }>
     * @author lifuhao
     * @date 2024/07/05 18:26:52
     */
    @PostMapping("/copyRules")
    @Operation(summary = "复制仓储允收规则")
    public RestResult<String> copyRules(@RequestBody @Valid AcceptancaRulesPostVo postAcceptancaRulesVo) {

        // 1、新增处理
        AcceptancaRulesAddDto addDto = AcceptancaRulesMapper.INSTANCE.postVo2Dto(postAcceptancaRulesVo);

        return service.copyRules(addDto) ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

}
