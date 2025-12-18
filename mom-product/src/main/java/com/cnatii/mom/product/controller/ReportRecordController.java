package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson2.JSONObject;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintViewDto;
import com.cnatii.mom.common.entity.vo.DynamicTableTitleVo;
import com.cnatii.mom.common.enums.crop.InspectTypeEnum;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.query.ReportRecordQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.product.biz.ReportRecordBiz;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.ReportRecordMapper;
import com.cnatii.mom.product.service.ReportRecordService;
import com.cnatii.mom.product.vo.input.*;
import com.cnatii.mom.product.vo.output.BaoGongGetVo;
import com.cnatii.mom.product.vo.output.ReportRecordBHGetVo;
import com.cnatii.mom.product.vo.output.ReportRecordGetVo;
import com.cnatii.mom.product.vo.query.ReportRecordMoreQueryVoV2;
import com.cnatii.mom.product.vo.query.ReportRecordQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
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
@RequestMapping("/report-record")
@Tag(name = "报工记录表")
public class ReportRecordController {

    @Resource
    private ReportRecordService reportRecordService;
    @Resource
    private ReportRecordBiz biz;


    /**
     * 分页查询报工记录表列表
     *
     * @param queryReportRecordVo 查询报工记录表vo
     * @return 报工记录表列表
     */
    @PostMapping("/queryReport")
    @Operation(summary = "报工查询报表")
    public RestResult<List<ReportRecordGetVo>> queryReport(@RequestBody @Valid ReportRecordQueryVo queryReportRecordVo) {
        //1、信息转换处理
        ReportRecordQueryDto queryReportRecordDto = ReportRecordMapper.INSTANCE.queryVo2Dto(queryReportRecordVo);
        // 只查询车缝线外报工的数据
        queryReportRecordDto.setReportType(InspectTypeEnum.HANGER_LINE_OUT.getCode());
        //3、查询处理
        PageInfo<ReportRecordViewDto> pageInfo = reportRecordService.queryReportRecordPage(queryReportRecordDto);

        List<ReportRecordGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ReportRecordMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        List<TotalVO> totalList = new ArrayList<>(1);
        if (CollUtil.isNotEmpty(getVoList)) {
            totalList.add(TotalVO.builder()
                    .title("报工总计")
                    .number(String.valueOf(getVoList.stream().filter(f -> f.getReportCount() != null).mapToInt(ReportRecordGetVo::getReportCount).sum()))
                    .build());
        }
        return RestResult.success(getVoList, page, totalList);
    }

    /**
     * 分页查询报工记录表列表
     *
     * @param queryReportRecordVo 查询报工记录表vo
     * @return 报工记录表列表
     */
    @PostMapping("/hanger/taQueryReportPage")
    @Operation(summary = "报工查询报表")
    public RestResult<List<ReportRecordGetVo>> taQueryReportPage(@RequestBody @Valid ReportRecordQueryVo queryReportRecordVo) {
        //1、信息转换处理
        ReportRecordQueryDto queryReportRecordDto = ReportRecordMapper.INSTANCE.queryVo2Dto(queryReportRecordVo);
        // 只查询车缝线外报工的数据
        queryReportRecordDto.setReportType(InspectTypeEnum.HANGER_LINE_OUT.getCode());
        //3、查询处理
        PageInfo<ReportRecordViewDto> pageInfo = reportRecordService.taQueryReportPage(queryReportRecordDto);

        List<ReportRecordGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ReportRecordMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        List<TotalVO> totalList = new ArrayList<>(1);
        if (CollUtil.isNotEmpty(getVoList)) {
            totalList.add(TotalVO.builder()
                    .title("报工总计")
                    .number(String.valueOf(getVoList.stream().filter(f -> f.getReportCount() != null).mapToInt(ReportRecordGetVo::getReportCount).sum()))
                    .build());
        }
        return RestResult.success(getVoList, page, totalList);
    }

    @PostMapping("/queryReport/export")
    @Operation(summary = "报工明细-导出")
    public void queryReportExport(@RequestBody @Valid ReportRecordQueryVo queryReportRecordVo, HttpServletResponse response) {
        //1、信息转换处理
        ReportRecordQueryDto queryReportRecordDto = ReportRecordMapper.INSTANCE.queryVo2Dto(queryReportRecordVo);
        // 只查询车缝线外报工的数据
        queryReportRecordDto.setReportType(InspectTypeEnum.HANGER_LINE_OUT.getCode());
        if (CollUtil.isNotEmpty(queryReportRecordDto.getReportDateList())) {
            queryReportRecordDto.setStartReportDate(queryReportRecordDto.getReportDateList().get(0));
            queryReportRecordDto.setEndReportDate(queryReportRecordDto.getReportDateList().get(1));
            //因为reportDateList在条件中存在，会增加不必要的查询条件，因此这里查询要置空
            queryReportRecordDto.setReportDateList(null);
        }
        reportRecordService.queryReportExport(queryReportRecordDto, response);
    }


