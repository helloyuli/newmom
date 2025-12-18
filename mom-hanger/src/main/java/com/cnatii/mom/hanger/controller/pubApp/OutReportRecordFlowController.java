package com.cnatii.mom.hanger.controller.pubApp;

import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.query.ReportRecordFlowQueryDto;
import com.cnatii.mom.hanger.biz.ReportRecordFlowBiz;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.ReportRecordFlowMapper;
import com.cnatii.mom.hanger.service.ReportRecordFlowService;
import com.cnatii.mom.hanger.vo.output.ReportRecordFlowOneLevelGetVo;
import com.cnatii.mom.hanger.vo.output.ReportRecordQueryGetVo;
import com.cnatii.mom.hanger.vo.query.ReportRecordFlowQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 线外单件流报工表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2025-03-19
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/report-record-flow")
@Tag(name = "APP-线外单件流报工控制器")
public class OutReportRecordFlowController {

    private final ReportRecordFlowBiz biz;
    private final ReportRecordFlowService service;

    @Autowired(required = false)
    public OutReportRecordFlowController(ReportRecordFlowBiz biz, ReportRecordFlowService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 分页查询线外单件流报工表列表
     *
     * @param queryReportRecordFlowVo 查询线外单件流报工表vo
     * @return 线外单件流报工表列表
     */
    @PostMapping("/reportPage")
    @Operation(summary = "app查询报工列表")
    public RestResult<List<ReportRecordFlowOneLevelGetVo>> reportPage(@RequestBody @Valid ReportRecordFlowQueryVo queryReportRecordFlowVo) {

        //1、信息转换处理
        //2、查询处理
        PageInfo<ReportRecordFlowOneLevelGetVo> pageInfo = service.reportPage(ReportRecordFlowMapper.INSTANCE.queryVo2Dto(queryReportRecordFlowVo));

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(pageInfo.getList(), page);
    }

    /**
     * 查询今日报工记录
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link ReportRecordQueryGetVo }>>
     */
    @PostMapping("/queryByProcessName")
    @Operation(summary = "APP-根据工序名称查询报工明细")
    public RestResult<List<ReportRecordQueryGetVo>> queryTodayOutLineReportRecord(@RequestBody @Valid ReportRecordFlowQueryVo queryVo){
        ReportRecordFlowQueryDto QueryDto = ReportRecordFlowMapper.INSTANCE.queryVo2Dto(queryVo);

        List<ReportRecordQueryGetVo> result = service.queryTodayOutLineReportRecord(QueryDto);
        return RestResult.success(result);
    }

    /**
     * 删除指定货号下的所有报工记录
     *
     * @param id
     * @return 操作结果
     */
    @DeleteMapping("/deleteByArticleNo/{id}")
    @Operation(summary = "APP-根据ID主键删除该货号下的相应报工记录")
    public RestResult<String> delete(@PathVariable String id) {

        boolean deleteFlg = service.deleteByArticleNo(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


}
