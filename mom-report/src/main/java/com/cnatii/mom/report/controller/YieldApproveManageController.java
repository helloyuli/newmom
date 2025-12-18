package com.cnatii.mom.report.controller;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.report.async.YieldApproveAsync;
import com.cnatii.mom.report.service.YieldApproveManageService;
import com.cnatii.mom.report.vo.input.YieldApproveAddVo;
import com.cnatii.mom.report.vo.input.YieldApproveModifyArticleNoVo;
import com.cnatii.mom.report.vo.input.YieldApproveModifyBillDateVo;
import com.cnatii.mom.report.vo.input.YieldApproveModifyStateVo;
import com.cnatii.mom.report.vo.output.YieldApproveUndoneVo;
import com.cnatii.mom.report.vo.query.YieldApproveDisableProcessQueryVo;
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

import java.util.List;

/**
 * <p>
 * 吊挂产量
 * </p>
 *
 * @author zhuangwj
 * @since 2024-09-03
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/yieldApproveManage")
@Tag(name = "产量上报管理")
public class YieldApproveManageController {
    @Resource
    private YieldApproveManageService service;
    @Resource
    private YieldApproveAsync yieldApproveAsync;

    /**
     * 禁用工序产量上报查询
     */
    @PostMapping("/queryDisableProcess")
    @Operation(summary = "禁用工序产量上报查询")
    public RestResult<List<YieldApproveUndoneVo>> queryDisableProcess(@RequestBody @Valid YieldApproveDisableProcessQueryVo queryVo) {
        return RestResult.success(service.queryDisableProcess(queryVo));
    }

    /**
     * 产量上报工资系统
     */
    @PostMapping("/syncWageYield")
    @Operation(summary = "产量上报工资系统")
    public RestResult<String> syncWageYield() {
        yieldApproveAsync.syncWageYield();
        return RestResult.success("同步成功,请稍后查看");
    }

    /**
     * 清空禁用工序报工产量
     */
    @PostMapping("/clearDisableProcessData")
    @Operation(summary = "清空禁用工序报工产量")
    public RestResult<String> clearDisableProcessData(@RequestBody @Valid YieldApproveUndoneVo vo) {
        service.clearDisableProcessData(vo);
        return RestResult.success("清空成功");
    }

    /**
     * 产量上报管理接口
     */
    @PostMapping("/manageYieldApprove")
    @Operation(summary = "产量上报管理接口")
    public RestResult<Boolean> manageYieldApprove(@RequestBody @Valid YieldApproveAddVo addVo) {
        return RestResult.success(service.manageYieldApprove(addVo));
    }

    /**
     * 反审核产量
     *
     * @param batchPutVo 批量更新吊挂产量上报表vo
     * @return 更新结果
     */
    @PostMapping("/antiReview")
    @Operation(summary = "反审核")
    public RestResult<String> antiReview(@RequestBody @Valid YieldApproveModifyStateVo batchPutVo) {
        service.antiReview(batchPutVo);
        return RestResult.success("提交成功");
    }

    /**
     * 修改账单日
     *
     * @param vo
     * @return 更新结果
     */
    @PostMapping("/modifyBillDate")
    @Operation(summary = "修改账单日")
    public RestResult<String> modifyBillDate(@RequestBody @Valid YieldApproveModifyBillDateVo vo) {
        service.modifyBillDate(vo);
        return RestResult.success("修改成功");
    }

    /**
     * 修改货号
     *
     * @param vo
     * @return 更新结果
     */
    @PostMapping("/modifyArticleNo")
    @Operation(summary = "修改货号")
    public RestResult<String> modifyArticleNo(@RequestBody @Valid YieldApproveModifyArticleNoVo vo) {
        service.modifyArticleNo(vo);
        return RestResult.success("修改成功");
    }

}
