package com.cnatii.mom.crop.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.add.SupermarketStockAddDto;
import com.cnatii.mom.common.crop.dto.modify.SupermarketStockModifyDto;
import com.cnatii.mom.common.crop.dto.query.SupermarketStockQueryDto;
import com.cnatii.mom.common.crop.dto.view.SupermarketStockViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.crop.biz.SupermarketStockBiz;
import com.cnatii.mom.crop.entity.SupermarketStock;
import com.cnatii.mom.crop.mapper.PageMapper;
import com.cnatii.mom.crop.mapper.SupermarketStockMapper;
import com.cnatii.mom.crop.service.SupermarketStockService;
import com.cnatii.mom.crop.vo.input.SupermarketStockPostVo;
import com.cnatii.mom.crop.vo.input.SupermarketStockPutVo;
import com.cnatii.mom.crop.vo.output.SupermarketStockGetVo;
import com.cnatii.mom.crop.vo.query.SupermarketStockQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 裁片库存表 前端控制器
 * </p>
 *
 * @author csy
 * @since 2023-11-11
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/supermarket-stock")
@Tag(name = "裁片库存表")
public class SupermarketStockController {

    private final SupermarketStockBiz biz;

    private final SupermarketStockService service;

    @Autowired(required = false)
    public SupermarketStockController(SupermarketStockBiz biz, SupermarketStockService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成裁片库存表
     *
     * @param postSupermarketStockVo 生成裁片库存表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增裁片库存表")
    public RestResult<String> add(@RequestBody @Valid SupermarketStockPostVo postSupermarketStockVo) {
        log.info("SupermarketStockController#add,请求参数信息为postSupermarketStockVo:{}", JsonUtils.toJsonString(postSupermarketStockVo));

        // 1、新增处理
        SupermarketStockAddDto addDto = SupermarketStockMapper.INSTANCE.postVo2Dto(postSupermarketStockVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新裁片库存表
     *
     * @param putSupermarketStockVo 更新裁片库存表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新裁片库存表")
    public RestResult<String> update(@RequestBody @Valid SupermarketStockPutVo putSupermarketStockVo) {
        log.info("SupermarketStockController#update,请求参数信息为putSupermarketStockVo:{}", JsonUtils.toJsonString(putSupermarketStockVo));

        // 1、更新处理
        SupermarketStockModifyDto modifyDto = SupermarketStockMapper.INSTANCE.putVo2Dto(putSupermarketStockVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除裁片库存表
     *
     * @param id 裁片库存表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除裁片库存表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("SupermarketStockController#delete,请求参数信息为id:{}", id);

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询裁片库存表列表
     *
     * @param querySupermarketStockVo 查询裁片库存表vo
     * @return 裁片库存表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询裁片库存表列表")
    public RestResult<List<SupermarketStockGetVo>> queryPage(@RequestBody @Valid SupermarketStockQueryVo querySupermarketStockVo) {
        log.info("SupermarketStockController#queryPage,请求参数信息为querySupermarketStockVo:{}", JsonUtils.toJsonString(querySupermarketStockVo));

        //1、信息转换处理
        SupermarketStockQueryDto querySupermarketStockDto = SupermarketStockMapper.INSTANCE.queryVo2Dto(querySupermarketStockVo);

        //2、查询处理
        PageInfo<SupermarketStockViewDto> pageInfo = service.querySupermarketStockPage(querySupermarketStockDto);

        List<SupermarketStockGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = SupermarketStockMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询裁片库存表列表（不分页）
     *
     * @param querySupermarketStockVo 查询裁片库存表vo
     * @return 裁片库存表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询裁片库存表列表")
    public RestResult<List<SupermarketStockGetVo>> queryList(@RequestBody @Valid SupermarketStockQueryVo querySupermarketStockVo) {
        log.info("SupermarketStockController#queryList,请求参数信息为querySupermarketStockVo:{}", JsonUtils.toJsonString(querySupermarketStockVo));

        //1、信息转换处理
        SupermarketStockQueryDto querySupermarketStockDto = SupermarketStockMapper.INSTANCE.queryVo2Dto(querySupermarketStockVo);

        //2、查询处理
        List<SupermarketStock> viewDtoList = biz.queryList(querySupermarketStockDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<SupermarketStockGetVo> getVoList = SupermarketStockMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询裁片库存表详情
     *
     * @param id 裁片库存表ID
     * @return 裁片库存表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据裁片库存表ID查询裁片库存表详情")
    public RestResult<SupermarketStockGetVo> queryById(@PathVariable String id) {
        log.info("SupermarketStockController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        SupermarketStockViewDto viewSupermarketStockDto = service.queryById(id);
        if (viewSupermarketStockDto == null) {
            return RestResult.success(null);
        }

        SupermarketStockGetVo getSupermarketStockVo = SupermarketStockMapper.INSTANCE.viewDto2Vo(viewSupermarketStockDto);
        return RestResult.success(getSupermarketStockVo);
    }

}
