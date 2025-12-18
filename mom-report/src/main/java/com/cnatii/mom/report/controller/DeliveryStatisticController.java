package com.cnatii.mom.report.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.entity.vo.DynamicTableTitleVo;
import com.cnatii.mom.common.enums.data.WorkshopCodeEnum;
import com.cnatii.mom.common.enums.report.MatingStatisticStatus;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.report.dto.query.DeliveryStatisticQueryDto;
import com.cnatii.mom.common.report.dto.view.DeliveryStatisticViewDto;
import com.cnatii.mom.report.mapper.DeliveryStatisticMapper;
import com.cnatii.mom.report.mapper.PageMapper;
import com.cnatii.mom.report.service.DeliveryStatisticService;
import com.cnatii.mom.report.vo.output.DeliveryStatisticGetVo;
import com.cnatii.mom.report.vo.query.DeliveryStatisticDetailQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 配送报表 前端控制器
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/delivery-statistic")
@Tag(name = "配送报表")
public class DeliveryStatisticController {

    @Resource
    private DeliveryStatisticService service;
    @Resource
    private ProductModelClient productModelClient;

    /**
     * 配送报表
     *
     * @param queryVo 查询vo
     * @return
     */
    @PostMapping("/page")
    @Operation(summary = "配送报表主表数据")
    public RestResult<List<DeliveryStatisticGetVo>> queryPage(@RequestBody @Valid DeliveryStatisticQueryDto queryVo) {
//        //查询款式id数据
        //按照季度查询款式
        if (StringUtils.isNotBlank(queryVo.getQuarterDictionaryDetailCode())){
            List<ModelViewDto> modelViewDtoList = productModelClient.queryAllModelList(ModelQueryDto.builder().eqModelCode(queryVo.getModelCode()).eqQuarterDictionaryDetailCode(queryVo.getQuarterDictionaryDetailCode()).build());

            if (CollUtil.isEmpty(modelViewDtoList)){
                return null;
            }

            List<String> modelIdList = modelViewDtoList.stream().map(ModelViewDto::getId).toList();
            queryVo.setModelIdList(modelIdList);
        }


        PageInfo<DeliveryStatisticViewDto> pageInfo = service.queryDeliveryStatisticPage(queryVo);
        List<DeliveryStatisticGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = DeliveryStatisticMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }
        for (DeliveryStatisticGetVo data : getVoList) {
            data.setStatusName(MatingStatisticStatus.getNameByCode(data.getStatus()));

            if (!data.getStatus().equals(MatingStatisticStatus.COMPLETE.getCode())){
                ObjectNode jsonNodes = JsonUtils.createJson();
                jsonNodes.put("color","red");
                ObjectNode statusNameCellConfig = JsonUtils.createJson();
                statusNameCellConfig.putPOJO("style",jsonNodes);
                data.setStatusName_cellConfig(statusNameCellConfig);
            }
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);

        List<TotalVO> totalList = new ArrayList<>(1);
        if (CollUtil.isNotEmpty(getVoList)) {
            int numberSum = getVoList.stream()
                    .filter(f -> f.getQuality() != null)
                    .mapToInt(DeliveryStatisticGetVo::getQuality).sum();
            totalList.add(TotalVO.builder()
                    .title("件数总计")
                    .number(String.valueOf(numberSum))
                    .build());
        }
        return RestResult.success(getVoList, page, totalList);
    }

    /**
     * 导出报表
     *
     * @param param 导出裁剪报表
     */
    @PostMapping("/exportReport")
    @Operation(summary = "导出报表")
    public void exportReport(@RequestBody @Valid DeliveryStatisticQueryDto param, HttpServletResponse response) {
        service.exportReport(param, response);
    }


    /**
     * 裁剪报表详情表格表头
     *
     * @param queryVo 查询vo
     * @return
     */
    @PostMapping("/queryDetailTableTitleByCJ")
    @Operation(summary = "裁剪报表详情表格表头")
    public RestResult<DynamicTableTitleVo> queryDetailTableTitleByCJ(@RequestBody @Valid DeliveryStatisticDetailQueryVo queryVo) {
        return RestResult.success(service.queryDetailTableTitleByCJ(queryVo));
    }

    @PostMapping("/queryDetailTableTitle")
    @Operation(summary = "配送表报表表头(裁剪配套、线外、模板、烫画、充绒明细)")
    public RestResult<DynamicTableTitleVo> queryDetailTableTitle(@RequestBody @Valid DeliveryStatisticDetailQueryVo queryVo) {
        return RestResult.success(service.queryDetailTableTitle(queryVo));
    }

    /**
     * 裁剪报表详情数据
     *
     * @param queryVo 查询vo
     * @return
     */
    @PostMapping("/queryDetailByCJ")
    @Operation(summary = "裁剪报表详情数据")
    public RestResult<List<Object>> queryDetailByCJ(@RequestBody @Valid DeliveryStatisticDetailQueryVo queryVo) {
        queryVo.setWorkshopCode(WorkshopCodeEnum.CJ.getCode());
        //前端给的这个，可能组件问题，就懒得让他们改了
        if (queryVo.getSerialNumber() != null){
            queryVo.setNextId(queryVo.getSerialNumber());
        }
        return RestResult.success(service.queryDetailByWorkshopCode(queryVo));
    }

    @PostMapping("/queryDetailByPTZXW")
    @Operation(summary = "配套线外组报表详情数据")
    public RestResult<List<Object>> queryDetailByPTZXW(@RequestBody @Valid DeliveryStatisticDetailQueryVo queryVo) {

        queryVo.setWorkshopCode(WorkshopCodeEnum.PTZXW.getCode());
        return RestResult.success(service.queryDetailByWorkshopCode(queryVo));
    }

    @PostMapping("/queryDetailByMB")
    @Operation(summary = "模板报表详情数据")
    public RestResult<List<Object>> queryDetailByMB(@RequestBody @Valid DeliveryStatisticDetailQueryVo queryVo) {

        queryVo.setWorkshopCode(WorkshopCodeEnum.MB.getCode());

        return RestResult.success(service.queryDetailByWorkshopCode(queryVo));
    }

    @PostMapping("/queryDetailByTH")
    @Operation(summary = "烫画报表详情数据")
    public RestResult<List<Object>> queryDetailByTH(@RequestBody @Valid DeliveryStatisticDetailQueryVo queryVo) {

        queryVo.setWorkshopCode(WorkshopCodeEnum.TH.getCode());

        return RestResult.success(service.queryDetailByWorkshopCode(queryVo));
    }

    @PostMapping("/queryDetailByCR")
    @Operation(summary = "充绒报表详情数据")
    public RestResult<List<Object>> queryDetailByCR(@RequestBody @Valid DeliveryStatisticDetailQueryVo queryVo) {

        queryVo.setWorkshopCode(WorkshopCodeEnum.CR.getCode());

        return RestResult.success(service.queryDetailByWorkshopCode(queryVo));
    }

    /**
     * 导出裁剪报表
     *
     * @param param 导出裁剪报表
     */
    @PostMapping("/exportByCJ")
    @Operation(summary = "导出裁剪报表")
    public void exportByCJ(@RequestBody @Valid DeliveryStatisticDetailQueryVo param, HttpServletResponse response) {
        service.exportByCJ(param, response);
    }







}
