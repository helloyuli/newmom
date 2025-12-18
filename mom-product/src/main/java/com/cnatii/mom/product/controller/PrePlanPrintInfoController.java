package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.PrePlanPrintInfoBiz;
import com.cnatii.mom.common.product.dto.add.PrePlanPrintInfoAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanPrintInfoModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanPrintInfoQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanPrintInfoViewDto;
import com.cnatii.mom.product.entity.PrePlanPrintInfo;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.PrePlanPrintInfoMapper;
import com.cnatii.mom.product.vo.input.PrePlanPrintInfoPostVo;
import com.cnatii.mom.product.vo.input.PrePlanPrintInfoPutVo;
import com.cnatii.mom.product.vo.output.PrePlanPrintInfoGetVo;
import com.cnatii.mom.product.vo.query.PrePlanPrintInfoQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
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
 * 产前计划-印绣花信息 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/pre-plan-print-info")
@Tag(name = "产前计划-印绣花信息")
public class PrePlanPrintInfoController {

    private final PrePlanPrintInfoBiz biz;

    @Autowired(required = false)
    public PrePlanPrintInfoController(PrePlanPrintInfoBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成产前计划-印绣花信息
     *
     * @param postPrePlanPrintInfoVo 生成产前计划-印绣花信息vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增产前计划-印绣花信息")
    public RestResult<String> add(@RequestBody @Valid PrePlanPrintInfoPostVo postPrePlanPrintInfoVo) {

        // 1、新增处理
        PrePlanPrintInfoAddDto addDto = PrePlanPrintInfoMapper.INSTANCE.postVo2Dto(postPrePlanPrintInfoVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新产前计划-印绣花信息
     *
     * @param putPrePlanPrintInfoVo 更新产前计划-印绣花信息vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新产前计划-印绣花信息")
    public RestResult<String> update(@RequestBody @Valid PrePlanPrintInfoPutVo putPrePlanPrintInfoVo) {

        // 1、更新处理
        PrePlanPrintInfoModifyDto modifyDto = PrePlanPrintInfoMapper.INSTANCE.putVo2Dto(putPrePlanPrintInfoVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除产前计划-印绣花信息
     *
     * @param id 产前计划-印绣花信息Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除产前计划-印绣花信息")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询产前计划-印绣花信息列表
     *
     * @param queryPrePlanPrintInfoVo 查询产前计划-印绣花信息vo
     * @return 产前计划-印绣花信息列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询产前计划-印绣花信息列表")
    public RestResult<List<PrePlanPrintInfoGetVo>> queryPage(@RequestBody @Valid PrePlanPrintInfoQueryVo queryPrePlanPrintInfoVo) {

        //1、信息转换处理
        PrePlanPrintInfoQueryDto queryPrePlanPrintInfoDto = PrePlanPrintInfoMapper.INSTANCE.queryVo2Dto(queryPrePlanPrintInfoVo);

        //2、查询处理
        PageInfo<PrePlanPrintInfoViewDto> pageInfo = biz.queryPrePlanPrintInfoPage(queryPrePlanPrintInfoDto);

        List<PrePlanPrintInfoGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PrePlanPrintInfoMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询产前计划-印绣花信息列表（不分页）
     *
     * @param queryPrePlanPrintInfoVo 查询产前计划-印绣花信息vo
     * @return 产前计划-印绣花信息列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询产前计划-印绣花信息列表")
    public RestResult<List<PrePlanPrintInfoGetVo>> queryList(@RequestBody @Valid PrePlanPrintInfoQueryVo queryPrePlanPrintInfoVo) {

        //1、信息转换处理
        PrePlanPrintInfoQueryDto queryPrePlanPrintInfoDto = PrePlanPrintInfoMapper.INSTANCE.queryVo2Dto(queryPrePlanPrintInfoVo);

        //2、查询处理
        List<PrePlanPrintInfo> viewDtoList = biz.queryList(queryPrePlanPrintInfoDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<PrePlanPrintInfoGetVo> getVoList = PrePlanPrintInfoMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询产前计划-印绣花信息详情
     *
     * @param id 产前计划-印绣花信息ID
     * @return 产前计划-印绣花信息信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据产前计划-印绣花信息ID查询产前计划-印绣花信息详情")
    public RestResult<PrePlanPrintInfoGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        PrePlanPrintInfo viewPrePlanPrintInfoDto = biz.queryById(id);
        if (viewPrePlanPrintInfoDto == null) {
            return RestResult.success(null);
        }

        PrePlanPrintInfoGetVo getPrePlanPrintInfoVo = PrePlanPrintInfoMapper.INSTANCE.entity2Vo(viewPrePlanPrintInfoDto);
        return RestResult.success(getPrePlanPrintInfoVo);
    }

}
