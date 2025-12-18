package com.cnatii.mom.report.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.common.report.dto.query.HangerReceiveSummaryQueryDto;
import com.cnatii.mom.common.report.dto.view.HangerReceiveSummaryViewDto;
import com.cnatii.mom.report.biz.HangerReceiveSummaryBiz;
import com.cnatii.mom.report.entity.HangerReceiveSummary;
import com.cnatii.mom.report.mapper.PageMapper;
import com.cnatii.mom.report.service.HangerReceiveSummaryService;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 吊挂领裁数
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-30
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/hanger-receive-summary")
@Tag(name = "吊挂领裁数")
public class HangerReceiveSummaryController {
    @Resource
    private HangerReceiveSummaryService service;

    @Resource
    private HangerReceiveSummaryBiz hangerReceiveSummaryBiz;

    /**
     * 同步吊挂领裁数
     *
     * @param dto 修改数据
     * @return 列表
     */
    @PostMapping("/sync")
    @Operation(summary = "同步吊挂领裁数")
    public RestResult<String> syncReceiveSummary(@RequestBody @Valid HangerReceiveSummaryViewDto dto) {
        HangerReceiveSummary data = service.syncReceiveSummary(dto.getId());
        return RestResult.success("同步成功，领裁数为：" + data.getNum());
    }

    /**
     * 校正吊挂领裁数
     *
     * @param dto 修改数据
     * @return 列表
     */
    @PostMapping("/modify")
    @Operation(summary = "校正吊挂领裁数")
    public RestResult<String> queryPage(@RequestBody @Valid HangerReceiveSummaryViewDto dto) {
        service.modify(dto);
        return RestResult.success("校正成功");
    }

    /**
     * 分页查询列表
     *
     * @param queryDto 查询vo
     * @return 列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询吊挂领裁数列表")
    public RestResult<List<HangerReceiveSummaryViewDto>> queryPage(@RequestBody @Valid HangerReceiveSummaryQueryDto queryDto) {
        //2、查询处理
        PageInfo<HangerReceiveSummaryViewDto> pageInfo = service.queryHangerReceiveSummaryPage(queryDto);

        List<HangerReceiveSummaryViewDto> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = pageInfo.getList();
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        for (HangerReceiveSummaryViewDto data : getVoList) {
            data.setIsCorrectionDisplay(data.getIsCorrection() ? "已校正" : "否");
        }
        return RestResult.success(getVoList, page);
    }



    /**
     * 分页查询列表
     *
     * @param queryDto 查询vo
     * @return 列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询吊挂领裁数列表")
    public RestResult<List<HangerReceiveSummaryViewDto>> queryList(@RequestBody HangerReceiveSummaryQueryDto queryDto) {
        return RestResult.success(hangerReceiveSummaryBiz.queryList(queryDto));
    }

}
