package com.cnatii.mom.wms.controller;

import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.wms.biz.TransferReceiptBiz;
import com.cnatii.mom.common.wms.dto.add.TransferReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.TransferReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.TransferReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.TransferReceiptViewDto;
import com.cnatii.mom.wms.entity.TransferReceipt;
import com.cnatii.mom.wms.mapper.PageMapper;
import com.cnatii.mom.wms.mapper.StockReceiptMapper;
import com.cnatii.mom.wms.mapper.TransferReceiptMapper;
import com.cnatii.mom.wms.service.TransferReceiptService;
import com.cnatii.mom.wms.vo.input.TransferReceiptPostVo;
import com.cnatii.mom.wms.vo.input.TransferReceiptPutVo;
import com.cnatii.mom.wms.vo.output.TransferReceiptGetVo;
import com.cnatii.mom.wms.vo.query.ScanCodeQueryVo;
import com.cnatii.mom.wms.vo.query.StockReceiptQueryVo;
import com.cnatii.mom.wms.vo.query.TransferReceiptQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 物料调拨单 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-07-08
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/transfer-receipt")
@Tag(name = "物料调拨单")
public class TransferReceiptController {

    private final TransferReceiptBiz biz;

    private final TransferReceiptService service;

    @Autowired(required = false)
    public TransferReceiptController(TransferReceiptBiz biz, TransferReceiptService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成物料调拨单
     *
     * @param postTransferReceiptVo 生成物料调拨单vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增物料调拨单")
    public RestResult<String> add(@RequestBody @Valid TransferReceiptPostVo postTransferReceiptVo) {

        // 1、新增处理
        TransferReceiptAddDto addDto = TransferReceiptMapper.INSTANCE.postVo2Dto(postTransferReceiptVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新物料调拨单
     *
     * @param putTransferReceiptVo 更新物料调拨单vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新物料调拨单")
    public RestResult<String> update(@RequestBody @Valid TransferReceiptPutVo putTransferReceiptVo) {

        // 1、更新处理
        TransferReceiptModifyDto modifyDto = TransferReceiptMapper.INSTANCE.putVo2Dto(putTransferReceiptVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除物料调拨单
     *
     * @param id 物料调拨单Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除物料调拨单")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询物料调拨单列表
     *
     * @param queryTransferReceiptVo 查询物料调拨单vo
     * @return 物料调拨单列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询物料调拨单列表")
    public RestResult<List<TransferReceiptGetVo>> queryPage(@RequestBody @Valid TransferReceiptQueryVo queryTransferReceiptVo) {

        //1、信息转换处理
        TransferReceiptQueryDto queryTransferReceiptDto = TransferReceiptMapper.INSTANCE.queryVo2Dto(queryTransferReceiptVo);

        //2、查询处理
        PageInfo<TransferReceiptViewDto> pageInfo = service.queryTransferReceiptPage(queryTransferReceiptDto);

        List<TransferReceiptGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = TransferReceiptMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询物料调拨单列表（不分页）
     *
     * @param queryTransferReceiptVo 查询物料调拨单vo
     * @return 物料调拨单列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询物料调拨单列表")
    public RestResult<List<TransferReceiptGetVo>> queryList(@RequestBody @Valid TransferReceiptQueryVo queryTransferReceiptVo) {

        //1、信息转换处理
        TransferReceiptQueryDto queryTransferReceiptDto = TransferReceiptMapper.INSTANCE.queryVo2Dto(queryTransferReceiptVo);

        //2、查询处理
        List<TransferReceipt> viewDtoList = biz.queryList(queryTransferReceiptDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<TransferReceiptGetVo> getVoList = TransferReceiptMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询物料调拨单详情
     *
     * @param id 物料调拨单ID
     * @return 物料调拨单信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据物料调拨单ID查询物料调拨单详情")
    public RestResult<TransferReceiptGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        TransferReceipt viewTransferReceiptDto = biz.queryById(id);
        if (viewTransferReceiptDto == null) {
            return RestResult.success(null);
        }

        TransferReceiptGetVo getTransferReceiptVo = TransferReceiptMapper.INSTANCE.entity2Vo(viewTransferReceiptDto);
        return RestResult.success(getTransferReceiptVo);
    }


    /**
     * 审核确认
     *
     * @param queryTransferReceiptVo 更新物料调拨单vo
     * @return 更新结果
     */
    @RepeatSubmit
    @PostMapping("/auditOk")
    @Operation(summary = "审核确认")
    public RestResult<String> auditOk(@RequestBody @Valid TransferReceiptQueryVo queryTransferReceiptVo) {

        // 1、更新处理
        TransferReceiptQueryDto queryTransferReceiptDto = TransferReceiptMapper.INSTANCE.queryVo2Dto(queryTransferReceiptVo);
        service.auditOk(queryTransferReceiptDto);
        return RestResult.success("操作成功");
    }

    /**
     * 调拨单导出
     *
     * @param param 查询vo
     * @return 调拨单导出数据
     */
    @PostMapping("/export")
    @Operation(summary = "调拨单导出")
    public void export(@RequestBody @Valid TransferReceiptQueryVo param, HttpServletResponse response) {
        service.export(TransferReceiptMapper.INSTANCE.queryVo2Dto(param), response);
    }


    /**
     * 手持端 松布或者出库时候，不同款 相同物料 调拨确认接口
     *
     * @param scanCodeQueryVo 调拨确认接口vo
     * @return 更新结果
     */
    @PostMapping("/handConfirmAuditOk")
    @Operation(summary = "手持端调拨确认")
    public RestResult<String> handConfirmAuditOk(@RequestBody @Valid ScanCodeQueryVo scanCodeQueryVo) {
        return service.handConfirmAuditOk(scanCodeQueryVo) ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }

}
