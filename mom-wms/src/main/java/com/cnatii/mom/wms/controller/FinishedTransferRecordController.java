package com.cnatii.mom.wms.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.wms.biz.FinishedTransferRecordBiz;
import com.cnatii.mom.common.wms.dto.add.FinishedTransferRecordAddDto;
import com.cnatii.mom.common.wms.dto.modify.FinishedTransferRecordModifyDto;
import com.cnatii.mom.common.wms.dto.query.FinishedTransferRecordQueryDto;
import com.cnatii.mom.common.wms.dto.view.FinishedTransferRecordViewDto;
import com.cnatii.mom.wms.entity.FinishedTransferRecord;
import com.cnatii.mom.wms.mapper.PageMapper;
import com.cnatii.mom.wms.mapper.FinishedTransferRecordMapper;
import com.cnatii.mom.wms.service.FinishedShipmentPlanService;
import com.cnatii.mom.wms.service.FinishedTransferRecordService;
import com.cnatii.mom.wms.vo.input.FinishedTransferRecordPostVo;
import com.cnatii.mom.wms.vo.input.FinishedTransferRecordPutVo;
import com.cnatii.mom.wms.vo.output.FinishedTransferRecordGetVo;
import com.cnatii.mom.wms.vo.output.PackingAreaReportBHGetVo;
import com.cnatii.mom.wms.vo.query.FinishedTransferRecordQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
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
 * 成品仓调拨记录表 前端控制器
 * </p>
 *
 * @author zyj
 * @since 2025-09-12
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/finished-transfer-record")
@Tag(name = "成品仓调拨记录表")
public class FinishedTransferRecordController {

    private final FinishedTransferRecordBiz biz;

    @Resource
    private FinishedTransferRecordService service;

    @Autowired(required = false)
    public FinishedTransferRecordController(FinishedTransferRecordBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成成品仓调拨记录表
     *
     * @param postFinishedTransferRecordVo 生成成品仓调拨记录表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增成品仓调拨记录表")
    public RestResult<String> add(@RequestBody @Valid FinishedTransferRecordPostVo postFinishedTransferRecordVo) {

        // 1、新增处理
        FinishedTransferRecordAddDto addDto = FinishedTransferRecordMapper.INSTANCE.postVo2Dto(postFinishedTransferRecordVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新成品仓调拨记录表
     *
     * @param putFinishedTransferRecordVo 更新成品仓调拨记录表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新成品仓调拨记录表")
    public RestResult<String> update(@RequestBody @Valid FinishedTransferRecordPutVo putFinishedTransferRecordVo) {

        // 1、更新处理
        FinishedTransferRecordModifyDto modifyDto = FinishedTransferRecordMapper.INSTANCE.putVo2Dto(putFinishedTransferRecordVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除成品仓调拨记录表
     *
     * @param id 成品仓调拨记录表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除成品仓调拨记录表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询成品仓调拨记录表列表
     *
     * @param queryFinishedTransferRecordVo 查询成品仓调拨记录表vo
     * @return 成品仓调拨记录表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询成品仓调拨记录表列表")
    public RestResult<List<FinishedTransferRecordGetVo>> queryPage(@RequestBody @Valid FinishedTransferRecordQueryVo queryFinishedTransferRecordVo) {

        //1、信息转换处理
        FinishedTransferRecordQueryDto queryFinishedTransferRecordDto = FinishedTransferRecordMapper.INSTANCE.queryVo2Dto(queryFinishedTransferRecordVo);

        //2、查询处理
        PageInfo<FinishedTransferRecordViewDto> pageInfo = biz.queryFinishedTransferRecordPage(queryFinishedTransferRecordDto);

        List<FinishedTransferRecordGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = FinishedTransferRecordMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询成品仓调拨记录表列表（不分页）
     *
     * @param queryFinishedTransferRecordVo 查询成品仓调拨记录表vo
     * @return 成品仓调拨记录表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询成品仓调拨记录表列表")
    public RestResult<List<FinishedTransferRecordGetVo>> queryList(@RequestBody @Valid FinishedTransferRecordQueryVo queryFinishedTransferRecordVo) {

        //1、信息转换处理
        FinishedTransferRecordQueryDto queryFinishedTransferRecordDto = FinishedTransferRecordMapper.INSTANCE.queryVo2Dto(queryFinishedTransferRecordVo);

        //2、查询处理
        List<FinishedTransferRecord> viewDtoList = biz.queryList(queryFinishedTransferRecordDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<FinishedTransferRecordGetVo> getVoList = FinishedTransferRecordMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询成品仓调拨记录表详情
     *
     * @param id 成品仓调拨记录表ID
     * @return 成品仓调拨记录表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据成品仓调拨记录表ID查询成品仓调拨记录表详情")
    public RestResult<FinishedTransferRecordGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        FinishedTransferRecord viewFinishedTransferRecordDto = biz.queryById(id);
        if (viewFinishedTransferRecordDto == null) {
            return RestResult.success(null);
        }

        FinishedTransferRecordGetVo getFinishedTransferRecordVo = FinishedTransferRecordMapper.INSTANCE.entity2Vo(viewFinishedTransferRecordDto);
        return RestResult.success(getFinishedTransferRecordVo);
    }

    /**
     *  查询成品仓调拨记录表列表
     *
     * @param queryVo 查询参数
     * @return {@link RestResult }<{@link List }<{@link PackingAreaReportBHGetVo }>>
     */
    @PostMapping("/queryRecordList")
    @Operation(summary = "查询成品仓调拨记录表列表")
    public RestResult<List<PackingAreaReportBHGetVo>> queryRecordList(@RequestBody @Valid FinishedTransferRecordQueryVo queryVo) {
        // 1、信息转换
        FinishedTransferRecordQueryDto queryDto = FinishedTransferRecordMapper.INSTANCE.queryVo2Dto(queryVo);

        List<PackingAreaReportBHGetVo> getVoList = service.queryRecordList(queryDto);
        return RestResult.success(getVoList);

    }


}
