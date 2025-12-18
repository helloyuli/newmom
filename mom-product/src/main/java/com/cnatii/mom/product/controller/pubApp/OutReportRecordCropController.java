package com.cnatii.mom.product.controller.pubApp;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.product.dto.query.ReportRecordCropQueryDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.ReportRecordCropMapper;
import com.cnatii.mom.product.service.ReportRecordCropService;
import com.cnatii.mom.product.vo.input.ReportRecordBagPostVoV2;
import com.cnatii.mom.product.vo.output.BaoGongGetVo;
import com.cnatii.mom.product.vo.output.CombinedPrintProcessVO;
import com.cnatii.mom.product.vo.output.ReportRecordCkxwGetVo;
import com.cnatii.mom.product.vo.output.ReportRecordPTGetVo;
import com.cnatii.mom.product.vo.query.CombinedPrintProcessRequestvo;
import com.cnatii.mom.product.vo.query.ReportRecordCropQueryVo;
import com.cnatii.mom.product.vo.query.ReportRecordMoreQueryVoV2;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 配套线外报工记录表 前端控制器
 * </p>
 *
 * @author liyang
 * @since 2024-05-10
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/report-record-crop")
@Tag(name = "APP-配套线外报工记录表")
public class OutReportRecordCropController {

    private final ReportRecordCropService recordCropService;

    @Autowired(required = false)
    public OutReportRecordCropController(ReportRecordCropService recordCropService) {
        this.recordCropService = recordCropService;
    }

    @PostMapping({"/process-query"})
    @Operation(summary = "APP-配套线外报工-工序查询")
    public RestResult<List<BaoGongGetVo>> queryProcessList(@RequestBody ReportRecordMoreQueryVoV2 vo) {
        vo.setUserId(LoginHelper.getUserId());
        List<BaoGongGetVo> list = recordCropService.queryProcessList(vo);
        return RestResult.success(list);
    }

    @PostMapping({"/create"})
    @Operation(summary = "APP-配套线外报工-报工提交")
    @RepeatSubmit
    public RestResult<String> add(@RequestBody @Valid ReportRecordBagPostVoV2 vo) {
        Boolean addFlg = recordCropService.add(vo);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    @PostMapping({"/page"})
    @Operation(summary = "APP-配套线外报工查询")
    public RestResult<List<ReportRecordPTGetVo>> queryPage(@RequestBody @Valid ReportRecordCropQueryVo queryVo) {

        //1、信息转换处理
        ReportRecordCropQueryDto queryDto = ReportRecordCropMapper.INSTANCE.queryVo2Dto(queryVo);
        // 只可以查看自己的数据
        queryDto.setUserId(LoginHelper.getUserId());
        //3、查询处理
        PageInfo<ReportRecordPTGetVo> pageInfo = recordCropService.queryPage(queryDto);
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(pageInfo.getList(), page);
    }

    @PostMapping("/combined-print-process")
    @Operation(summary = "APP-配套线外报工-关联包及工序查询2(优化)")
    public RestResult<CombinedPrintProcessVO> getCombinedPrintProcess(@RequestBody CombinedPrintProcessRequestvo requestVo) {
        if (requestVo.getQueryDto() == null || StringUtils.isBlank(requestVo.getQueryDto().getPrintId())) {
            return RestResult.fail("非票不能为空");
        }
        ReportRecordMoreQueryVoV2 moreQueryVo = requestVo.getMoreQueryVo();
        if (moreQueryVo == null) {
            moreQueryVo = new ReportRecordMoreQueryVoV2();
        }
        moreQueryVo.setUserId(LoginHelper.getUserId());

        CombinedPrintProcessVO result = recordCropService.getCombinedPrintProcess(requestVo.getQueryDto().getPrintId(), moreQueryVo);

        return RestResult.success(result);
    }
    @PostMapping("/combined-print-process2")
    @Operation(summary = "APP-配套线外报工-关联包及工序查询2(优化)")
    public RestResult<CombinedPrintProcessVO> getCombinedPrintProcess2(@RequestBody CombinedPrintProcessRequestvo requestVo) {

        return RestResult.success(new CombinedPrintProcessVO());
    }

    @PostMapping({"/queryNewPage"})
    @Operation(summary = "APP-配套线外报工修改")
    public RestResult<List<ReportRecordPTGetVo>> queryNewPage(@RequestBody @Valid ReportRecordCropQueryVo queryVo) {

        //1、信息转换处理
        ReportRecordCropQueryDto queryDto = ReportRecordCropMapper.INSTANCE.queryVo2Dto(queryVo);

        // 只可以查看自己的数据
        queryDto.setUserId(LoginHelper.getUserId());

        //3、查询处理
        PageInfo<ReportRecordPTGetVo> pageInfo = recordCropService.queryNewPage(queryDto);

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(pageInfo.getList(), page);
    }


    @DeleteMapping({"/delete/{id}"})
    @Operation(summary = "APP-配套线外报工-删除报工")
    public RestResult<String> delete(@PathVariable String id) {
        Boolean deleteFlg = recordCropService.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    @PostMapping({"/warehouseOfflineReporQuery"})
    @Operation(summary = "APP-仓库线外报工顺序号查询")
    public RestResult<List<ReportRecordCkxwGetVo>> warehouseOfflineReporQuery(@RequestBody @Valid ReportRecordCropQueryVo queryVo) {
        return RestResult.success(recordCropService.warehouseOfflineReporQuery(queryVo));
    }


    @PostMapping({"/warehouseOfflineReporCreate"})
    @Operation(summary = "APP-仓库线外报工-提交")
    @RepeatSubmit()
    public RestResult<String> warehouseOfflineReporCreate(@RequestBody @Valid ReportRecordCropQueryVo queryVo) {
        return recordCropService.warehouseOfflineReporCreate(queryVo) ? RestResult.success("报工成功") : RestResult.fail("报工失败");
    }


}
