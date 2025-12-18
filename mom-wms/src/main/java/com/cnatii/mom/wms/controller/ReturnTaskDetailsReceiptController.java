package com.cnatii.mom.wms.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.wms.biz.ReturnTaskDetailsReceiptBiz;
import com.cnatii.mom.common.wms.dto.add.ReturnTaskDetailsReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.ReturnTaskDetailsReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.ReturnTaskDetailsReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.ReturnTaskDetailsReceiptViewDto;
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
import lombok.RequiredArgsConstructor;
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
 * 退货任务明细(退货单) 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-12-27
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/return-task-details-receipt")
@RequiredArgsConstructor
@Tag(name = "退货任务明细(退货单)")
public class ReturnTaskDetailsReceiptController {

    private final ReturnTaskDetailsReceiptBiz biz;
    private final ReturnTaskDetailsReceiptService service;



    /**
     * 生成退货任务明细(退货单)
     *
     * @param postReturnTaskDetailsReceiptVo 生成退货任务明细(退货单)vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增退货任务明细(退货单)")
    public RestResult<String> add(@RequestBody @Valid ReturnTaskDetailsReceiptPostVo postReturnTaskDetailsReceiptVo) {

        // 1、新增处理
        ReturnTaskDetailsReceiptAddDto addDto = ReturnTaskDetailsReceiptMapper.INSTANCE.postVo2Dto(postReturnTaskDetailsReceiptVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新退货任务明细(退货单)
     *
     * @param putReturnTaskDetailsReceiptVo 更新退货任务明细(退货单)vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新退货任务明细(退货单)")
    public RestResult<String> update(@RequestBody @Valid ReturnTaskDetailsReceiptPutVo putReturnTaskDetailsReceiptVo) {

        // 1、更新处理
        ReturnTaskDetailsReceiptModifyDto modifyDto = ReturnTaskDetailsReceiptMapper.INSTANCE.putVo2Dto(putReturnTaskDetailsReceiptVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除退货任务明细(退货单)
     *
     * @param id 退货任务明细(退货单)Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除退货任务明细(退货单)")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询退货任务明细(退货单)列表
     *
     * @param queryReturnTaskDetailsReceiptVo 查询退货任务明细(退货单)vo
     * @return 退货任务明细(退货单)列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询退货任务明细(退货单)列表")
    public RestResult<List<ReturnTaskDetailsReceiptGetVo>> queryPage(@RequestBody @Valid ReturnTaskDetailsReceiptQueryVo queryReturnTaskDetailsReceiptVo) {

        //1、信息转换处理
        ReturnTaskDetailsReceiptQueryDto queryReturnTaskDetailsReceiptDto = ReturnTaskDetailsReceiptMapper.INSTANCE.queryVo2Dto(queryReturnTaskDetailsReceiptVo);

        //2、查询处理
        PageInfo<ReturnTaskDetailsReceiptViewDto> pageInfo = service.queryReturnTaskDetailsReceiptPage(queryReturnTaskDetailsReceiptDto.setDelFlag(Boolean.FALSE));

        List<ReturnTaskDetailsReceiptGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ReturnTaskDetailsReceiptMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询退货任务明细(退货单)列表（不分页）
     *
     * @param queryReturnTaskDetailsReceiptVo 查询退货任务明细(退货单)vo
     * @return 退货任务明细(退货单)列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询退货任务明细(退货单)列表")
    public RestResult<List<ReturnTaskDetailsReceiptGetVo>> queryList(@RequestBody @Valid ReturnTaskDetailsReceiptQueryVo queryReturnTaskDetailsReceiptVo) {

        //1、信息转换处理
        ReturnTaskDetailsReceiptQueryDto queryReturnTaskDetailsReceiptDto = ReturnTaskDetailsReceiptMapper.INSTANCE.queryVo2Dto(queryReturnTaskDetailsReceiptVo);

        //2、查询处理
        List<ReturnTaskDetailsReceiptViewDto> viewDtoList = service.queryList(queryReturnTaskDetailsReceiptDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ReturnTaskDetailsReceiptGetVo> getVoList = ReturnTaskDetailsReceiptMapper.INSTANCE.viewDtoList2Vo(viewDtoList);

        return RestResult.success(getVoList);
    }


    /**
     * 查询退货任务明细(退货单)详情
     *
     * @param id 退货任务明细(退货单)ID
     * @return 退货任务明细(退货单)信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据退货任务明细(退货单)ID查询退货任务明细(退货单)详情")
    public RestResult<ReturnTaskDetailsReceiptGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        ReturnTaskDetailsReceipt viewReturnTaskDetailsReceiptDto = biz.queryById(id);
        if (viewReturnTaskDetailsReceiptDto == null) {
            return RestResult.success(null);
        }

        ReturnTaskDetailsReceiptGetVo getReturnTaskDetailsReceiptVo = ReturnTaskDetailsReceiptMapper.INSTANCE.entity2Vo(viewReturnTaskDetailsReceiptDto);
        return RestResult.success(getReturnTaskDetailsReceiptVo);
    }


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
