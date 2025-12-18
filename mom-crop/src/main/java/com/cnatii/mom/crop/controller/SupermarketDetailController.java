package com.cnatii.mom.crop.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketDetailViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.crop.biz.SupermarketDetailBiz;
import com.cnatii.mom.crop.entity.SupermarketDetail;
import com.cnatii.mom.crop.mapper.PageMapper;
import com.cnatii.mom.crop.mapper.SupermarketDetailMapper;
import com.cnatii.mom.crop.service.SupermarketDetailService;
import com.cnatii.mom.crop.vo.output.SupermarketDetailGetVo;
import com.cnatii.mom.crop.vo.query.SupermarketDetailQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 裁片超市详情 前端控制器
 * </p>
 *
 * @author csy
 * @since 2023-11-10
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/supermarket-detail")
@Tag(name = "裁片超市详情")
public class SupermarketDetailController {

    private final SupermarketDetailBiz biz;

    private final SupermarketDetailService service;

    @Autowired(required = false)
    public SupermarketDetailController(SupermarketDetailBiz biz, SupermarketDetailService service) {
        this.biz = biz;
        this.service = service;
    }

    /**
     * 分页查询裁片超市详情列表
     *
     * @param querySupermarketDetailVo 查询裁片超市详情vo
     * @return 裁片超市详情列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询裁片超市详情列表")
    public RestResult<List<SupermarketDetailGetVo>> queryPage(@RequestBody @Valid SupermarketDetailQueryVo querySupermarketDetailVo) {
        log.info("SupermarketDetailController#queryPage,请求参数信息为querySupermarketDetailVo:{}", JsonUtils.toJsonString(querySupermarketDetailVo));

        //1、信息转换处理
        CropSupermarketDetailQueryDto queryDetailDto = SupermarketDetailMapper.INSTANCE.queryVo2Dto(querySupermarketDetailVo);

        //2、查询处理
        PageInfo<CropSupermarketDetailViewDto> pageInfo = service.querySupermarketDetailPage(queryDetailDto);

        List<SupermarketDetailGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = SupermarketDetailMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询裁片超市详情列表（不分页）
     *
     * @param querySupermarketDetailVo 查询裁片超市详情vo
     * @return 裁片超市详情列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询裁片超市详情列表")
    public RestResult<List<SupermarketDetailGetVo>> queryList(@RequestBody @Valid SupermarketDetailQueryVo querySupermarketDetailVo) {
        log.info("SupermarketDetailController#queryList,请求参数信息为querySupermarketDetailVo:{}", JsonUtils.toJsonString(querySupermarketDetailVo));

        //1、信息转换处理
        CropSupermarketDetailQueryDto querySupermarketDetailDto = SupermarketDetailMapper.INSTANCE.queryVo2Dto(querySupermarketDetailVo);

        //2、查询处理
        List<SupermarketDetail> viewDtoList = biz.queryList(querySupermarketDetailDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<SupermarketDetailGetVo> getVoList = SupermarketDetailMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询裁片超市详情详情
     *
     * @param id 裁片超市详情ID
     * @return 裁片超市详情信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据裁片超市详情ID查询裁片超市详情详情")
    public RestResult<SupermarketDetailGetVo> queryById(@PathVariable String id) {
        log.info("SupermarketDetailController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        SupermarketDetail viewSupermarketDetailDto = biz.queryById(id);
        if (viewSupermarketDetailDto == null) {
            return RestResult.success(null);
        }

        SupermarketDetailGetVo getSupermarketDetailVo = SupermarketDetailMapper.INSTANCE.entity2Vo(viewSupermarketDetailDto);
        return RestResult.success(getSupermarketDetailVo);
    }


    @PostMapping("/exportXls")
    @Operation(summary = "裁片出入库明细导出")
    public void exportXls(HttpServletResponse response, @RequestBody @Valid SupermarketDetailQueryVo querySupermarketDetailVo) {
        CropSupermarketDetailQueryDto querySupermarketDetailDto = SupermarketDetailMapper.INSTANCE.queryVo2Dto(querySupermarketDetailVo);

        //3、查询处理
        service.exportXls(response,querySupermarketDetailDto);
    }
}
