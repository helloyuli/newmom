package com.cnatii.mom.product.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintViewDto;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.product.dto.add.ReportRecordAddDto;
import com.cnatii.mom.common.product.dto.modify.ReportRecordModifyDto;
import com.cnatii.mom.common.product.dto.query.ReportRecordQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportGroupCheckViewDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.product.biz.ReportRecordBiz;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.ReportRecordMapper;
import com.cnatii.mom.product.service.ModelAnalysisDispatchService;
import com.cnatii.mom.product.service.ReportRecordService;
import com.cnatii.mom.product.vo.input.*;
import com.cnatii.mom.product.vo.output.*;
import com.cnatii.mom.product.vo.query.ModelAnalysisDispatchProcessQueryVo;
import com.cnatii.mom.product.vo.query.ReportRecordMoreQueryVoV2;
import com.cnatii.mom.product.vo.query.ReportRecordQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 报工记录表 前端控制器
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE +"/report-record")
@Tag(name = "APP-报工记录表")
public class OutReportRecordController {

    @Resource
    private ReportRecordService reportRecordService;

    @Resource
    private ModelAnalysisDispatchService modelAnalysisDispatchService;

    @Resource
    private ReportRecordBiz biz;

    @PostMapping({"/queryList"})
    @Operation(summary = "报工详情查看-列表")
    public RestResult<List<ReportRecordGetVo>> queryList(@RequestBody @Valid ReportRecordQueryVo queryReportRecordVo) {

        if (CommonStringUtils.isEmpty(queryReportRecordVo.getId())) {
            throw new ServiceException("id不能为空");
        }
        List<ReportRecordViewDto> viewDtoList = reportRecordService.listByReportGroupId(queryReportRecordVo.getId());

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ReportRecordGetVo> getVoList = ReportRecordMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }

