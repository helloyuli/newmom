package com.cnatii.mom.pdm.controller;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.pdm.service.ModelDetailBarcodeService;
import com.cnatii.mom.pdm.vo.output.ModelDetailBarcodeGetVo;
import com.cnatii.mom.pdm.vo.query.ModelDetailBarcodeQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 款详情条码详情表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-detail-barcode")
@Tag(name = "款详情条码详情表")
public class ModelDetailBarcodeController {

    private final ModelDetailBarcodeService service;

    @Autowired(required = false)
    public ModelDetailBarcodeController(ModelDetailBarcodeService service) {
        this.service = service;
    }



    /**
     * 分页查询款详情条码详情表列表
     *
     * @param queryModelDetailBarcodeVo 查询款详情条码详情表vo
     * @return 款详情条码详情表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询款详情条码详情表列表")
    public RestResult<List<ModelDetailBarcodeGetVo>> queryPage(@RequestBody @Valid ModelDetailBarcodeQueryVo queryModelDetailBarcodeVo) {
        if (queryModelDetailBarcodeVo.getSampleingTaskId() == null){
            queryModelDetailBarcodeVo.setChaseOrder(Boolean.FALSE);
        }


        return service.queryModelDetailBarcodePage(queryModelDetailBarcodeVo);

    }

    /**
     * 查询款详情条码详情表列表（不分页）
     *
     * @param queryVo 查询款详情条码详情表vo
     * @return 款详情条码详情表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "查询入库列表")
    public RestResult<List<ModelDetailBarcodeGetVo>> queryList(@RequestBody @Valid ModelDetailBarcodeQueryVo queryVo) {
        return RestResult.success(service.queryList(queryVo));
    }

    /**
     * 根据颜色尺码查询款详情条码详情表列表
     *
     * @param queryVo 查询款详情条码详情表vo
     * @return 款详情条码详情表列表
     */
    @PostMapping("/queryMeasureList")
    @Operation(summary = "查询样衣数量")
    public RestResult<List<ModelDetailBarcodeGetVo>> queryMeasureList(@RequestBody @Valid ModelDetailBarcodeQueryVo queryVo) {
        return RestResult.success(service.queryMeasureList(queryVo));
    }
}
