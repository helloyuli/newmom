package com.cnatii.mom.hanger.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.hanger.dto.add.BirdStorageAddDto;
import com.cnatii.mom.common.hanger.dto.modify.BirdStorageModifyDto;
import com.cnatii.mom.common.hanger.dto.query.BirdStorageQueryDto;
import com.cnatii.mom.common.hanger.dto.view.BirdStorageViewDto;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.hanger.biz.BirdStorageBiz;
import com.cnatii.mom.hanger.entity.BirdStorage;
import com.cnatii.mom.hanger.mapper.BirdStorageMapper;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.service.BirdStorageService;
import com.cnatii.mom.hanger.vo.input.BirdStoragePostVo;
import com.cnatii.mom.hanger.vo.input.BirdStoragePutVo;
import com.cnatii.mom.hanger.vo.output.BirdStorageGetVo;
import com.cnatii.mom.hanger.vo.query.BirdStorageQueryVo;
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
 * 鸟勾存储站位库存 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-03-27
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/bird-storage")
@Tag(name = "鸟勾存储站位库存")
public class BirdStorageController {

    private final BirdStorageBiz biz;

    private final BirdStorageService service;

    @Autowired(required = false)
    public BirdStorageController(BirdStorageBiz biz, BirdStorageService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成鸟勾存储站位库存
     *
     * @param postBirdStorageVo 生成鸟勾存储站位库存vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增鸟勾存储站位库存")
    public RestResult<String> add(@RequestBody @Valid BirdStoragePostVo postBirdStorageVo) {

        // 1、新增处理
        BirdStorageAddDto addDto = BirdStorageMapper.INSTANCE.postVo2Dto(postBirdStorageVo);

        String addFlg = biz.add(addDto);

        return CommonStringUtils.isNotEmpty(addFlg) ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新鸟勾存储站位库存
     *
     * @param putBirdStorageVo 更新鸟勾存储站位库存vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新鸟勾存储站位库存")
    public RestResult<String> update(@RequestBody @Valid BirdStoragePutVo putBirdStorageVo) {

        // 1、更新处理
        BirdStorageModifyDto modifyDto = BirdStorageMapper.INSTANCE.putVo2Dto(putBirdStorageVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除鸟勾存储站位库存
     *
     * @param id 鸟勾存储站位库存Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除鸟勾存储站位库存")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询鸟勾存储站位库存列表
     *
     * @param queryBirdStorageVo 查询鸟勾存储站位库存vo
     * @return 鸟勾存储站位库存列表
     */
    @PostMapping("/page")
    @Operation(summary = "出库方案-根据条件分页查询鸟勾存储站位库存列表")
    public RestResult<List<BirdStorageGetVo>> queryPage(@RequestBody @Valid BirdStorageQueryVo queryBirdStorageVo) {

        //1、信息转换处理
        BirdStorageQueryDto queryBirdStorageDto = BirdStorageMapper.INSTANCE.queryVo2Dto(queryBirdStorageVo);

        //2、查询处理
        PageInfo<BirdStorageViewDto> pageInfo = biz.queryBirdStoragePage(queryBirdStorageDto);

        List<BirdStorageGetVo> getVoList = new ArrayList<>();
        List<TotalVO> totalList = new ArrayList<>(1);
        if (pageInfo != null) {
            getVoList = BirdStorageMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
            //4.衣架数量合计
            Integer totalNum = getVoList.stream().mapToInt(BirdStorageGetVo::getBridStorageSum).sum();
            totalList.add(TotalVO.builder().title("衣架数量合计").number(String.valueOf(totalNum)).build());
        }


        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page,totalList);
    }


    /**
     * 分页查询库存管理列表
     *
     * @param queryBirdStorageVo 查询库存管理vo
     * @return 库存管理
     */
    @PostMapping("/queryStockPage")
    @Operation(summary = "库存管理-根据条件分页查询鸟勾存储站位库存列表")
    public RestResult<List<BirdStorageGetVo>> queryInventory(@RequestBody @Valid BirdStorageQueryVo queryBirdStorageVo) {

        //1、信息转换处理
        BirdStorageQueryDto queryBirdStorageDto = BirdStorageMapper.INSTANCE.queryVo2Dto(queryBirdStorageVo);

        //2、查询处理
        PageInfo<BirdStorageViewDto> pageInfo = biz.queryBirdStoragePage(queryBirdStorageDto);

        List<BirdStorageGetVo> getVoList = new ArrayList<>();
        List<TotalVO> totalList = new ArrayList<>(1);
        if (pageInfo != null) {
            getVoList = BirdStorageMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
            //4.入库数量合计
            Integer totalNum = getVoList.stream().mapToInt(BirdStorageGetVo::getBridStorageSum).sum();
            totalList.add(TotalVO.builder().title("入库数量合计").number(String.valueOf(totalNum)).build());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page,totalList);
    }




    /**
     * 查询鸟勾存储站位库存列表（不分页）
     *
     * @param queryBirdStorageVo 查询鸟勾存储站位库存vo
     * @return 鸟勾存储站位库存列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询鸟勾存储站位库存列表")
    public RestResult<List<BirdStorageGetVo>> queryList(@RequestBody @Valid BirdStorageQueryVo queryBirdStorageVo) {

        //1、信息转换处理
        BirdStorageQueryDto queryBirdStorageDto = BirdStorageMapper.INSTANCE.queryVo2Dto(queryBirdStorageVo);

        //2、查询处理
        List<BirdStorage> viewDtoList = biz.queryList(queryBirdStorageDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<BirdStorageGetVo> getVoList = BirdStorageMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询鸟勾存储站位库存详情
     *
     * @param id 鸟勾存储站位库存ID
     * @return 鸟勾存储站位库存信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据鸟勾存储站位库存ID查询鸟勾存储站位库存详情")
    public RestResult<BirdStorageGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        BirdStorage viewBirdStorageDto = biz.queryById(id);
        if (viewBirdStorageDto == null) {
            return RestResult.success(null);
        }

        BirdStorageGetVo getBirdStorageVo = BirdStorageMapper.INSTANCE.entity2Vo(viewBirdStorageDto);
        return RestResult.success(getBirdStorageVo);
    }

    /**
     * 鸟勾存储站衣架库存信息列表导出
     *
     * @param queryBirdStorageVo 鸟勾存储站衣架库存信息列表vo
     * @return 鸟勾存储站衣架库存信息列表
     */
    @PostMapping("/exportReport")
    @Operation(summary = "库存管理导出-存储站衣架库存导出查询")
    public void exportReport(@RequestBody @Valid BirdStorageQueryVo queryBirdStorageVo, HttpServletResponse response) {
        //1、信息转换处理
        BirdStorageQueryDto queryBirdStorageDto = BirdStorageMapper.INSTANCE.queryVo2Dto(queryBirdStorageVo);
        service.exportReport(queryBirdStorageDto, response);
    }

    /**
     * 分页查询鸟勾存储站-出入库汇总统计
     *
     * @param queryBirdStorageVo 分页查询鸟勾存储站-出入库统计vo
     * @return 分页查询鸟勾存储站-出入库汇总统计列表
     */
    @PostMapping("/queryOutPutBound")
    @Operation(summary = "分页查询鸟勾存储站-出入库汇总统计")
    public RestResult<List<BirdStorageGetVo>> queryOutPutBound(@RequestBody @Valid BirdStorageQueryVo queryBirdStorageVo) {

        //1、信息转换处理
        BirdStorageQueryDto queryBirdStorageDto = BirdStorageMapper.INSTANCE.queryVo2Dto(queryBirdStorageVo);

        //2、查询处理
        PageInfo<BirdStorageViewDto> pageInfo = service.queryOutPutBound(queryBirdStorageDto);

        List<BirdStorageGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = BirdStorageMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 出入库汇总统计信息列表导出
     *
     * @param queryBirdStorageVo 出入库汇总统计信息列表vo
     * @return 出入库汇总统计信息列表
     */
    @PostMapping("/outPutBoundeExport")
    @Operation(summary = "出入库汇总统计导出")
    public void outPutBoundeExport(@RequestBody @Valid BirdStorageQueryVo queryBirdStorageVo, HttpServletResponse response) {
        //1、信息转换处理
        BirdStorageQueryDto queryBirdStorageDto = BirdStorageMapper.INSTANCE.queryVo2Dto(queryBirdStorageVo);
        service.outPutBoundeExport(queryBirdStorageDto, response);
    }


}