    /**
     * 验片报表明细
     *
     * @param queryVo 查询裁剪检验vo
     */
    @PostMapping("/exportReport")
    @Operation(summary = "导出报工查询")
    public void exportReport(@RequestBody @Valid ReportRecordQueryVo queryVo, HttpServletResponse response) {
        ReportRecordQueryDto queryReportRecordDto = ReportRecordMapper.INSTANCE.queryVo2Dto(queryVo);
        reportRecordService.exportReport(queryReportRecordDto, response);
    }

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
    @Operation(summary = "PC-分包报工-报工提交")
    @RepeatSubmit
    public RestResult<String> addFenBao(@RequestBody @Valid ReportRecordFenbaoPostVo vo) {

        Boolean addFlg = reportRecordService.addFenBao(vo);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    @PostMapping("/queryReportRecordListByType")
    @Operation(summary = "查询配套线外、车缝线外报工表(根据类型)")
    public RestResult<Object> queryReportRecordListByType(@RequestBody @Valid ReportRecordQueryVo queryReportRecordVo) {

        ReportRecordQueryDto recordQueryDto = ReportRecordMapper.INSTANCE.queryVo2Dto(queryReportRecordVo);

        ObjectNode mergeNode = JsonUtils.createJson();

        PageInfo<ObjectNode> pageInfo = reportRecordService.queryReportRecordListByType(recordQueryDto, mergeNode);
        if (pageInfo == null) {
            return RestResult.success(null);
        }

        List<ObjectNode> infoList = pageInfo.getList();

        ObjectNode returnNode = JsonUtils.createJson();
        returnNode.putPOJO("data", infoList);
        returnNode.putPOJO("footerTotal", mergeNode);
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(returnNode, page);
    }

    @PostMapping("/queryReportRecordListByTypeTableTitle")
    @Operation(summary = "查询配套线外、车缝线外报工表(根据类型)-->表头")
    public RestResult<DynamicTableTitleVo> queryReportRecordListByTypeTableTitle(@RequestBody @Valid ReportRecordQueryVo queryVo) {
        return RestResult.success(reportRecordService.queryReportRecordListByTypeTableTitle(queryVo));
    }

    @PostMapping("/queryRrHttpList")
    @Operation(summary = "线外车缝产量查询-API调用")
    public RestResult<List<ReportRecordViewDto>> queryRrHttpList(@RequestBody @Valid ReportRecordQueryVo queryReportRecordVo) {

        //1、信息转换处理
        ReportRecordQueryDto queryReportRecordDto = ReportRecordMapper.INSTANCE.queryVo2Dto(queryReportRecordVo);

        List<ReportRecordViewDto> viewDtoList = reportRecordService.listDetail(queryReportRecordDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }

        return RestResult.success(viewDtoList);
    }


    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除车缝线外报工记录表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = reportRecordService.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    @PostMapping("/create/pc")
    @Operation(summary = "PC-车缝报工明细-新增报工")
    @RepeatSubmit
    public RestResult<String> addBGForPC(@RequestBody ReportRecordForPCPostVo vo) {

        Boolean addFlg = reportRecordService.addBGForPC(vo);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 编号报工列表
     *
     * @param
     * @return
     */
    @PostMapping("/queryReportRecord")
    @Operation(summary = "查询编号报工列表")
    public RestResult<Object> queryReportRecord(@RequestBody @Valid ReportRecordQueryVo reportRecordQueryVo) {

        //支持款号货号，顺序号查询
        ReportRecordQueryDto queryReportRecordDto = ReportRecordMapper.INSTANCE.queryVo2Dto(reportRecordQueryVo);

        ObjectNode mergeNode = JsonUtils.createJson();

        PageInfo<ObjectNode> pageInfo = reportRecordService.queryReportRecord(queryReportRecordDto, mergeNode);

        if (pageInfo == null) {
            return RestResult.success(null);
        }
        List<ObjectNode> infoList = pageInfo.getList();

        ObjectNode returnNode = JsonUtils.createJson();
        returnNode.putPOJO("data", infoList);
        returnNode.putPOJO("footerTotal", mergeNode);

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(returnNode, page);
    }



    /**
     * @param
     * @return
     */
    @PostMapping("/queryReportRecordDetailPage")
    @Operation(summary = "查询编号报工列表详情")
    public RestResult<List<ReportRecordGetVo>> queryReportRecordDetailPage(@RequestBody @Valid ReportRecordQueryVo reportRecordQueryVo) {

        //支持款号货号，顺序号查询
        ReportRecordQueryDto queryReportRecordDto = ReportRecordMapper.INSTANCE.queryVo2Dto(reportRecordQueryVo);

        //3、查询处理
        PageInfo<ReportRecordViewDto> pageInfo = reportRecordService.queryReportRecordDetailPage(queryReportRecordDto);

        List<ReportRecordGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ReportRecordMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);

    }

    /**
     * @param
     * @return
     */
    @PostMapping("/queryReportRecordDetail")
    @Operation(summary = "查询编号报工列表详情")
    public RestResult<List<ObjectNode>> queryReportRecordDetail(@RequestBody @Valid ReportRecordQueryVo reportRecordQueryVo) {

        //支持款号货号，顺序号查询
        ReportRecordQueryDto queryReportRecordDto = ReportRecordMapper.INSTANCE.queryVo2Dto(reportRecordQueryVo);

        List<ObjectNode> objectNodeList = reportRecordService.queryReportRecordDetail(queryReportRecordDto);

        return RestResult.success(objectNodeList);

    }

    @PostMapping("/queryReportRecordTableTitle")
    @Operation(summary = "查询编号报工列表->表头")
    public RestResult<DynamicTableTitleVo> queryReportRecordTableTitle(@RequestBody @Valid ReportRecordQueryVo reportRecordQueryVo) {

        ReportRecordQueryDto queryReportRecordDto = ReportRecordMapper.INSTANCE.queryVo2Dto(reportRecordQueryVo);

        return RestResult.success(reportRecordService.queryReportRecordTableTitle(queryReportRecordDto));
    }


    @PostMapping("/exportReportRecord")
    @Operation(summary = "导出编号报工列表按照条件")
    public void exportReportRecord(@RequestBody @Valid ReportRecordQueryVo reportRecordQueryVo, HttpServletResponse response) {

        //支持款号货号，顺序号查询
        ReportRecordQueryDto queryReportRecordDto = ReportRecordMapper.INSTANCE.queryVo2Dto(reportRecordQueryVo);


        reportRecordService.exportReportRecord(queryReportRecordDto, response);
    }


    /**
     * @Description: 编号报工明细表-裁片维度
     * @Author: sxm
     * @Date: 2024/7/17 9:31
     */
    @PostMapping("/queryReportRecordGroupByPart")
    @Operation(summary = "编号报工明细表-裁片维度")
    public RestResult<Object> queryReportRecordGroupByPart(@RequestBody @Valid ReportRecordQueryVo reportRecordQueryVo) {

        //支持款号货号，顺序号查询
        ReportRecordQueryDto queryReportRecordDto = ReportRecordMapper.INSTANCE.queryVo2Dto(reportRecordQueryVo);

        JSONObject totalJb = new JSONObject();
        List<TotalVO> totalNum = new ArrayList<>();
        PageInfo<ReportRecordViewDto> pageInfo = reportRecordService.queryReportRecordGroupByPart(queryReportRecordDto, totalJb,totalNum);

        List<ReportRecordGetVo> infoList = new ArrayList<>();
        if (pageInfo != null && CollUtil.isNotEmpty(pageInfo.getList())) {
            List<ReportRecordViewDto> list = pageInfo.getList();
            infoList = ReportRecordMapper.INSTANCE.viewDtoList2Vo(list);

        }
        ObjectNode returnNode = JsonUtils.createJson();
        returnNode.putPOJO("data", infoList);
        returnNode.putPOJO("footerTotal", totalJb);

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(returnNode, page, totalNum);
    }


    /**
     * @Description: 编号报工明细表-裁片维度-导出
     * @Author: sxm
     * @Date: 2024/7/17 9:31
     */
    @PostMapping("/exportReportRecordGroupByPart")
    @Operation(summary = "编号报工明细表-裁片维度-导出")
    public void exportReportRecordGroupByPart(@RequestBody @Valid ReportRecordQueryVo reportRecordQueryVo, HttpServletResponse response) {

        //支持款号货号，顺序号查询
        ReportRecordQueryDto queryReportRecordDto = ReportRecordMapper.INSTANCE.queryVo2Dto(reportRecordQueryVo);


        reportRecordService.exportReportRecordGroupByPart(queryReportRecordDto, response);

    }


    @PostMapping({"/hanger/batchPass"})
    @Operation(summary = "车缝线外报工批量通过")
    public RestResult<String> batchPass(@RequestBody @Valid ReportRecordPutVo putVo) {

        Boolean passFlg = reportRecordService.batchPass(putVo);

        return passFlg ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }

    @PostMapping({"/hanger/batchReject"})
    @Operation(summary = "车缝线外报工批量通过")
    public RestResult<String> batchReject(@RequestBody @Valid ReportRecordPutVo putVo) {

        Boolean passFlg = reportRecordService.batchReject(putVo);

        return passFlg ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }




    @PostMapping({"/hanger/pass"})
    @Operation(summary = "车缝线外报工通过")
    public RestResult<String> pass(@RequestBody @Valid ReportRecordPutVo putVo) {
        putVo.setIdList(List.of(putVo.getId()));
        Boolean passFlg = reportRecordService.batchPass(putVo);

        return passFlg ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }

    @PostMapping({"/hanger/reject"})
    @Operation(summary = "车缝线外报工通过")
    public RestResult<String> reject(@RequestBody @Valid ReportRecordPutVo putVo) {
        putVo.setIdList(List.of(putVo.getId()));
        Boolean passFlg = reportRecordService.batchReject(putVo);
        return passFlg ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }



}
