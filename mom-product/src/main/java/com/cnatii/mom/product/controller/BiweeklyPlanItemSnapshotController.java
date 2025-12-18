package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.BiweeklyPlanItemSnapshotBiz;
import com.cnatii.mom.common.product.dto.add.BiweeklyPlanItemSnapshotAddDto;
import com.cnatii.mom.common.product.dto.modify.BiweeklyPlanItemSnapshotModifyDto;
import com.cnatii.mom.common.product.dto.query.BiweeklyPlanItemSnapshotQueryDto;
import com.cnatii.mom.common.product.dto.view.BiweeklyPlanItemSnapshotViewDto;
import com.cnatii.mom.product.entity.BiweeklyPlanItemSnapshot;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.BiweeklyPlanItemSnapshotMapper;
import com.cnatii.mom.product.vo.input.BiweeklyPlanItemSnapshotPostVo;
import com.cnatii.mom.product.vo.input.BiweeklyPlanItemSnapshotPutVo;
import com.cnatii.mom.product.vo.output.BiweeklyPlanItemSnapshotGetVo;
import com.cnatii.mom.product.vo.query.BiweeklyPlanItemSnapshotQueryVo;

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
 * 双周计划明细表推送副本 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2025-03-16
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/biweekly-plan-item-snapshot")
@Tag(name = "双周计划明细表推送副本")
public class BiweeklyPlanItemSnapshotController {

    private final BiweeklyPlanItemSnapshotBiz biz;

    @Autowired(required = false)
    public BiweeklyPlanItemSnapshotController(BiweeklyPlanItemSnapshotBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成双周计划明细表推送副本
     *
     * @param postBiweeklyPlanItemSnapshotVo 生成双周计划明细表推送副本vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增双周计划明细表推送副本")
    public RestResult<String> add(@RequestBody @Valid BiweeklyPlanItemSnapshotPostVo postBiweeklyPlanItemSnapshotVo) {

        // 1、新增处理
        BiweeklyPlanItemSnapshotAddDto addDto = BiweeklyPlanItemSnapshotMapper.INSTANCE.postVo2Dto(postBiweeklyPlanItemSnapshotVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新双周计划明细表推送副本
     *
     * @param putBiweeklyPlanItemSnapshotVo 更新双周计划明细表推送副本vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新双周计划明细表推送副本")
    public RestResult<String> update(@RequestBody @Valid BiweeklyPlanItemSnapshotPutVo putBiweeklyPlanItemSnapshotVo) {

        // 1、更新处理
        BiweeklyPlanItemSnapshotModifyDto modifyDto = BiweeklyPlanItemSnapshotMapper.INSTANCE.putVo2Dto(putBiweeklyPlanItemSnapshotVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除双周计划明细表推送副本
     *
     * @param id 双周计划明细表推送副本Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除双周计划明细表推送副本")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询双周计划明细表推送副本列表
     *
     * @param queryBiweeklyPlanItemSnapshotVo 查询双周计划明细表推送副本vo
     * @return 双周计划明细表推送副本列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询双周计划明细表推送副本列表")
    public RestResult<List<BiweeklyPlanItemSnapshotGetVo>> queryPage(@RequestBody @Valid BiweeklyPlanItemSnapshotQueryVo queryBiweeklyPlanItemSnapshotVo) {

        //1、信息转换处理
        BiweeklyPlanItemSnapshotQueryDto queryBiweeklyPlanItemSnapshotDto = BiweeklyPlanItemSnapshotMapper.INSTANCE.queryVo2Dto(queryBiweeklyPlanItemSnapshotVo);

        //2、查询处理
        PageInfo<BiweeklyPlanItemSnapshotViewDto> pageInfo = biz.queryBiweeklyPlanItemSnapshotPage(queryBiweeklyPlanItemSnapshotDto);

        List<BiweeklyPlanItemSnapshotGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = BiweeklyPlanItemSnapshotMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询双周计划明细表推送副本列表（不分页）
     *
     * @param queryBiweeklyPlanItemSnapshotVo 查询双周计划明细表推送副本vo
     * @return 双周计划明细表推送副本列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询双周计划明细表推送副本列表")
    public RestResult<List<BiweeklyPlanItemSnapshotGetVo>> queryList(@RequestBody @Valid BiweeklyPlanItemSnapshotQueryVo queryBiweeklyPlanItemSnapshotVo) {

        //1、信息转换处理
        BiweeklyPlanItemSnapshotQueryDto queryBiweeklyPlanItemSnapshotDto = BiweeklyPlanItemSnapshotMapper.INSTANCE.queryVo2Dto(queryBiweeklyPlanItemSnapshotVo);

        //2、查询处理
        List<BiweeklyPlanItemSnapshot> viewDtoList = biz.queryList(queryBiweeklyPlanItemSnapshotDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<BiweeklyPlanItemSnapshotGetVo> getVoList = BiweeklyPlanItemSnapshotMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询双周计划明细表推送副本详情
     *
     * @param id 双周计划明细表推送副本ID
     * @return 双周计划明细表推送副本信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据双周计划明细表推送副本ID查询双周计划明细表推送副本详情")
    public RestResult<BiweeklyPlanItemSnapshotGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        BiweeklyPlanItemSnapshot viewBiweeklyPlanItemSnapshotDto = biz.queryById(id);
        if (viewBiweeklyPlanItemSnapshotDto == null) {
            return RestResult.success(null);
        }

        BiweeklyPlanItemSnapshotGetVo getBiweeklyPlanItemSnapshotVo = BiweeklyPlanItemSnapshotMapper.INSTANCE.entity2Vo(viewBiweeklyPlanItemSnapshotDto);
        return RestResult.success(getBiweeklyPlanItemSnapshotVo);
    }

}
