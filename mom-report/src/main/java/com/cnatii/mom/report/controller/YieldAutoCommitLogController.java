package com.cnatii.mom.report.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.common.StatusEnum;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.common.report.dto.query.YieldAutoCommitLogQueryDto;
import com.cnatii.mom.common.report.dto.view.YieldAutoCommitLogViewDto;
import com.cnatii.mom.report.biz.YieldAutoCommitLogBiz;
import com.cnatii.mom.report.mapper.PageMapper;
import com.cnatii.mom.report.mapper.YieldAutoCommitLogMapper;
import com.cnatii.mom.report.service.YieldAutoCommitLogService;
import com.cnatii.mom.report.vo.input.YieldAutoCommitLogModifyStateVo;
import com.cnatii.mom.report.vo.output.YieldAutoCommitLogGetVo;
import com.cnatii.mom.report.vo.query.YieldAutoCommitLogQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author zhuangwj
 * @since 2024-11-28
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/yield-auto-commit-log")
@Tag(name = "自动提交报工")
public class YieldAutoCommitLogController {

    private final YieldAutoCommitLogBiz biz;
    @Resource
    private YieldAutoCommitLogService service;

    @Autowired(required = false)
    public YieldAutoCommitLogController(YieldAutoCommitLogBiz biz) {
        this.biz = biz;
    }

    /**
     * 解锁冻结的产量数据
     *
     * @param
     * @return 更新结果
     */
    @PostMapping("/modifyStatus")
    @Operation(summary = "提交产量")
    public RestResult<String> modifyStatus(@RequestBody @Valid YieldAutoCommitLogModifyStateVo vo) {
        service.modifyStatus(vo);
        return RestResult.success("解锁成功");
    }

    /**
     * 分页查询列表
     *
     * @param queryYieldAutoCommitLogVo 查询vo
     * @return 列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询列表")
    public RestResult<List<YieldAutoCommitLogGetVo>> queryPage(@RequestBody @Valid YieldAutoCommitLogQueryVo queryYieldAutoCommitLogVo) {

        //1、信息转换处理
        YieldAutoCommitLogQueryDto queryYieldAutoCommitLogDto = YieldAutoCommitLogMapper.INSTANCE.queryVo2Dto(queryYieldAutoCommitLogVo);

        //2、查询处理
        PageInfo<YieldAutoCommitLogViewDto> pageInfo = biz.queryYieldAutoCommitLogPage(queryYieldAutoCommitLogDto);

        List<YieldAutoCommitLogGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = YieldAutoCommitLogMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
            for (YieldAutoCommitLogGetVo yieldAutoCommitLogGetVo : getVoList) {
                yieldAutoCommitLogGetVo.setLogStatusName(StatusEnum.getNameByCode(yieldAutoCommitLogGetVo.getLogStatus()));
            }
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


}
