package com.cnatii.mom.wms.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.wms.biz.ReturnTaskReceiptBiz;
import com.cnatii.mom.common.wms.dto.add.ReturnTaskReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.ReturnTaskReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.ReturnTaskReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.ReturnTaskReceiptViewDto;
import com.cnatii.mom.wms.entity.ReturnTaskReceipt;
import com.cnatii.mom.wms.mapper.PageMapper;
import com.cnatii.mom.wms.mapper.ReturnTaskReceiptMapper;
import com.cnatii.mom.wms.service.ReturnTaskReceiptService;
import com.cnatii.mom.wms.vo.input.ReturnTaskReceiptPostVo;
import com.cnatii.mom.wms.vo.input.ReturnTaskReceiptPutVo;
import com.cnatii.mom.wms.vo.output.ReturnTaskReceiptGetVo;
import com.cnatii.mom.wms.vo.query.ReturnTaskReceiptQueryVo;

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
 * 退货任务 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-12-27
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/return-task-receipt")
@RequiredArgsConstructor
@Tag(name = "退货任务")
public class ReturnTaskReceiptController {

    private final ReturnTaskReceiptBiz biz;
    private final ReturnTaskReceiptService service;


    /**
     * 生成退货任务
     *
     * @param postReturnTaskReceiptVo 生成退货任务vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增退货任务")
    public RestResult<String> add(@RequestBody @Valid ReturnTaskReceiptPostVo postReturnTaskReceiptVo) {

        // 1、新增处理
        ReturnTaskReceiptAddDto addDto = ReturnTaskReceiptMapper.INSTANCE.postVo2Dto(postReturnTaskReceiptVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("提交成功") : RestResult.fail("提交失败");
    }


    /**
     * 更新退货任务
     *
     * @param putReturnTaskReceiptVo 更新退货任务vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新退货任务")
    public RestResult<String> update(@RequestBody @Valid ReturnTaskReceiptPutVo putReturnTaskReceiptVo) {

        // 1、更新处理
        ReturnTaskReceiptModifyDto modifyDto = ReturnTaskReceiptMapper.INSTANCE.putVo2Dto(putReturnTaskReceiptVo);

        service.update(modifyDto);

        return RestResult.success("更新成功");
    }


    /**
     * 取消退货任务
     *
     * @param putReturnTaskReceiptVo 将退货任务收据放入vo
     * @return {@link RestResult }<{@link String }>
     * @author lifuhao
     * @date 2024/12/29 17:02:30
     */
    @PutMapping("/cancelReturnTask")
    @Operation(summary = "取消退货任务")
    public RestResult<String> cancelReturnTask(@RequestBody @Valid ReturnTaskReceiptPutVo putReturnTaskReceiptVo) {

        // 1、更新处理
        ReturnTaskReceiptModifyDto modifyDto = ReturnTaskReceiptMapper.INSTANCE.putVo2Dto(putReturnTaskReceiptVo);

        Boolean updateFlg = service.cancelReturnTask(modifyDto);

        return updateFlg ? RestResult.success("取消成功") : RestResult.fail("取消失败");
    }


    /**
     * 删除退货任务
     *
     * @param id 退货任务Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除退货任务")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询退货任务列表
     *
     * @param queryReturnTaskReceiptVo 查询退货任务vo
     * @return 退货任务列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询退货任务列表")
    public RestResult<List<ReturnTaskReceiptGetVo>> queryPage(@RequestBody @Valid ReturnTaskReceiptQueryVo queryReturnTaskReceiptVo) {

        //1、信息转换处理
        ReturnTaskReceiptQueryDto queryReturnTaskReceiptDto = ReturnTaskReceiptMapper.INSTANCE.queryVo2Dto(queryReturnTaskReceiptVo);

        //2、查询处理
        PageInfo<ReturnTaskReceiptViewDto> pageInfo = service.queryReturnTaskReceiptPage(queryReturnTaskReceiptDto.setDelFlag(Boolean.FALSE));

        List<ReturnTaskReceiptGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ReturnTaskReceiptMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询退货任务列表（不分页）
     *
     * @param queryReturnTaskReceiptVo 查询退货任务vo
     * @return 退货任务列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询退货任务列表")
    public RestResult<List<ReturnTaskReceiptGetVo>> queryList(@RequestBody @Valid ReturnTaskReceiptQueryVo queryReturnTaskReceiptVo) {

        //1、信息转换处理
        ReturnTaskReceiptQueryDto queryReturnTaskReceiptDto = ReturnTaskReceiptMapper.INSTANCE.queryVo2Dto(queryReturnTaskReceiptVo);

        //2、查询处理
        List<ReturnTaskReceipt> viewDtoList = biz.queryList(queryReturnTaskReceiptDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ReturnTaskReceiptGetVo> getVoList = ReturnTaskReceiptMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询退货任务详情
     *
     * @param id 退货任务ID
     * @return 退货任务信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据退货任务ID查询退货任务详情")
    public RestResult<ReturnTaskReceiptGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        ReturnTaskReceipt viewReturnTaskReceiptDto = biz.queryById(id);
        if (viewReturnTaskReceiptDto == null) {
            return RestResult.success(null);
        }

        ReturnTaskReceiptGetVo getReturnTaskReceiptVo = ReturnTaskReceiptMapper.INSTANCE.entity2Vo(viewReturnTaskReceiptDto);
        return RestResult.success(getReturnTaskReceiptVo);
    }

}