    @PostMapping({"/queryList/detail"})
    @Operation(summary = "APP-报工查询-详情")
    public RestResult<List<ReportRecordGetVo>> queryListDetail(@RequestBody @Valid ReportRecordQueryVo queryReportRecordVo) {

        //1、信息转换处理
        ReportRecordQueryDto queryReportRecordDto = ReportRecordMapper.INSTANCE.queryVo2Dto(queryReportRecordVo);

        List<ReportRecordViewDto> viewDtoList = reportRecordService.listDetail(queryReportRecordDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ReportRecordGetVo> getVoList = ReportRecordMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }

    @PostMapping({"/create/fenbao"})
    @Operation(summary = "APP-分包报工-报工提交")
    @RepeatSubmit
    public RestResult<String> addFenBao(@RequestBody @Valid ReportRecordFenbaoPostVo vo) {

        Boolean addFlg = reportRecordService.addFenBao(vo);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    @PostMapping({"/create/bianhao"})
    @Operation(summary = "APP-编号报工-报工提交")
    @RepeatSubmit
    public RestResult<String> addBianHao(@RequestBody ReportRecordBagPostVoV2 vo) {

        Boolean addFlg = reportRecordService.addBianHao(vo);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    @PostMapping({"/create/taBianhao"})
    @Operation(summary = "APP-编号报工-报工提交(同安)")
    @RepeatSubmit
    public RestResult<String> taAddBianHao(@RequestBody ReportRecordBianHaoPostVo vo) {

        Boolean addFlg = reportRecordService.taAddBianHao(vo);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    @DeleteMapping("/deleteById/{id}")
    @Operation(summary = "删除报工数据")
    public RestResult<String> deleteById(@PathVariable String id) {
        Boolean deleteFlg = reportRecordService.deleteById(id);
        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    @PostMapping({"/queryList/process"})
    @Operation(summary = "APP-报工查询-筛选工序")
    public RestResult<List<ReportRecordGetVo>> queryListProcess(@RequestBody @Valid ReportRecordQueryVo queryReportRecordVo) {

        //1、信息转换处理
        ReportRecordQueryDto queryReportRecordDto = ReportRecordMapper.INSTANCE.queryVo2Dto(queryReportRecordVo);

        // 新增数据权限, 非部门负责人只可以查看自己的数据
        if (!LoginHelper.isDeptLeader()) {
            queryReportRecordDto.setUserId(LoginHelper.getUserId());
        }

        List<ReportRecordViewDto> viewDtoList = reportRecordService.queryListProcess(queryReportRecordDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }

        List<ReportRecordGetVo> getVoList = ReportRecordMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);

    }

    @PostMapping({"/hanger/create"})
    @Operation(summary = "APP-车缝线外报工-报工提交")
    @RepeatSubmit
    public RestResult<String> hangerReportAdd(@RequestBody @Valid ReportRecordBagPostVoV2 vo) {
        Boolean addFlg = reportRecordService.hangerReportAdd(vo);
        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    @PostMapping({"/hanger/hangerReportPrompt"})
    @Operation(summary = "APP-车缝线外报工-报工提交二次校验")
    @RepeatSubmit
    public RestResult<ObjectNode> hangerReportPrompt(@RequestBody @Valid ReportRecordBagPostVoV2 vo) {
        return RestResult.success(reportRecordService.hangerReportPrompt(vo));
    }



    @PostMapping({"/hanger/dispatchCreate"})
    @Operation(summary = "APP-车缝线外报工-派工工序报工提交")
    @RepeatSubmit
    public RestResult<String> hangerDispatchReportAdd(@RequestBody @Valid ReportRecordBagPostVoV3 vo) {
        Boolean addFlg = reportRecordService.hangerDispatchReportAdd(vo);
        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }



    @PostMapping({"/hanger/processList"})
    @Operation(summary = "APP-车缝线外报工-报工查询")
    public RestResult<List<BaoGongGetVo>> queryHangerProcessList(@RequestBody ReportRecordMoreQueryVoV2 vo) {
        // 放入用户id
        vo.setUserId(LoginHelper.getUserId());
        List<BaoGongGetVo> list = reportRecordService.queryHangerProcessList(vo);
        return RestResult.success(list);
    }


    @PostMapping({"/other/print-query"})
    @Operation(summary = "APP-编号,裁片,印绣花-查询")
    public RestResult<List<InstructFormPrintViewDto>> queryPrintListOther(@RequestBody @Valid ReportRecordQueryVo queryReportRecordVo) {

        ReportRecordQueryDto queryReportRecordDto = ReportRecordMapper.INSTANCE.queryVo2Dto(queryReportRecordVo);

        return RestResult.success(reportRecordService.queryPrintListOther(queryReportRecordDto));
    }


    /**
     *  扫码编号查询
     *
     * @param queryReportRecordVo 查询参数
     * @return {@link RestResult }<{@link List }<{@link InstructFormPrintViewDto }>>
     */
    @PostMapping({"/other/ref-print-query"})
    @Operation(summary = "APP-编号查询")
    public RestResult<List<InstructFormPrintViewDto>> refQueryPrintList(@RequestBody @Valid ReportRecordQueryVo queryReportRecordVo) {

        ReportRecordQueryDto queryReportRecordDto = ReportRecordMapper.INSTANCE.queryVo2Dto(queryReportRecordVo);

        return RestResult.success(reportRecordService.refQueryPrintList(queryReportRecordDto));
    }


    @PostMapping({"/other/print-queryBianHao"})
    @Operation(summary = "APP-编号查询")
    public RestResult<List<InstructFormPrintViewDto>> queryPrintBianHaoList(@RequestBody @Valid ReportRecordQueryVo queryReportRecordVo) {

        ReportRecordQueryDto queryReportRecordDto = ReportRecordMapper.INSTANCE.queryVo2Dto(queryReportRecordVo);

        return RestResult.success(reportRecordService.queryPrintBianHaoList(queryReportRecordDto));
    }

    @PostMapping({"/page/bianhao"})
    @Operation(summary = "APP-编号报工查询")
    public RestResult<List<ReportRecordBHGetVo>> queryPageBianHao(@RequestBody @Valid ReportRecordQueryVo queryReportRecordVo) {

        //1、信息转换处理
        ReportRecordQueryDto queryReportRecordDto = ReportRecordMapper.INSTANCE.queryVo2Dto(queryReportRecordVo);

        // 只可以查看自己的数据
        queryReportRecordDto.setUserId(LoginHelper.getUserId());


        //3、查询处理
        PageInfo<ReportRecordBHGetVo> pageInfo = reportRecordService.queryPageBianHao(queryReportRecordDto);

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(pageInfo.getList(), page);
    }

    @PostMapping({"/page/taBianhao"})
    @Operation(summary = "APP-(同安)编号报工查询")
    public RestResult<List<ReportRecordGetVo>> queryPageTaBianHao(@RequestBody @Valid ReportRecordQueryVo queryReportRecordVo) {

        //1、信息转换处理
        ReportRecordQueryDto queryReportRecordDto = ReportRecordMapper.INSTANCE.queryVo2Dto(queryReportRecordVo);

        // 只可以查看自己的数据
        queryReportRecordDto.setUserId(LoginHelper.getUserId());


        //3、查询处理
        PageInfo<ReportRecordGetVo> pageInfo = reportRecordService.queryPageTaBianHao(queryReportRecordDto);
        if (pageInfo == null){
            return RestResult.success(null);
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(pageInfo.getList(), page);
    }

    @PostMapping({"/page/hanger"})
    @Operation(summary = "APP-车缝报工查询")
    public RestResult<List<ReportRecordBHGetVo>> queryPageHanger(@RequestBody @Valid ReportRecordQueryVo queryReportRecordVo) {
        //1、信息转换处理
        ReportRecordQueryDto queryReportRecordDto = ReportRecordMapper.INSTANCE.queryVo2Dto(queryReportRecordVo);

        // 只可以查看自己的数据
        queryReportRecordDto.setUserId(LoginHelper.getUserId());


        //3、查询处理
        PageInfo<ReportRecordBHGetVo> pageInfo = reportRecordService.queryPageHanger(queryReportRecordDto);

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(pageInfo.getList(), page);
    }

    @PostMapping({"/page/dispatchHanger"})
    @Operation(summary = "APP-车缝报工查询(派工查询)")
    public RestResult<DispatchBaoGongGetVo> queryDispatchHanger(@RequestBody @Valid ReportRecordQueryVo queryReportRecordVo) {
        //1、信息转换处理
        ReportRecordQueryDto queryReportRecordDto = ReportRecordMapper.INSTANCE.queryVo2Dto(queryReportRecordVo);
//
//        // 只可以查看自己的数据
//        queryReportRecordDto.setUserId(LoginHelper.getUserId());

        //3、查询处理
        DispatchBaoGongGetVo dispatchBaoGongGetVo = reportRecordService.queryDispatchHanger(queryReportRecordDto);
        return RestResult.success(dispatchBaoGongGetVo);
    }


    @PostMapping({"/list/dispatchHangerDetail"})
    @Operation(summary = "APP-车缝报工查询(派工明细查询)")
    public RestResult<List<ReportRecordNewGetVo>> listDispatchHangerDetail(@RequestBody @Valid ReportRecordQueryVo queryReportRecordVo) {
        //1、信息转换处理
        ReportRecordQueryDto queryReportRecordDto = ReportRecordMapper.INSTANCE.queryVo2Dto(queryReportRecordVo);
        //3、查询处理
        List<ReportRecordNewGetVo> dispatchHangerDetailList= reportRecordService.listDispatchHangerDetail(queryReportRecordDto);
        return RestResult.success(dispatchHangerDetailList);
    }


    @PostMapping({"/page/dispatchHangerDetail"})
    @Operation(summary = "APP-车缝报工查询(派工明细查询)")
    public RestResult<List<ReportRecordNewGetVo>> pageDispatchHangerDetail(@RequestBody @Valid ReportRecordQueryVo queryReportRecordVo) {
        //1、信息转换处理
        ReportRecordQueryDto queryReportRecordDto = ReportRecordMapper.INSTANCE.queryVo2Dto(queryReportRecordVo);
        //3、查询处理
        PageInfo<ReportRecordNewGetVo> pageInfo  = reportRecordService.pageDispatchHangerDetail(queryReportRecordDto);
        if (pageInfo == null){
            return RestResult.success( null);
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);

        return RestResult.success(pageInfo.getList(),page);
    }


    @PostMapping({"/resubmit"})
    @Operation(summary = "APP-车缝报工(明细编辑重新提交)")
    public RestResult<String> resubmit(@RequestBody ReportRecordPutVo reportRecordPutVo) {
        //1、信息转换处理
        ReportRecordModifyDto recordModifyDto = ReportRecordMapper.INSTANCE.putVo2Dto(reportRecordPutVo);

        //3、查询处理
       Boolean resubmitFlg =  reportRecordService.resubmit(recordModifyDto);
        return resubmitFlg ? RestResult.success("提交成功") : RestResult.fail("提交失败");
    }

    /**
     * 查询今日出库报告记录
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link ReportRecordBHGetVo }>>
     */
    @PostMapping("/taQueryTodayOutLineReportRecord")
    @Operation(summary = "APP-查询当天车缝线外报工明细(同安)")
    public RestResult<List<ReportRecordNewGetVo>> taQueryTodayOutLineReportRecord(@RequestBody @Valid ReportRecordQueryVo queryVo){
        ReportRecordQueryDto queryReportRecordDto = ReportRecordMapper.INSTANCE.queryVo2Dto(queryVo);
        List<ReportRecordNewGetVo> record = reportRecordService.taQueryTodayOutLineReportRecord(queryReportRecordDto);
        return RestResult.success(record);
    }


    @PostMapping({"/page/taHanger"})
    @Operation(summary = "APP-车缝报工查询")
    public RestResult<List<ReportRecordTaHangerGetVo>> taQueryPageHanger(@RequestBody @Valid ReportRecordQueryVo queryReportRecordVo) {
        //1、信息转换处理
        ReportRecordQueryDto queryReportRecordDto = ReportRecordMapper.INSTANCE.queryVo2Dto(queryReportRecordVo);

        // 只可以查看自己的数据
        queryReportRecordDto.setUserId(LoginHelper.getUserId());


        //3、查询处理
        PageInfo<ReportRecordTaHangerGetVo> pageInfo = reportRecordService.taQueryPageHanger(queryReportRecordDto);
        if (pageInfo == null){
            return RestResult.success(null);
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(pageInfo.getList(), page);
    }


    @PostMapping({"/updateReportCount"})
    @Operation(summary = "APP-车缝报工编辑报工数量")
    public RestResult<String> updateReportCount(@RequestBody @Valid ReportRecordPutVo putVo) {

        ReportRecordModifyDto modifyDto = ReportRecordModifyDto.builder().id(putVo.getId()).reportCount(putVo.getReportCount()).build();
        Boolean updateFlg = biz.update(modifyDto);
        return updateFlg ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }

    @PostMapping({"/recordCancel"})
    @Operation(summary = "APP-车缝报工取消报工")
    public RestResult<String> recordCancel(@RequestBody @Valid ReportRecordPutVo putVo) {
        ReportRecordModifyDto recordModifyDto = ReportRecordMapper.INSTANCE.putVo2Dto(putVo);
        Boolean cancelFlg = reportRecordService.recordCancel(recordModifyDto);
        return cancelFlg ? RestResult.success("取消成功") : RestResult.fail("取消失败");
    }



    /**
     * 查询今日出库报告记录
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link ReportRecordBHGetVo }>>
     */
    @PostMapping("/queryTodayOutLineReportRecord")
    @Operation(summary = "APP-查询当天车缝线外报工明细")
    public RestResult<List<ReportRecordBHGetVo>> queryTodayOutLineReportRecord(@RequestBody @Valid ReportRecordQueryVo queryVo){
        ReportRecordQueryDto queryReportRecordDto = ReportRecordMapper.INSTANCE.queryVo2Dto(queryVo);
        List<ReportRecordBHGetVo> record = reportRecordService.queryTodayOutLineReportRecord(queryReportRecordDto);
        return RestResult.success(record);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除车缝线外报工记录表")
    public RestResult<String> delete(@RequestBody ReportRecordPutVo putVo) {
        Boolean deleteFlg = reportRecordService.delete(putVo.getId());
        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    @PostMapping({"/page/process"})
    @Operation(summary = "APP-线外报工工序查询-分页")
    public RestResult<List<InstructFormPrintViewDto>> queryPageProcess(@RequestBody @Valid ReportRecordQueryVo queryReportRecordVo) {

        //1、信息转换处理
        ReportRecordQueryDto queryReportRecordDto = ReportRecordMapper.INSTANCE.queryVo2Dto(queryReportRecordVo);

        //3、查询处理
        PageInfo<InstructFormPrintViewDto> pageInfo = reportRecordService.queryPageProcess(queryReportRecordDto);

        List<InstructFormPrintViewDto> viewDtoList = pageInfo.getList();

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(viewDtoList, page);
    }

    @PostMapping({"/page/process/detail"})
    @Operation(summary = "APP-线外报工工序查询-详情")
    public RestResult<List<ReportRecordGetVo>> queryPageProcessDetail(@RequestBody @Valid ReportRecordQueryVo queryReportRecordVo) {

        //1、信息转换处理
        ReportRecordQueryDto queryReportRecordDto = ReportRecordMapper.INSTANCE.queryVo2Dto(queryReportRecordVo);

        //3、查询处理
        List<ReportRecordViewDto> viewDtoList = reportRecordService.queryPageProcessDetail(queryReportRecordDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }

        List<ReportRecordGetVo> getVoList = ReportRecordMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 配片报工提交
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/submitPartFitting")
    @Operation(summary = "APP-配片报工提交")
    public RestResult<String> submitPartFitting(@RequestBody ReportRecordPostVo postVo){
        ReportRecordAddDto addDto = ReportRecordMapper.INSTANCE.postVo2Dto(postVo);
        reportRecordService.submitPartFitting(addDto);
        return RestResult.success("提交成功");
    }


    @PostMapping("/queryReportList")
    @Operation(summary = "APP-查询配片报工记录")
    public RestResult<List<ReportRecordGetVo>> queryReportList(@RequestBody ReportRecordQueryVo queryVo){
        ReportRecordQueryDto queryDto = ReportRecordMapper.INSTANCE.queryVo2Dto(queryVo);
        List<ReportRecordViewDto> viewDtoList = reportRecordService.queryReportList(queryDto);
        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ReportRecordGetVo> getVoList = ReportRecordMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }

    @PostMapping("/queryFinalCheckList")
    @Operation(summary = "APP-总检报工记录")
    public RestResult<List<ReportGroupCheckViewDto>> queryGroupVsFinalCheckList(@RequestBody ReportRecordQueryVo vo) {
        ReportRecordQueryDto dto = ReportRecordMapper.INSTANCE.queryVo2Dto(vo);
        List<ReportGroupCheckViewDto> result = reportRecordService.queryGroupVsTotalCheck(dto);
        return RestResult.success(result);
    }


    @PostMapping({"/hanger/dispatchProcessList"})
    @Operation(summary = "APP-车缝线外报工-派工工序报工查询")
    public RestResult<DispatchBaoGongGetVo> queryDispatchProcessList(@RequestBody ModelAnalysisDispatchProcessQueryVo vo) {
        // 放入用户id
        DispatchBaoGongGetVo list = modelAnalysisDispatchService.queryDispatchProcessList(vo);
        return RestResult.success(list);
    }


}
