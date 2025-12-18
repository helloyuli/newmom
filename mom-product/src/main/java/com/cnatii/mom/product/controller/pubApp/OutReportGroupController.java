package com.cnatii.mom.product.controller.pubApp;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.common.product.dto.modify.ReportGroupModifyDto;
import com.cnatii.mom.common.product.dto.query.ReportGroupQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportGroupViewDto;
import com.cnatii.mom.product.biz.ReportGroupBiz;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.ReportGroupMapper;
import com.cnatii.mom.product.service.ReportGroupService;
import com.cnatii.mom.product.vo.input.ReportGroupPutVo;
import com.cnatii.mom.product.vo.output.ReportGroupAppGetVo;
import com.cnatii.mom.product.vo.output.ReportGroupGetVo;
import com.cnatii.mom.product.vo.query.ReportGroupQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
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
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/report-group")
@Tag(name = "APP-报工汇总表")
public class OutReportGroupController {

    private final ReportGroupBiz biz;
    @Resource
    private ReportGroupService reportGroupService;

    @Autowired(required = false)
    public OutReportGroupController(ReportGroupBiz biz) {
        this.biz = biz;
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
        log.info("OutReportGroupController#update,请求参数信息为putReportGroupVo:{}", JsonUtils.toJsonString(putReportGroupVo));

        // 1、更新处理
        ReportGroupModifyDto modifyDto = ReportGroupMapper.INSTANCE.putVo2Dto(putReportGroupVo);


        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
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

        //1、信息转换处理
        ReportGroupQueryDto queryReportGroupDto = ReportGroupMapper.INSTANCE.queryVo2Dto(queryReportGroupVo);

        //2、校验租户

        //3、查询处理
        PageInfo<ReportGroupViewDto> pageInfo = reportGroupService.queryReportGroupPage(queryReportGroupDto);

        List<ReportGroupGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ReportGroupMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    @PostMapping({"/updateStatus/group"})
    @Operation(summary = "产量审批-审核通过")
    public RestResult<String> updateStatusGroup(@RequestBody @Valid ReportGroupQueryVo queryReportGroupVo) {

        // CommonStringUtils.isEmpty(queryReportGroupVo.getProductLineId()) ||
        if (CommonStringUtils.isEmpty(queryReportGroupVo.getReportDate())) {
            throw new ServiceException("产线id或报工日期不能为空！");
        }

        Boolean updateFlg = reportGroupService.updateStatusGroup(queryReportGroupVo.getProductLineId(), queryReportGroupVo.getReportDate());

        return updateFlg ? RestResult.success("审核成功") : RestResult.fail("审核失败");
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

}
