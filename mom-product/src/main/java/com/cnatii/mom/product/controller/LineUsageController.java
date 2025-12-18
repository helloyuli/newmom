package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.modify.LineUsageModifyDto;
import com.cnatii.mom.common.product.dto.query.LineUsageQueryDto;
import com.cnatii.mom.common.product.dto.view.LineUsageViewDto;
import com.cnatii.mom.product.biz.LineUsageBiz;
import com.cnatii.mom.product.entity.LineUsage;
import com.cnatii.mom.product.mapper.LineUsageMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.LineUsageService;
import com.cnatii.mom.product.vo.input.LineUsageAuditVo;
import com.cnatii.mom.product.vo.input.LineUsagePostVo;
import com.cnatii.mom.product.vo.input.LineUsagePutVo;
import com.cnatii.mom.product.vo.output.LineUsageGetVo;
import com.cnatii.mom.product.vo.query.LineUsageQueryVo;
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
 * 线用量 前端控制器
 * </p>
 *
 * @author hucj
 * @since 2025-11-06
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/line-usage")
@Tag(name = "线用量")
public class LineUsageController {

    @Resource
    private LineUsageBiz biz;

    @Resource
    private LineUsageService service;

    /**
     * 更新线用量
     *
     * @param putLineUsageVo 更新线用量vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新线用量")
    public RestResult<String> update(@RequestBody @Valid LineUsagePutVo putLineUsageVo) {

        // 1、更新处理
        LineUsageModifyDto modifyDto = LineUsageMapper.INSTANCE.putVo2Dto(putLineUsageVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }



    /**
     * 分页查询线用量列表
     *
     * @param queryLineUsageVo 查询线用量vo
     * @return 线用量列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询线用量列表")
    public RestResult<List<LineUsageGetVo>> queryPage(@RequestBody @Valid LineUsageQueryVo queryLineUsageVo) {

        //1、信息转换处理
        LineUsageQueryDto queryLineUsageDto = LineUsageMapper.INSTANCE.queryVo2Dto(queryLineUsageVo);

        //2、查询处理
        PageInfo<LineUsageViewDto> pageInfo = biz.queryLineUsagePage(queryLineUsageDto);

        List<LineUsageGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = LineUsageMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询线用量详情
     *
     * @param id 线用量ID
     * @return 线用量信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据线用量ID查询线用量详情")
    public RestResult<LineUsageGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        LineUsage viewLineUsageDto = biz.queryById(id);
        if (viewLineUsageDto == null) {
            return RestResult.success(null);
        }

        LineUsageGetVo getLineUsageVo = LineUsageMapper.INSTANCE.entity2Vo(viewLineUsageDto);
        return RestResult.success(getLineUsageVo);
    }

    /**
     * 审核/反审核线用量
     *
     * @param auditVo 审核请求VO
     * @return 审核结果
     */
    @PutMapping("/audit")
    @Operation(summary = "审核/反审核线用量")
    public RestResult<String> audit(@RequestBody @Valid LineUsageAuditVo auditVo) {
        List<String> idList = new ArrayList<>();
        if (CollUtil.isNotEmpty(auditVo.getIdList())) {
            idList.addAll(auditVo.getIdList());
        }
        if (CharSequenceUtil.isNotBlank(auditVo.getId())) {
            idList.add(auditVo.getId());
        }
        if (CollUtil.isEmpty(idList)) {
            return RestResult.fail("请选择要审核的线用量");
        }

        Boolean auditFlg = service.auditLineUsage(idList, auditVo.getAuditStatus(), auditVo.getAuditRemark());
        String statusName = auditVo.getAuditStatus() == 2 ? "审核" : "反审核";
        return Boolean.TRUE.equals(auditFlg) ? RestResult.success(statusName + "成功") : RestResult.fail(statusName + "失败");
    }


    @PostMapping("/createLineUsage")
    @Operation(summary = "创建线用量")
    public RestResult<String> createLineUsage(@RequestBody LineUsagePostVo postVo) {
        if (StrUtil.isBlank(postVo.getModelId())) {
            return RestResult.fail("请选择款式");
        }
        service.createLineUsage(postVo.getModelId());
        return RestResult.success("操作成功");
    }

}
