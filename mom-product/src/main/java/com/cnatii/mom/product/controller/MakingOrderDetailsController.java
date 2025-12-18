package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.MakingOrderDetailsBiz;
import com.cnatii.mom.common.product.dto.add.MakingOrderDetailsAddDto;
import com.cnatii.mom.common.product.dto.modify.MakingOrderDetailsModifyDto;
import com.cnatii.mom.common.product.dto.query.MakingOrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.MakingOrderDetailsViewDto;
import com.cnatii.mom.product.entity.MakingOrderDetails;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.MakingOrderDetailsMapper;
import com.cnatii.mom.product.vo.input.MakingOrderDetailsPostVo;
import com.cnatii.mom.product.vo.input.MakingOrderDetailsPutVo;
import com.cnatii.mom.product.vo.output.MakingOrderDetailsGetVo;
import com.cnatii.mom.product.vo.query.MakingOrderDetailsQueryVo;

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
 * 生产制单详情表 前端控制器
 * </p>
 *
 * @author zyj
 * @since 2025-12-17
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/making-order-details")
@Tag(name = "生产制单详情表")
public class MakingOrderDetailsController {

    private final MakingOrderDetailsBiz biz;

    @Autowired(required = false)
    public MakingOrderDetailsController(MakingOrderDetailsBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成生产制单详情表
     *
     * @param postMakingOrderDetailsVo 生成生产制单详情表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增生产制单详情表")
    public RestResult<String> add(@RequestBody @Valid MakingOrderDetailsPostVo postMakingOrderDetailsVo) {

        // 1、新增处理
        MakingOrderDetailsAddDto addDto = MakingOrderDetailsMapper.INSTANCE.postVo2Dto(postMakingOrderDetailsVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新生产制单详情表
     *
     * @param putMakingOrderDetailsVo 更新生产制单详情表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新生产制单详情表")
    public RestResult<String> update(@RequestBody @Valid MakingOrderDetailsPutVo putMakingOrderDetailsVo) {

        // 1、更新处理
        MakingOrderDetailsModifyDto modifyDto = MakingOrderDetailsMapper.INSTANCE.putVo2Dto(putMakingOrderDetailsVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除生产制单详情表
     *
     * @param id 生产制单详情表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除生产制单详情表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询生产制单详情表列表
     *
     * @param queryMakingOrderDetailsVo 查询生产制单详情表vo
     * @return 生产制单详情表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询生产制单详情表列表")
    public RestResult<List<MakingOrderDetailsGetVo>> queryPage(@RequestBody @Valid MakingOrderDetailsQueryVo queryMakingOrderDetailsVo) {

        //1、信息转换处理
        MakingOrderDetailsQueryDto queryMakingOrderDetailsDto = MakingOrderDetailsMapper.INSTANCE.queryVo2Dto(queryMakingOrderDetailsVo);

        //2、查询处理
        PageInfo<MakingOrderDetailsViewDto> pageInfo = biz.queryMakingOrderDetailsPage(queryMakingOrderDetailsDto);

        List<MakingOrderDetailsGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = MakingOrderDetailsMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询生产制单详情表列表（不分页）
     *
     * @param queryMakingOrderDetailsVo 查询生产制单详情表vo
     * @return 生产制单详情表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询生产制单详情表列表")
    public RestResult<List<MakingOrderDetailsGetVo>> queryList(@RequestBody @Valid MakingOrderDetailsQueryVo queryMakingOrderDetailsVo) {

        //1、信息转换处理
        MakingOrderDetailsQueryDto queryMakingOrderDetailsDto = MakingOrderDetailsMapper.INSTANCE.queryVo2Dto(queryMakingOrderDetailsVo);

        //2、查询处理
        List<MakingOrderDetails> viewDtoList = biz.queryList(queryMakingOrderDetailsDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<MakingOrderDetailsGetVo> getVoList = MakingOrderDetailsMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询生产制单详情表详情
     *
     * @param id 生产制单详情表ID
     * @return 生产制单详情表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据生产制单详情表ID查询生产制单详情表详情")
    public RestResult<MakingOrderDetailsGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        MakingOrderDetails viewMakingOrderDetailsDto = biz.queryById(id);
        if (viewMakingOrderDetailsDto == null) {
            return RestResult.success(null);
        }

        MakingOrderDetailsGetVo getMakingOrderDetailsVo = MakingOrderDetailsMapper.INSTANCE.entity2Vo(viewMakingOrderDetailsDto);
        return RestResult.success(getMakingOrderDetailsVo);
    }

}
