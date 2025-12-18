package com.cnatii.mom.hanger.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.hanger.biz.TransferEfficiencySpecifyTimeBiz;
import com.cnatii.mom.common.hanger.dto.add.TransferEfficiencySpecifyTimeAddDto;
import com.cnatii.mom.common.hanger.dto.modify.TransferEfficiencySpecifyTimeModifyDto;
import com.cnatii.mom.common.hanger.dto.query.TransferEfficiencySpecifyTimeQueryDto;
import com.cnatii.mom.common.hanger.dto.view.TransferEfficiencySpecifyTimeViewDto;
import com.cnatii.mom.hanger.entity.TransferEfficiencySpecifyTime;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.TransferEfficiencySpecifyTimeMapper;
import com.cnatii.mom.hanger.service.TransferEfficiencySpecifyTimeService;
import com.cnatii.mom.hanger.vo.input.TransferEfficiencySpecifyTimePostVo;
import com.cnatii.mom.hanger.vo.input.TransferEfficiencySpecifyTimePutVo;
import com.cnatii.mom.hanger.vo.output.TransferEfficiencySpecifyTimeGetVo;
import com.cnatii.mom.hanger.vo.query.TransferEfficiencySpecifyTimeQueryVo;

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
 * 转款效率指定时间表 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-08-19
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/transfer-efficiency-specify-time")
@Tag(name = "转款效率指定时间表")
public class TransferEfficiencySpecifyTimeController {

    private final TransferEfficiencySpecifyTimeBiz biz;

    @Resource
    private TransferEfficiencySpecifyTimeService service;

    @Autowired(required = false)
    public TransferEfficiencySpecifyTimeController(TransferEfficiencySpecifyTimeBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成转款效率指定时间表
     *
     * @param postTransferEfficiencySpecifyTimeVo 生成转款效率指定时间表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增转款效率指定时间表")
    public RestResult<String> add(@RequestBody @Valid TransferEfficiencySpecifyTimePostVo postTransferEfficiencySpecifyTimeVo) {

        // 1、新增处理
        TransferEfficiencySpecifyTimeAddDto addDto = TransferEfficiencySpecifyTimeMapper.INSTANCE.postVo2Dto(postTransferEfficiencySpecifyTimeVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新转款效率指定时间表
     *
     * @param putTransferEfficiencySpecifyTimeVos 更新转款效率指定时间表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新转款效率指定时间表")
    public RestResult<String> update(@RequestBody @Valid List<TransferEfficiencySpecifyTimePutVo> putTransferEfficiencySpecifyTimeVos) {

        // 1、更新处理
        List<TransferEfficiencySpecifyTimeModifyDto> modifyDtos = TransferEfficiencySpecifyTimeMapper.INSTANCE.putVoList2DtoList(putTransferEfficiencySpecifyTimeVos);

        Boolean updateFlg = service.update(modifyDtos);

        return updateFlg ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }


    /**
     * 删除转款效率指定时间表
     *
     * @param id 转款效率指定时间表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除转款效率指定时间表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询转款效率指定时间表列表
     *
     * @param queryTransferEfficiencySpecifyTimeVo 查询转款效率指定时间表vo
     * @return 转款效率指定时间表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询转款效率指定时间表列表")
    public RestResult<List<TransferEfficiencySpecifyTimeGetVo>> queryPage(@RequestBody @Valid TransferEfficiencySpecifyTimeQueryVo queryTransferEfficiencySpecifyTimeVo) {

        //1、信息转换处理
        TransferEfficiencySpecifyTimeQueryDto queryTransferEfficiencySpecifyTimeDto = TransferEfficiencySpecifyTimeMapper.INSTANCE.queryVo2Dto(queryTransferEfficiencySpecifyTimeVo);

        //2、查询处理
        PageInfo<TransferEfficiencySpecifyTimeViewDto> pageInfo = service.queryTransferEfficiencySpecifyTimePage(queryTransferEfficiencySpecifyTimeDto);

        List<TransferEfficiencySpecifyTimeGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = TransferEfficiencySpecifyTimeMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询转款效率指定时间表列表（不分页）
     *
     * @param queryTransferEfficiencySpecifyTimeVo 查询转款效率指定时间表vo
     * @return 转款效率指定时间表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询转款效率指定时间表列表")
    public RestResult<List<TransferEfficiencySpecifyTimeGetVo>> queryList(@RequestBody @Valid TransferEfficiencySpecifyTimeQueryVo queryTransferEfficiencySpecifyTimeVo) {

        //1、信息转换处理
        TransferEfficiencySpecifyTimeQueryDto queryTransferEfficiencySpecifyTimeDto = TransferEfficiencySpecifyTimeMapper.INSTANCE.queryVo2Dto(queryTransferEfficiencySpecifyTimeVo);

        //2、查询处理
        List<TransferEfficiencySpecifyTimeViewDto> viewDtoList = service.queryList(queryTransferEfficiencySpecifyTimeDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(new ArrayList<>());
        }
        List<TransferEfficiencySpecifyTimeGetVo> getVoList = TransferEfficiencySpecifyTimeMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询转款效率指定时间表详情
     *
     * @param id 转款效率指定时间表ID
     * @return 转款效率指定时间表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据转款效率指定时间表ID查询转款效率指定时间表详情")
    public RestResult<TransferEfficiencySpecifyTimeGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        TransferEfficiencySpecifyTime viewTransferEfficiencySpecifyTimeDto = biz.queryById(id);
        if (viewTransferEfficiencySpecifyTimeDto == null) {
            return RestResult.success(null);
        }

        TransferEfficiencySpecifyTimeGetVo getTransferEfficiencySpecifyTimeVo = TransferEfficiencySpecifyTimeMapper.INSTANCE.entity2Vo(viewTransferEfficiencySpecifyTimeDto);
        return RestResult.success(getTransferEfficiencySpecifyTimeVo);
    }

}
