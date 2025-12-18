package com.cnatii.mom.hanger.controller;

import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.hanger.biz.BirdStorageDetailsBiz;
import com.cnatii.mom.common.hanger.dto.add.BirdStorageDetailsAddDto;
import com.cnatii.mom.common.hanger.dto.modify.BirdStorageDetailsModifyDto;
import com.cnatii.mom.common.hanger.dto.query.BirdStorageDetailsQueryDto;
import com.cnatii.mom.common.hanger.dto.view.BirdStorageDetailsViewDto;
import com.cnatii.mom.hanger.entity.BirdStorageDetails;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.BirdStorageDetailsMapper;
import com.cnatii.mom.hanger.vo.input.BirdStorageDetailsPostVo;
import com.cnatii.mom.hanger.vo.input.BirdStorageDetailsPutVo;
import com.cnatii.mom.hanger.vo.output.BirdStorageDetailsGetVo;
import com.cnatii.mom.hanger.vo.query.BirdStorageDetailsQueryVo;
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
 * 鸟勾存储站位库存明细(衣架级别) 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-03-28
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/bird-storage-details")
@Tag(name = "鸟勾存储站位库存明细(衣架级别)")
public class BirdStorageDetailsController {

    private final BirdStorageDetailsBiz biz;

    @Autowired(required = false)
    public BirdStorageDetailsController(BirdStorageDetailsBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成鸟勾存储站位库存明细(衣架级别)
     *
     * @param postBirdStorageDetailsVo 生成鸟勾存储站位库存明细(衣架级别)vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增鸟勾存储站位库存明细(衣架级别)")
    public RestResult<String> add(@RequestBody @Valid BirdStorageDetailsPostVo postBirdStorageDetailsVo) {

        // 1、新增处理
        BirdStorageDetailsAddDto addDto = BirdStorageDetailsMapper.INSTANCE.postVo2Dto(postBirdStorageDetailsVo);

        String addFlg = biz.add(addDto);

        return CommonStringUtils.isNotEmpty(addFlg) ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新鸟勾存储站位库存明细(衣架级别)
     *
     * @param putBirdStorageDetailsVo 更新鸟勾存储站位库存明细(衣架级别)vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新鸟勾存储站位库存明细(衣架级别)")
    public RestResult<String> update(@RequestBody @Valid BirdStorageDetailsPutVo putBirdStorageDetailsVo) {

        // 1、更新处理
        BirdStorageDetailsModifyDto modifyDto = BirdStorageDetailsMapper.INSTANCE.putVo2Dto(putBirdStorageDetailsVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除鸟勾存储站位库存明细(衣架级别)
     *
     * @param id 鸟勾存储站位库存明细(衣架级别)Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除鸟勾存储站位库存明细(衣架级别)")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询鸟勾存储站位库存明细(衣架级别)列表
     *
     * @param queryBirdStorageDetailsVo 查询鸟勾存储站位库存明细(衣架级别)vo
     * @return 鸟勾存储站位库存明细(衣架级别)列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询鸟勾存储站位库存明细(衣架级别)列表")
    public RestResult<List<BirdStorageDetailsGetVo>> queryPage(@RequestBody @Valid BirdStorageDetailsQueryVo queryBirdStorageDetailsVo) {

        //1、信息转换处理
        BirdStorageDetailsQueryDto queryBirdStorageDetailsDto = BirdStorageDetailsMapper.INSTANCE.queryVo2Dto(queryBirdStorageDetailsVo);

        //2、查询处理
        PageInfo<BirdStorageDetailsViewDto> pageInfo = biz.queryBirdStorageDetailsPage(queryBirdStorageDetailsDto);

        List<BirdStorageDetailsGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = BirdStorageDetailsMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询鸟勾存储站位库存明细(衣架级别)列表（不分页）
     *
     * @param queryBirdStorageDetailsVo 查询鸟勾存储站位库存明细(衣架级别)vo
     * @return 鸟勾存储站位库存明细(衣架级别)列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询鸟勾存储站位库存明细(衣架级别)列表")
    public RestResult<List<BirdStorageDetailsGetVo>> queryList(@RequestBody @Valid BirdStorageDetailsQueryVo queryBirdStorageDetailsVo) {

        //1、信息转换处理
        BirdStorageDetailsQueryDto queryBirdStorageDetailsDto = BirdStorageDetailsMapper.INSTANCE.queryVo2Dto(queryBirdStorageDetailsVo);

        //2、查询处理
        List<BirdStorageDetails> viewDtoList = biz.queryList(queryBirdStorageDetailsDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<BirdStorageDetailsGetVo> getVoList = BirdStorageDetailsMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询鸟勾存储站位库存明细(衣架级别)详情
     *
     * @param id 鸟勾存储站位库存明细(衣架级别)ID
     * @return 鸟勾存储站位库存明细(衣架级别)信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据鸟勾存储站位库存明细(衣架级别)ID查询鸟勾存储站位库存明细(衣架级别)详情")
    public RestResult<BirdStorageDetailsGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        BirdStorageDetails viewBirdStorageDetailsDto = biz.queryById(id);
        if (viewBirdStorageDetailsDto == null) {
            return RestResult.success(null);
        }

        BirdStorageDetailsGetVo getBirdStorageDetailsVo = BirdStorageDetailsMapper.INSTANCE.entity2Vo(viewBirdStorageDetailsDto);
        return RestResult.success(getBirdStorageDetailsVo);
    }

}
