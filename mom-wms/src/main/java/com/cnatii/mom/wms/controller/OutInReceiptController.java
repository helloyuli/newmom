package com.cnatii.mom.wms.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.wms.biz.OutInReceiptBiz;
import com.cnatii.mom.common.wms.dto.add.OutInReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.OutInReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.OutInReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.OutInReceiptViewDto;
import com.cnatii.mom.wms.entity.OutInReceipt;
import com.cnatii.mom.wms.mapper.InReceiptMapper;
import com.cnatii.mom.wms.mapper.PageMapper;
import com.cnatii.mom.wms.mapper.OutInReceiptMapper;
import com.cnatii.mom.wms.service.OutInReceiptService;
import com.cnatii.mom.wms.vo.input.OutInReceiptPostVo;
import com.cnatii.mom.wms.vo.input.OutInReceiptPutVo;
import com.cnatii.mom.wms.vo.output.OutInReceiptGetVo;
import com.cnatii.mom.wms.vo.query.InReceiptQueryVo;
import com.cnatii.mom.wms.vo.query.OutInReceiptQueryVo;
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
 * WMS出入库汇总 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-06-12
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/out-in-receipt")
@Tag(name = "WMS出入库汇总")
public class OutInReceiptController {

    private final OutInReceiptBiz biz;

    private final OutInReceiptService service;

    @Autowired(required = false)
    public OutInReceiptController(OutInReceiptBiz biz, OutInReceiptService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成WMS出入库汇总
     *
     * @param postOutInReceiptVo 生成WMS出入库汇总vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增WMS出入库汇总")
    public RestResult<String> add(@RequestBody @Valid OutInReceiptPostVo postOutInReceiptVo) {

        // 1、新增处理
        OutInReceiptAddDto addDto = OutInReceiptMapper.INSTANCE.postVo2Dto(postOutInReceiptVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新WMS出入库汇总
     *
     * @param putOutInReceiptVo 更新WMS出入库汇总vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新WMS出入库汇总")
    public RestResult<String> update(@RequestBody @Valid OutInReceiptPutVo putOutInReceiptVo) {

        // 1、更新处理
        OutInReceiptModifyDto modifyDto = OutInReceiptMapper.INSTANCE.putVo2Dto(putOutInReceiptVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除WMS出入库汇总
     *
     * @param id WMS出入库汇总Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除WMS出入库汇总")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询WMS出入库汇总列表
     *
     * @param queryOutInReceiptVo 查询WMS出入库汇总vo
     * @return WMS出入库汇总列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询WMS出入库汇总列表")
    public RestResult<List<OutInReceiptGetVo>> queryPage(@RequestBody @Valid OutInReceiptQueryVo queryOutInReceiptVo) {

        //1、信息转换处理
        OutInReceiptQueryDto queryOutInReceiptDto = OutInReceiptMapper.INSTANCE.queryVo2Dto(queryOutInReceiptVo);

        //2、查询处理
        PageInfo<OutInReceiptViewDto> pageInfo = service.queryOutInReceiptPage(queryOutInReceiptDto);

        List<OutInReceiptGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = OutInReceiptMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询WMS出入库汇总列表（不分页）
     *
     * @param queryOutInReceiptVo 查询WMS出入库汇总vo
     * @return WMS出入库汇总列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询WMS出入库汇总列表")
    public RestResult<List<OutInReceiptGetVo>> queryList(@RequestBody @Valid OutInReceiptQueryVo queryOutInReceiptVo) {

        //1、信息转换处理
        OutInReceiptQueryDto queryOutInReceiptDto = OutInReceiptMapper.INSTANCE.queryVo2Dto(queryOutInReceiptVo);

        //2、查询处理
        List<OutInReceipt> viewDtoList = biz.queryList(queryOutInReceiptDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<OutInReceiptGetVo> getVoList = OutInReceiptMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询WMS出入库汇总详情
     *
     * @param id WMS出入库汇总ID
     * @return WMS出入库汇总信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据WMS出入库汇总ID查询WMS出入库汇总详情")
    public RestResult<OutInReceiptGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        OutInReceipt viewOutInReceiptDto = biz.queryById(id);
        if (viewOutInReceiptDto == null) {
            return RestResult.success(null);
        }

        OutInReceiptGetVo getOutInReceiptVo = OutInReceiptMapper.INSTANCE.entity2Vo(viewOutInReceiptDto);
        return RestResult.success(getOutInReceiptVo);
    }


    /**
     * 导出入库汇总数据
     *
     * @param param 查询vo
     * @return 导出出入库汇总数据
     */
    @PostMapping("/export")
    @Operation(summary = "导出出入库汇总数据")
    public void export(@RequestBody @Valid OutInReceiptQueryVo param, HttpServletResponse response) {
        service.export(OutInReceiptMapper.INSTANCE.queryVo2Dto(param), response);
    }

}
