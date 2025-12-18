package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.common.product.dto.add.ReportGroupAddDto;
import com.cnatii.mom.common.product.dto.modify.ReportGroupBatchModifyDto;
import com.cnatii.mom.common.product.dto.modify.ReportGroupModifyDto;
import com.cnatii.mom.common.product.dto.query.ReportGroupQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportGroupViewDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordViewDto;
import com.cnatii.mom.product.biz.ReportGroupBiz;
import com.cnatii.mom.product.entity.ReportGroup;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.ReportGroupMapper;
import com.cnatii.mom.product.mapper.ReportRecordMapper;
import com.cnatii.mom.product.service.ReportGroupService;
import com.cnatii.mom.product.vo.input.ReportGroupBatchPutVo;
import com.cnatii.mom.product.vo.input.ReportGroupPostVo;
import com.cnatii.mom.product.vo.input.ReportGroupPutVo;
import com.cnatii.mom.product.vo.output.ReportGroupAppGetVo;
import com.cnatii.mom.product.vo.output.ReportGroupGetVo;
import com.cnatii.mom.product.vo.output.ReportRecordGetVo;
import com.cnatii.mom.product.vo.output.ReportYieldGetVo;
import com.cnatii.mom.product.vo.query.ReportGroupQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 报工汇总表 前端控制器
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/report-group")
@Tag(name = "报工汇总表")
public class ReportGroupController {

    private final ReportGroupBiz biz;
    @Resource
    private ReportGroupService reportGroupService;

