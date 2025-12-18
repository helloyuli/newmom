package com.cnatii.mom.pdm.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.pdm.StockStatus;
import com.cnatii.mom.common.pdm.dto.modify.SampleClothingLocalModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingLocalQueryDto;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.SampleClothingLocalMapper;
import com.cnatii.mom.pdm.service.SampleClothingLocalService;
import com.cnatii.mom.pdm.vo.input.SampleClothingLocalPostVo;
import com.cnatii.mom.pdm.vo.input.SampleClothingLocalPutVo;
import com.cnatii.mom.pdm.vo.output.SampleClothingLocalGetVo;
import com.cnatii.mom.pdm.vo.query.SampleClothingLocalQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

/**
 * <p>
 * 样衣库位表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/sample-clothing-local")
@Tag(name = "样衣库位表")
public class OutSampleClothingLocalController {

    private final SampleClothingLocalService service;

    @Autowired(required = false)
    public OutSampleClothingLocalController(SampleClothingLocalService service) {
        this.service = service;
    }

    /**
     * 分页查询样衣库位表列表
     *
     * @param querySampleClothingLocalVo 查询样衣库位表vo
     * @return 样衣库位表列表
     */
    @PostMapping("/stockPage")
    @Operation(summary = "根据条件分页查询样衣库位表列表")
    public RestResult<List<SampleClothingLocalGetVo>> queryStockPage(@RequestBody @Valid SampleClothingLocalQueryVo querySampleClothingLocalVo) {
        //1、特殊处理款号模糊查询(PDA|APP需要发版)
        if (querySampleClothingLocalVo != null && StrUtil.isNotBlank(querySampleClothingLocalVo.getModelCode())) {
            querySampleClothingLocalVo.setLikeModelCode(querySampleClothingLocalVo.getModelCode());
            querySampleClothingLocalVo.setModelCode(null);
        }

        //2、查询处理
        PageInfo<SampleClothingLocalGetVo> pageInfo = service.queryStockPage(querySampleClothingLocalVo);

        if (pageInfo == null) {
            return RestResult.success(null);
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(pageInfo.getList(), page);

    }

    @PostMapping("/queryStockCount")
    @Operation(summary = "样衣在库数量统计 -APP")
    public RestResult<Object> queryStockCount(@RequestBody @Valid SampleClothingLocalQueryVo querySampleClothingLocalVo) {
        return RestResult.success(service.queryStockCount(querySampleClothingLocalVo));
    }


    @PostMapping("/batchCreate")
    @Operation(summary = "样衣批量入库")
    public RestResult<String> batchAdd(@RequestBody @Valid List<SampleClothingLocalPostVo> sampleClothingLocalPostVos) {
        if (CollUtil.isEmpty(sampleClothingLocalPostVos)) {
            return RestResult.fail("样衣批量入库数据不能为空");
        }

        // 样衣批量入库
        Boolean addFlg = service.batchAdd(sampleClothingLocalPostVos);

        return addFlg ? RestResult.success("入库成功") : RestResult.fail("入库失败");
    }

    @PostMapping("/batchOutbound")
    @Operation(summary = "样衣批量出库")
    public RestResult<String> batchOutbound(@RequestBody @Valid List<SampleClothingLocalPutVo> sampleClothingLocalPutVos) {
        if (CollUtil.isEmpty(sampleClothingLocalPutVos)) {
            return RestResult.fail("样衣批量出库数据不能为空");
        }

        // 样衣批量入库
        Boolean addFlg = service.batchUpdate(StockStatus.OUTBOUND.getCode(), sampleClothingLocalPutVos);

        return addFlg ? RestResult.success("出库成功") : RestResult.fail("出库失败");
    }

    @PostMapping("/batchLend")
    @Operation(summary = "样衣批量借出")
    public RestResult<String> batchLend(@RequestBody @Valid List<SampleClothingLocalPutVo> sampleClothingLocalPutVos) {
        if (CollUtil.isEmpty(sampleClothingLocalPutVos)) {
            return RestResult.fail("样衣批量出库数据不能为空");
        }

        // 样衣批量入库
        Boolean addFlg = service.batchUpdate(StockStatus.LEND.getCode(), sampleClothingLocalPutVos);

        return addFlg ? RestResult.success("借出成功") : RestResult.fail("借出失败");
    }

    @PostMapping("/batchReturn")
    @Operation(summary = "样衣批量归还")
    public RestResult<String> batchReturn(@RequestBody @Valid List<SampleClothingLocalPutVo> sampleClothingLocalPutVos) {
        if (CollUtil.isEmpty(sampleClothingLocalPutVos)) {
            return RestResult.fail("样衣批量出库数据不能为空");
        }

        // 样衣批量入库
        Boolean addFlg = service.batchUpdate(StockStatus.RETURN.getCode(), sampleClothingLocalPutVos);

        return addFlg ? RestResult.success("归还成功") : RestResult.fail("归还失败");
    }


    /**
     * @param sampleClothingLocalPutVos 样衣批量归还中数据
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/batchReturning")
    @Operation(summary = "样衣批量归还中")
    public RestResult<String> batchReturning(@RequestBody @Valid List<SampleClothingLocalPutVo> sampleClothingLocalPutVos) {
        if (CollUtil.isEmpty(sampleClothingLocalPutVos)) {
            return RestResult.fail("样衣批量归还中数据不能为空");
        }

        // 样衣批量入库
        Boolean addFlg = service.batchUpdate(StockStatus.RETURNING.getCode(), sampleClothingLocalPutVos);

        return addFlg ? RestResult.success("申请归还中成功") : RestResult.fail("申请归还中失败");
    }


    /**
     *  归还-申请归还
     *
     * @param sampleClothingLocalPutVo 样衣批量归还中数据
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/applyReturn")
    @Operation(summary = "归还-申请归还")
    public RestResult<String> applyReturn(@RequestBody @Valid SampleClothingLocalPutVo sampleClothingLocalPutVo) {
        // 信息转换
        SampleClothingLocalModifyDto modifyDto = SampleClothingLocalMapper.INSTANCE.putVo2Dto(sampleClothingLocalPutVo);

        // 样衣归还
        Boolean addFlg = service.applyReturn(modifyDto);

        return addFlg ? RestResult.success("申请归还成功") : RestResult.fail("申请归还失败");
    }

    @PostMapping("/queryOutBoundList")
    @Operation(summary = "出库-扫码在库列表")
    public RestResult<List<SampleClothingLocalGetVo>> queryOutBoundList(@RequestBody @Valid SampleClothingLocalQueryVo querySampleClothingLocalVo) {
        //校验
        if (StrUtil.isBlank(querySampleClothingLocalVo.getSampleNo()) && StrUtil.isBlank(querySampleClothingLocalVo.getLocalCode())) {
            throw new ServiceException("样衣编号或者库位编号未输入");
        }
        SampleClothingLocalQueryDto querySampleClothingLocalDto = SampleClothingLocalMapper.INSTANCE.queryVo2Dto(querySampleClothingLocalVo);

        return RestResult.success(service.queryOutBoundList(querySampleClothingLocalDto));
    }

    @PostMapping("/queryStockList")
    @Operation(summary = "借出-扫码查询在库列表")
    public RestResult<List<SampleClothingLocalGetVo>> queryStockList(@RequestBody @Valid SampleClothingLocalQueryVo queryVo) {
        //校验
        if (StrUtil.isBlank(queryVo.getSampleNo()) && StrUtil.isBlank(queryVo.getLocalCode())) {
            throw new ServiceException("样衣编号或者库位编号未输入");
        }

        SampleClothingLocalQueryDto queryDto = SampleClothingLocalMapper.INSTANCE.queryVo2Dto(queryVo);
        return RestResult.success(service.queryStockList(queryDto));
    }

    @PostMapping("/queryLendList")
    @Operation(summary = "归还-扫码查询当前用户样衣借出列表")
    public RestResult<List<SampleClothingLocalGetVo>> queryLendList(@RequestBody @Valid SampleClothingLocalQueryVo querySampleClothingLocalVo) {
        //校验
        if (StrUtil.isBlank(querySampleClothingLocalVo.getSampleNo()) && StrUtil.isBlank(querySampleClothingLocalVo.getLocalCode())) {
            throw new ServiceException("样衣编号或者库位编号未输入");
        }

        SampleClothingLocalQueryDto querySampleClothingLocalDto = SampleClothingLocalMapper.INSTANCE.queryVo2Dto(querySampleClothingLocalVo);
        querySampleClothingLocalDto.setStatus(StockStatus.LEND.getCode());

        List<SampleClothingLocalGetVo> localGetVos = service.queryLendList(querySampleClothingLocalDto);
        return RestResult.success(localGetVos);
    }


    /**
     *  归还中-扫码查询当前用户样衣借出列表
     *
     * @param querySampleClothingLocalVo 查询样衣借出列表
     * @return {@link RestResult }<{@link List }<{@link SampleClothingLocalGetVo }>>
     */
    @PostMapping("/queryLoanOutList")
    @Operation(summary = "归还中-扫码查询当前用户样衣借出列表")
    public RestResult<List<SampleClothingLocalGetVo>> queryLoanOutList(@RequestBody @Valid SampleClothingLocalQueryVo querySampleClothingLocalVo) {
        //校验
        if (StrUtil.isBlank(querySampleClothingLocalVo.getSampleNo()) && StrUtil.isBlank(querySampleClothingLocalVo.getLocalCode())) {
            throw new ServiceException("样衣编号或者库位编号未输入");
        }

        SampleClothingLocalQueryDto querySampleClothingLocalDto = SampleClothingLocalMapper.INSTANCE.queryVo2Dto(querySampleClothingLocalVo);
        querySampleClothingLocalDto.setStatusList(CollUtil.toList(StockStatus.LEND.getCode(), StockStatus.RETURNING.getCode()));

        List<SampleClothingLocalGetVo> localGetVos = service.queryLoanOutList(querySampleClothingLocalDto);
        return RestResult.success(localGetVos);
    }


    @GetMapping("/queryById/{id}")
    @Operation(summary = "查询样衣详情")
    public RestResult<SampleClothingLocalGetVo> queryById(@PathVariable String id) {

        return RestResult.success(service.queryById(id));
    }

    @PostMapping("/queryBySampleNo")
    @Operation(summary = "queryBySampleNo")
    public RestResult<List<SampleClothingLocalGetVo>> queryBySampleNo(@RequestBody String param) {
        SampleClothingLocalGetVo clothingLocalGetVo = service.queryBySampleNo(param);
        if (ObjectUtil.isEmpty(clothingLocalGetVo)) {
            return RestResult.fail("未找到该样衣");
        }
        return RestResult.success(Collections.singletonList(clothingLocalGetVo));
    }
}
