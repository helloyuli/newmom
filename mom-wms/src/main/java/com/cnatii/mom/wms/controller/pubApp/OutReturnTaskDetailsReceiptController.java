package com.cnatii.mom.wms.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.wms.dto.add.ReturnTaskDetailsReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.ReturnTaskDetailsReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.ReturnTaskDetailsReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.ReturnTaskDetailsReceiptViewDto;
import com.cnatii.mom.wms.biz.ReturnTaskDetailsReceiptBiz;
import com.cnatii.mom.wms.entity.ReturnTaskDetailsReceipt;
import com.cnatii.mom.wms.mapper.PageMapper;
import com.cnatii.mom.wms.mapper.ReturnTaskDetailsReceiptMapper;
import com.cnatii.mom.wms.service.ReturnTaskDetailsReceiptService;
import com.cnatii.mom.wms.vo.input.ReturnTaskDetailsReceiptPostVo;
import com.cnatii.mom.wms.vo.input.ReturnTaskDetailsReceiptPutVo;
import com.cnatii.mom.wms.vo.output.ReturnTaskDetailsReceiptGetVo;
import com.cnatii.mom.wms.vo.query.ReturnTaskDetailsReceiptQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 退货任务明细(退货单) 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-12-27
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/returnTaskDetailsReceipt")
@RequiredArgsConstructor
@Tag(name = "退货任务明细(退货单)")
public class OutReturnTaskDetailsReceiptController {

    private final ReturnTaskDetailsReceiptService service;

    /**
     * 确认退货
     *
     * @param putVo 把vo
     * @return {@link RestResult }<{@link String }>
     * @author lifuhao
     * @date 2024/12/30 16:08:20
     */
    @PutMapping("/confirmReturn")
    @Operation(summary = "手持app确认退货接口")
    public RestResult<String> confirmReturn(@RequestBody @Valid ReturnTaskDetailsReceiptPutVo putVo) {
        return service.confirmReturn(putVo) ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }

}
