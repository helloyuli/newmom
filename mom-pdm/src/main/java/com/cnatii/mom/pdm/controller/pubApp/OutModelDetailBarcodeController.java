package com.cnatii.mom.pdm.controller.pubApp;

import com.cnatii.mom.common.core.constant.GlobalConstants;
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
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/model-detail-barcode")
@Tag(name = "款详情条码详情表")
public class OutModelDetailBarcodeController {

    private final ModelDetailBarcodeService service;

    @Autowired(required = false)
    public OutModelDetailBarcodeController(ModelDetailBarcodeService service) {
        this.service = service;
    }


    /**
     * 查询款详情条码详情表列表（不分页）
     *
     * @param queryVo 查询款详情条码详情表vo
     * @return 款详情条码详情表列表
     */
    @PostMapping("/stockQueryList")
    @Operation(summary = "查询入库列表")
    public RestResult<List<ModelDetailBarcodeGetVo>> stockQueryList(@RequestBody @Valid ModelDetailBarcodeQueryVo queryVo) {
        return RestResult.success(service.stockQueryList(queryVo));
    }
}
