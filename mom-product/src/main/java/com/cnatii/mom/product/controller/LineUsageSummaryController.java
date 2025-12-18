package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.text.CharSequenceUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.modify.LineUsageSummaryModifyDto;
import com.cnatii.mom.common.product.dto.query.LineUsageSummaryQueryDto;
import com.cnatii.mom.common.product.dto.view.LineUsageSummaryViewDto;
import com.cnatii.mom.product.biz.LineUsageSummaryBiz;
import com.cnatii.mom.product.mapper.LineUsageSummaryMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.LineUsageSummaryService;
import com.cnatii.mom.product.vo.input.LineUsageSummaryAuditPutVo;
import com.cnatii.mom.product.vo.input.LineUsageSummaryModifyPutVo;
import com.cnatii.mom.product.vo.input.LineUsageSummaryPutVo;
import com.cnatii.mom.product.vo.output.LineUsageSummaryGetVo;
import com.cnatii.mom.product.vo.query.LineUsageSummaryQueryVo;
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
 * 线用量核算 前端控制器
 * </p>
 *
 * @author hucj
 * @since 2025-11-05
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/line-usage-summary")
@Tag(name = "线用量核算")
public class LineUsageSummaryController {

    @Resource
    private LineUsageSummaryBiz biz;
    @Resource
    private LineUsageSummaryService service;

    /**
     * 更新线用量核算
     *
     * @param putLineUsageSummaryVo 更新线用量核算vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新线用量核算")
    public RestResult<String> update(@RequestBody @Valid LineUsageSummaryPutVo putLineUsageSummaryVo) {

        // 1、更新处理
        LineUsageSummaryModifyDto modifyDto = LineUsageSummaryMapper.INSTANCE.putVo2Dto(putLineUsageSummaryVo);

        Boolean updateFlg = biz.update(modifyDto);

        return Boolean.TRUE.equals(updateFlg) ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    @PutMapping("/modifyIncreasingAmount")
    @Operation(summary = "批量修改增量")
    public RestResult<String> modifyIncreasingAmount(@RequestBody @Valid LineUsageSummaryModifyPutVo modifyDto) {

        Boolean updateFlg = service.modifyIncreasingAmount(modifyDto.getIdList(), modifyDto.getIncreasingAmount());

        return Boolean.TRUE.equals(updateFlg) ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    @PutMapping("/audit")
    @Operation(summary = "审核线用量核算")
    public RestResult<String> audit(@RequestBody @Valid LineUsageSummaryAuditPutVo auditPutVo) {
        List<String> idList = new ArrayList<>();
        if (CharSequenceUtil.isNotBlank(auditPutVo.getId())) {
            idList.add(auditPutVo.getId());
        }
        if (CollUtil.isNotEmpty(auditPutVo.getIdList())) {
            idList.addAll(auditPutVo.getIdList());
        }
        if (CollUtil.isEmpty(idList)) {
            return RestResult.fail("请选择要审核的线用量");
        }

        Boolean updateFlg = service.audit(idList, auditPutVo.getAuditStatus());

        return Boolean.TRUE.equals(updateFlg) ? RestResult.success("审核成功") : RestResult.fail("审核失败");
    }


    /**
     * 分页查询线用量核算列表
     *
     * @param queryLineUsageSummaryVo 查询线用量核算vo
     * @return 线用量核算列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询线用量核算列表")
    public RestResult<List<LineUsageSummaryGetVo>> queryPage(@RequestBody @Valid LineUsageSummaryQueryVo queryLineUsageSummaryVo) {

        //1、信息转换处理
        LineUsageSummaryQueryDto queryLineUsageSummaryDto = LineUsageSummaryMapper.INSTANCE.queryVo2Dto(queryLineUsageSummaryVo);

        //2、查询处理
        PageInfo<LineUsageSummaryViewDto> pageInfo = biz.queryLineUsageSummaryPage(queryLineUsageSummaryDto);

        List<LineUsageSummaryGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = LineUsageSummaryMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

}