    @Autowired(required = false)
    public ReportGroupController(ReportGroupBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成报工汇总表
     *
     * @param postReportGroupVo 生成报工汇总表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增报工汇总表")
    public RestResult<String> add(@RequestBody @Valid ReportGroupPostVo postReportGroupVo) {

        // 1、新增处理
        ReportGroupAddDto addDto = ReportGroupMapper.INSTANCE.postVo2Dto(postReportGroupVo);


        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新报工汇总表
     *
     * @param putReportGroupVo 更新报工汇总表vo
     * @return 更新结果
     */
    @PutMapping({"/update"})
    @Operation(summary = "更新产量上报")
    public RestResult<String> update(@RequestBody @Valid ReportGroupPutVo putReportGroupVo) {

        // 1、更新处理
        ReportGroupModifyDto modifyDto = ReportGroupMapper.INSTANCE.putVo2Dto(putReportGroupVo);


        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除报工汇总表
     *
     * @param id 报工汇总表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除报工汇总表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("OutReportGroupController#delete,请求参数信息为id:{}", id);


        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询报工汇总表列表
     *
     * @param queryReportGroupVo 查询报工汇总表vo
     * @return 报工汇总表列表
     */
    @PostMapping({"/page"})
    @Operation(summary = "配套产量上报-列表")
    public RestResult<List<ReportGroupGetVo>> queryPage(@RequestBody @Valid ReportGroupQueryVo queryReportGroupVo) {
        if (StrUtil.isBlank(queryReportGroupVo.getReportDate()) || CollUtil.isEmpty(queryReportGroupVo.getWorkshopIdList())) {
            throw new ServiceException("查询条件:日期/工段不能为空");
        }
        if (queryReportGroupVo.getStatus() == null) {
            throw new ServiceException("审核状态不能为空");
        }

        //1、信息转换处理
        ReportGroupQueryDto queryReportGroupDto = ReportGroupMapper.INSTANCE.queryVo2Dto(queryReportGroupVo);

        //3、查询处理
        PageInfo<ReportGroupViewDto> pageInfo = reportGroupService.queryReportAuditPage(queryReportGroupDto);

        List<ReportGroupGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ReportGroupMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    @PostMapping({"/export"})
    @Operation(summary = "PC-车缝线外报工-导出")
    public void queryPageExport(@RequestBody @Valid ReportGroupQueryVo queryReportGroupVo, HttpServletResponse response) {

        //1、信息转换处理
        ReportGroupQueryDto queryReportGroupDto = ReportGroupMapper.INSTANCE.queryVo2Dto(queryReportGroupVo);

        reportGroupService.queryReportGroupPageExport(queryReportGroupDto, response);

    }

    @PostMapping("/page/cf")
    @Operation(summary = "车缝产量上报-列表")
    public RestResult<List<ReportGroupGetVo>> queryPageCf(@RequestBody @Valid ReportGroupQueryVo queryReportGroupVo) {
        log.info("OutReportGroupController#queryPage,请求参数信息为queryReportGroupVo:{}", JsonUtils.toJsonString(queryReportGroupVo));

        //1、信息转换处理
        ReportGroupQueryDto queryReportGroupDto = ReportGroupMapper.INSTANCE.queryVo2Dto(queryReportGroupVo);

//        2、查询 车缝 工段的 id
        String workshopId = reportGroupService.queryCfId();
        queryReportGroupDto.setWorkshopId(workshopId);

        //3、查询处理
        PageInfo<ReportGroupViewDto> pageInfo = reportGroupService.queryReportGroupPage(queryReportGroupDto);

        List<ReportGroupGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ReportGroupMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 查询报工汇总表列表（不分页）
     *
     * @param queryReportGroupVo 查询报工汇总表vo
     * @return 报工汇总表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "配套产量审批-详情")
    public RestResult<List<ReportGroupGetVo>> queryList(@RequestBody @Valid ReportGroupQueryVo queryReportGroupVo) {
        log.info("OutReportGroupController#queryList,请求参数信息为queryReportGroupVo:{}", JsonUtils.toJsonString(queryReportGroupVo));

        //1、信息转换处理
        ReportGroupQueryDto queryReportGroupDto = ReportGroupMapper.INSTANCE.queryVo2Dto(queryReportGroupVo);

        //2、校验租户

        //3、查询处理
        List<ReportGroupViewDto> viewDtoList = reportGroupService.queryList(queryReportGroupDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ReportGroupGetVo> getVoList = ReportGroupMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询报工汇总表详情
     *
     * @param id 报工汇总表ID
     * @return 报工汇总表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据报工汇总表ID查询报工汇总表详情")
    public RestResult<ReportGroupGetVo> queryById(@PathVariable String id) {
        log.info("OutReportGroupController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        ReportGroup viewReportGroupDto = biz.queryById(id);
        if (viewReportGroupDto == null) {
            return RestResult.success(null);
        }

        ReportGroupGetVo getReportGroupVo = ReportGroupMapper.INSTANCE.entity2Vo(viewReportGroupDto);
        return RestResult.success(getReportGroupVo);
    }

    @PostMapping("/updateStatus/group")
    @Operation(summary = "产量审批-审核通过")
    public RestResult<String> updateStatusGroup(@RequestBody @Valid ReportGroupQueryVo queryReportGroupVo) {

        // CommonStringUtils.isEmpty(queryReportGroupVo.getProductLineId()) ||
        if (CommonStringUtils.isEmpty(queryReportGroupVo.getReportDate())) {
            throw new ServiceException("产线id或报工日期不能为空！");
        }

        Boolean updateFlg = reportGroupService.updateStatusGroup(queryReportGroupVo.getProductLineId(), queryReportGroupVo.getReportDate());

        return updateFlg ? RestResult.success("审核成功") : RestResult.fail("审核失败");
    }

    @PostMapping("/updateStatus")
    @Operation(summary = "产量上报-审核通过")
    public RestResult<String> updateStatus(@RequestBody @Valid ReportGroupQueryVo queryReportGroupVo) {

        ReportGroupQueryDto queryReportGroupDto = ReportGroupMapper.INSTANCE.queryVo2Dto(queryReportGroupVo);

        Boolean updateFlg = reportGroupService.updateStatus(queryReportGroupDto);

        return updateFlg ? RestResult.success("审核成功") : RestResult.fail("审核失败");
    }

    @PostMapping("/page/group")
    @Operation(summary = "配套产量审批-列表")
    public RestResult<List<ReportGroupGetVo>> queryPageByGroup(@RequestBody @Valid ReportGroupQueryVo queryReportGroupVo) {
        log.info("OutReportGroupController#queryPage,请求参数信息为queryReportGroupVo:{}", JsonUtils.toJsonString(queryReportGroupVo));

        //1、信息转换处理
        ReportGroupQueryDto queryReportGroupDto = ReportGroupMapper.INSTANCE.queryVo2Dto(queryReportGroupVo);

        //3、查询处理
        PageInfo<ReportGroupViewDto> pageInfo = reportGroupService.queryPageByGroup(queryReportGroupDto);

        List<ReportGroupGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ReportGroupMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    @PostMapping("/page/group/cf")
    @Operation(summary = "车缝产量审批-列表")
    public RestResult<List<ReportGroupGetVo>> queryPageByGroupCf(@RequestBody @Valid ReportGroupQueryVo queryReportGroupVo) {
        log.info("OutReportGroupController#queryPage,请求参数信息为queryReportGroupVo:{}", JsonUtils.toJsonString(queryReportGroupVo));

        //1、信息转换处理
        ReportGroupQueryDto queryReportGroupDto = ReportGroupMapper.INSTANCE.queryVo2Dto(queryReportGroupVo);

        //2、查询 车缝 工段的 id
        String workshopId = reportGroupService.queryCfId();
        queryReportGroupDto.setWorkshopId(workshopId);

        //3、查询处理
        PageInfo<ReportGroupViewDto> pageInfo = reportGroupService.queryPageByGroup(queryReportGroupDto);

        List<ReportGroupGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ReportGroupMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    @PostMapping({"/app/page"})
    @Operation(summary = "APP-报工查询")
    public RestResult<List<ReportGroupAppGetVo>> queryPageForApp(@RequestBody @Valid ReportGroupQueryVo queryVo) {

        //1、信息转换处理
        ReportGroupQueryDto queryDto = ReportGroupMapper.INSTANCE.queryVo2Dto(queryVo);

        //3、查询处理
        PageInfo<ReportGroupAppGetVo> pageInfo = reportGroupService.queryPageForApp(queryDto);

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(pageInfo.getList(), page);
    }


    @PostMapping("/detail")
    @Operation(summary = "PC-审核数量")
    public RestResult<List<ReportRecordGetVo>> queryDetail(@RequestBody @Valid ReportGroupQueryVo queryReportGroupVo) {

        //3、查询处理
        List<ReportRecordViewDto> list = reportGroupService.queryDetail(queryReportGroupVo.getId());

        return RestResult.success(ReportRecordMapper.INSTANCE.viewDtoList2Vo(list));
    }

    @PostMapping("/audit")
    @Operation(summary = "PC-报工审核")
    public RestResult<String> audit(@RequestBody @Valid ReportGroupPutVo putVo) {

        ReportGroupModifyDto modifyDto = ReportGroupMapper.INSTANCE.putVo2Dto(putVo);

        Boolean updateFlg = reportGroupService.audit(modifyDto);

        return updateFlg ? RestResult.success("审核成功") : RestResult.fail("审核失败");
    }

    @PostMapping("/audit/batch")
    @Operation(summary = "PC-报工审核-批量")
    public RestResult<String> auditBatch(@RequestBody @Valid ReportGroupBatchPutVo putVo) {
        ReportGroupBatchModifyDto modifyDto = ReportGroupMapper.INSTANCE.batchPutVo2Dto(putVo);
        Boolean updateFlg = reportGroupService.auditBatch(modifyDto);
        return updateFlg ? RestResult.success("审核成功") : RestResult.fail("审核失败");
    }

    @PostMapping("/queryCfHttpList")
    @Operation(summary = "线外车缝产量查询-API调用")
    public RestResult<List<ReportGroupViewDto>> queryCfHttpList(@RequestBody @Valid ReportGroupQueryVo queryReportGroupVo) {
        // 1、信息转换处理
        ReportGroupQueryDto queryReportGroupDto = ReportGroupMapper.INSTANCE.queryVo2Dto(queryReportGroupVo);

        // 2、查询车缝工段的id
        String workshopId = reportGroupService.queryCfId();
        queryReportGroupDto.setWorkshopId(workshopId);

        // 3、查询处理
        List<ReportGroupViewDto> groupViewDtoList = reportGroupService.queryCfHttpList(queryReportGroupDto);

        // 4、返回查询数据
        return RestResult.success(groupViewDtoList);
    }


}
