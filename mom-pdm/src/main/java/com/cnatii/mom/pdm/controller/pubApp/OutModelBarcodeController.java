package com.cnatii.mom.pdm.controller.pubApp;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.pdm.biz.ModelBarcodeBiz;
import com.cnatii.mom.pdm.service.ModelBarcodeService;
import com.cnatii.mom.pdm.vo.input.SewingPickMaterialPostVo;
import com.cnatii.mom.pdm.vo.output.ModelBarcodeGetVo;
import com.cnatii.mom.pdm.vo.query.ModelBarcodeQueryVo;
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
 * 款条码码表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/model-barcode")
@Tag(name = "款条码码表")
public class OutModelBarcodeController {

    private final ModelBarcodeService service;

    @Autowired(required = false)
    public OutModelBarcodeController(ModelBarcodeService service) {
        this.service = service;
    }




    /**
     * 查询款条码码表列表（不分页）
     *
     * @param queryModelBarcodeVo 查询款条码码表vo
     * @return 款条码码表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询款条码码表列表")
    public RestResult<List<ModelBarcodeGetVo>> queryList(@RequestBody @Valid ModelBarcodeQueryVo queryModelBarcodeVo) {


        return RestResult.success(service.queryList(queryModelBarcodeVo));
    }


}
