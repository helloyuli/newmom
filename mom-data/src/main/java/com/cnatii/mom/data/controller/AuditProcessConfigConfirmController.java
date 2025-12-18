package com.cnatii.mom.data.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.data.biz.AuditProcessConfigConfirmBiz;
import com.cnatii.mom.common.data.dto.add.AuditProcessConfigConfirmAddDto;
import com.cnatii.mom.common.data.dto.modify.AuditProcessConfigConfirmModifyDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessConfigConfirmQueryDto;
import com.cnatii.mom.common.data.dto.view.AuditProcessConfigConfirmViewDto;
import com.cnatii.mom.data.entity.AuditProcessConfigConfirm;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.mapper.AuditProcessConfigConfirmMapper;
import com.cnatii.mom.data.vo.input.AuditProcessConfigConfirmPostVo;
import com.cnatii.mom.data.vo.input.AuditProcessConfigConfirmPutVo;
import com.cnatii.mom.data.vo.output.AuditProcessConfigConfirmGetVo;
import com.cnatii.mom.data.vo.query.AuditProcessConfigConfirmQueryVo;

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
 * 审核流程配置确认表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-07-21
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/audit-process-config-confirm")
@Tag(name = "审核流程配置确认表")
public class AuditProcessConfigConfirmController {

    private final AuditProcessConfigConfirmBiz biz;

    @Autowired(required = false)
    public AuditProcessConfigConfirmController(AuditProcessConfigConfirmBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成审核流程配置确认表
     *
     * @param postAuditProcessConfigConfirmVo 生成审核流程配置确认表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增审核流程配置确认表")
    public RestResult<String> add(@RequestBody @Valid AuditProcessConfigConfirmPostVo postAuditProcessConfigConfirmVo) {

        // 1、新增处理
        AuditProcessConfigConfirmAddDto addDto = AuditProcessConfigConfirmMapper.INSTANCE.postVo2Dto(postAuditProcessConfigConfirmVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新审核流程配置确认表
     *
     * @param putAuditProcessConfigConfirmVo 更新审核流程配置确认表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新审核流程配置确认表")
    public RestResult<String> update(@RequestBody @Valid AuditProcessConfigConfirmPutVo putAuditProcessConfigConfirmVo) {

        // 1、更新处理
        AuditProcessConfigConfirmModifyDto modifyDto = AuditProcessConfigConfirmMapper.INSTANCE.putVo2Dto(putAuditProcessConfigConfirmVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除审核流程配置确认表
     *
     * @param id 审核流程配置确认表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除审核流程配置确认表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询审核流程配置确认表列表
     *
     * @param queryAuditProcessConfigConfirmVo 查询审核流程配置确认表vo
     * @return 审核流程配置确认表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询审核流程配置确认表列表")
    public RestResult<List<AuditProcessConfigConfirmGetVo>> queryPage(@RequestBody @Valid AuditProcessConfigConfirmQueryVo queryAuditProcessConfigConfirmVo) {

        //1、信息转换处理
        AuditProcessConfigConfirmQueryDto queryAuditProcessConfigConfirmDto = AuditProcessConfigConfirmMapper.INSTANCE.queryVo2Dto(queryAuditProcessConfigConfirmVo);

        //2、查询处理
        PageInfo<AuditProcessConfigConfirmViewDto> pageInfo = biz.queryAuditProcessConfigConfirmPage(queryAuditProcessConfigConfirmDto);

        List<AuditProcessConfigConfirmGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = AuditProcessConfigConfirmMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询审核流程配置确认表列表（不分页）
     *
     * @param queryAuditProcessConfigConfirmVo 查询审核流程配置确认表vo
     * @return 审核流程配置确认表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询审核流程配置确认表列表")
    public RestResult<List<AuditProcessConfigConfirmGetVo>> queryList(@RequestBody @Valid AuditProcessConfigConfirmQueryVo queryAuditProcessConfigConfirmVo) {

        //1、信息转换处理
        AuditProcessConfigConfirmQueryDto queryAuditProcessConfigConfirmDto = AuditProcessConfigConfirmMapper.INSTANCE.queryVo2Dto(queryAuditProcessConfigConfirmVo);

        //2、查询处理
        List<AuditProcessConfigConfirm> viewDtoList = biz.queryList(queryAuditProcessConfigConfirmDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<AuditProcessConfigConfirmGetVo> getVoList = AuditProcessConfigConfirmMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询审核流程配置确认表详情
     *
     * @param id 审核流程配置确认表ID
     * @return 审核流程配置确认表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据审核流程配置确认表ID查询审核流程配置确认表详情")
    public RestResult<AuditProcessConfigConfirmGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        AuditProcessConfigConfirm viewAuditProcessConfigConfirmDto = biz.queryById(id);
        if (viewAuditProcessConfigConfirmDto == null) {
            return RestResult.success(null);
        }

        AuditProcessConfigConfirmGetVo getAuditProcessConfigConfirmVo = AuditProcessConfigConfirmMapper.INSTANCE.entity2Vo(viewAuditProcessConfigConfirmDto);
        return RestResult.success(getAuditProcessConfigConfirmVo);
    }

}
